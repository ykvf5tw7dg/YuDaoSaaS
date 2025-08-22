package cn.iocoder.yudao.module.infra.service.file;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.ServerException;
import cn.iocoder.yudao.framework.common.util.io.FileUtils;
import cn.iocoder.yudao.module.infra.controller.admin.file.dto.UploadInitResponse;
import cn.iocoder.yudao.module.infra.controller.admin.file.dto.UploadProgress;
import cn.iocoder.yudao.module.infra.controller.admin.file.dto.UploadSession;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileUploadReqVO;
import cn.iocoder.yudao.module.infra.convert.file.FileConvert;
import cn.iocoder.yudao.module.infra.dal.dataobject.file.FileDO;
import cn.iocoder.yudao.module.infra.dal.mysql.file.FileMapper;
import cn.iocoder.yudao.module.infra.framework.file.core.client.FileClient;
import io.minio.*;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 文件 Service 实现类
 *
 * @author 芋道源码
 */
@Service
public class FilePartService {

    @Resource
    private FileConfigService fileConfigService;

    @Resource
    private FileMapper fileMapper;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    private static final long EXPIRATION_DAYS = 1;
    // Redis键前缀
    private static final String UPLOAD_PREFIX = "upload:session:";
    private static final String PARTS_PREFIX = "upload:parts:";
    private static final String MD5_PREFIX = "upload:md5:";
    private static final long PART_SIZE = 5 * 1024 * 1024; // 假设每个分片5MB（实际应根据业务调整）

    /**
     * initUpload  初始化上传文件
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    public UploadInitResponse initUpload(FileUploadReqVO uploadReqVO) {
        // 秒传检查
        FileDO existingFile = fileMapper.selectOne(FileDO::getFileMD5, uploadReqVO.getMd5());
        if (existingFile != null) {
            return new UploadInitResponse(true, FileConvert.INSTANCE.convert(existingFile), null);
        }

        // 校验缓存中是否存在md5 直接获取已缓存数据
        String uploadId = (String) redisTemplate.opsForValue().get(MD5_PREFIX + uploadReqVO.getMd5());
        if(StrUtil.isEmpty(uploadId)) {
            uploadId = UUID.randomUUID().toString();
        }
        UploadSession session = (UploadSession) redisTemplate.opsForValue().get(UPLOAD_PREFIX + uploadId);
        if (session == null) {
            String fileKey = IdUtil.fastSimpleUUID();
            String ext = FileUtil.extName(uploadReqVO.getFileName());
            session = new UploadSession(fileKey, uploadReqVO.getFileName(), FileUtils.generateUploadPath(uploadReqVO.getFileName(), null), uploadReqVO.getFileType(), uploadReqVO.getFileSize(), uploadReqVO.getMd5(), ext);
        }

        // Redis存储上传会话
        redisTemplate.opsForValue().set(
                UPLOAD_PREFIX + uploadId,
                session,
                EXPIRATION_DAYS,
                TimeUnit.DAYS
        );
        // 保存md5值和uploadId关系，用于初始化时查询文件是否已经传递部分
        redisTemplate.opsForValue().set(MD5_PREFIX + uploadReqVO.getMd5(), uploadId, EXPIRATION_DAYS, TimeUnit.DAYS);

        return new UploadInitResponse(false, null, uploadId);
    }


    /**
     * uploadPart  文件分片上传  断点续传
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    public void uploadPart(String uploadId, int partNumber, InputStream partStream, long partSize) throws Exception {

        UploadSession session = getSession(uploadId);

        // 检查是否已上传（幂等处理）
        if (isPartUploaded(uploadId, partNumber)) {
            return; // 已上传则跳过
        }

        String partKey = FileUtils.getPartKey(session.getFileKey(), partNumber);

        // 上传到文件存储器
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master) 不能为空");
        client.uploadStream(partKey, partStream, partSize);

        // Redis记录分片状态
        redisTemplate.opsForHash().put(
                PARTS_PREFIX + uploadId,
                String.valueOf(partNumber),
                "uploaded"
        );
        redisTemplate.expire(PARTS_PREFIX + uploadId, EXPIRATION_DAYS, TimeUnit.DAYS);
    }


    /**
     * completeUpload  上传完成合并分片并保存
     *
     * @param
     * @return
     * @author turbo
     * @date 2025/8/18
     */
    public FileRespVO completeUpload(String uploadId) throws Exception {

        UploadSession session = getSession(uploadId);
        // 获取所有分片
        Map<Object, Object> parts = redisTemplate.opsForHash()
                .entries(PARTS_PREFIX + uploadId);

        // mini合并分片
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master) 不能为空");
        String url = client.composeObject(parts, session);

        // 保存到数据库
        FileDO file = new FileDO();
        file.setConfigId(client.getId());
        file.setName(session.getFileName());
        file.setPath(session.getFilePath());
        file.setUrl(url);
        file.setType(session.getFileType());
        file.setSize(session.getFileSize());
        file.setFileKey(session.getFileKey());
        file.setFileMD5(session.getMd5());
        fileMapper.insert(file);

        // 清理临时数据
        cleanup(uploadId, session);

        return FileConvert.INSTANCE.convert(file);
    }

    /**
     * getUploadProgress 获取上传进度
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    public UploadProgress getUploadProgress(String uploadId) {
        UploadSession session = getSession(uploadId);

        // 获取已上传分片
        Map<Object, Object> parts = redisTemplate.opsForHash()
                .entries(PARTS_PREFIX + uploadId);

        Set<Integer> uploadedParts = parts.keySet().stream()
                .filter(key -> !"init".equals(key))
                .map(key -> Integer.parseInt(key.toString()))
                .collect(Collectors.toSet());

        // 计算是否可完成（假设知道总分片数，实际中可以从客户端获取或计算）
        boolean completable = isAllPartsUploaded(session.getFileSize(), uploadedParts);

        return new UploadProgress(
                session.getFileKey(),
                session.getFileName(),
                session.getFileSize(),
                uploadedParts,
                completable
        );
    }

    /**
     * getSession  获取缓存文件的初始化session状态
     *
     * @param
     * @return
     * @author turbo
     * @date 2025/8/18
     */
    private UploadSession getSession(String uploadId) {
        UploadSession session = (UploadSession) redisTemplate.opsForValue()
                .get(UPLOAD_PREFIX + uploadId);
        if (session == null) {
            throw new ServerException(500, "文件上传未初始化");
        }
        return session;
    }

    /**
     * cleanup  上传完成 清理缓存 过期也会自动清理
     *
     * @param
     * @return
     * @author turbo
     * @date 2025/8/18
     */
    private void cleanup(String uploadId, UploadSession session) throws Exception {
        // 删除MinIO临时分片
        Map<Object, Object> parts = redisTemplate.opsForHash()
                .entries(PARTS_PREFIX + uploadId);

        // 清理临时分片
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master) 不能为空");
        client.removeObject(parts, session);

        // 删除Redis记录
        redisTemplate.delete(UPLOAD_PREFIX + uploadId);
        redisTemplate.delete(PARTS_PREFIX + uploadId);
        redisTemplate.delete(MD5_PREFIX + session.getMd5());
    }

    /**
     * isAllPartsUploaded 判断是否所有分片已上传
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    private boolean isAllPartsUploaded(long fileSize, Set<Integer> uploadedParts) {
        if (uploadedParts.isEmpty()) return false;

        int totalParts = (int) Math.ceil((double) fileSize / PART_SIZE);

        return uploadedParts.size() == totalParts &&
                uploadedParts.containsAll(IntStream.rangeClosed(0, totalParts)
                        .boxed()
                        .toList());
    }

    /**
     * isPartUploaded  检查分片是否已上传
     *
     * @param
     * @return
     * @author turbo
     * @date 2025/8/18
     */
    private boolean isPartUploaded(String uploadId, int partNumber) {
        return redisTemplate.opsForHash().hasKey(
                PARTS_PREFIX + uploadId,
                String.valueOf(partNumber)
        );
    }

}
