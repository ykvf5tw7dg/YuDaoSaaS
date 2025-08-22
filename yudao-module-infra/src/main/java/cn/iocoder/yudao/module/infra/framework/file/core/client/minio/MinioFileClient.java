package cn.iocoder.yudao.module.infra.framework.file.core.client.minio;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.iocoder.yudao.framework.common.util.io.FileUtils;
import cn.iocoder.yudao.module.infra.controller.admin.file.dto.UploadSession;
import cn.iocoder.yudao.module.infra.framework.file.core.client.AbstractFileClient;
import cn.iocoder.yudao.module.infra.framework.file.core.client.s3.FilePresignedUrlRespDTO;
import io.minio.*;
import io.minio.http.Method;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 基于 S3 协议的文件客户端，实现 MinIO、阿里云、腾讯云、七牛云、华为云等云服务
 *
 * @author 芋道源码
 */
public class MinioFileClient extends AbstractFileClient<MinioFileClientConfig> {

    private MinioClient client;

    public MinioFileClient(Long id, MinioFileClientConfig config) {
        super(id, config);
    }

    /**
     * doInit  minio client初始化
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    @Override
    protected void doInit() {
        // 补全 domain
        if (StrUtil.isEmpty(config.getDomain())) {
            config.setDomain(buildDomain());
        }
        // 初始化 MinIO 客户端
        this.client = MinioClient.builder()
                .endpoint(buildEndpoint())
                .credentials(config.getAccessKey(), config.getAccessSecret())
                .build();
    }

    /**
     * upload 上传文件
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    @Override
    public String upload(byte[] content, String path, String type) {
        try {
            // 上传文件
            client.putObject(
                    PutObjectArgs.builder()
                            .bucket(config.getBucket())
                            .object(path)
                            .contentType(type)
                            .stream(new ByteArrayInputStream(content), content.length, -1)
                            .build());
            // 拼接返回路径
            return config.getDomain() + "/" + path;
        } catch (Exception e) {
            throw new RuntimeException("文件上传到MinIO失败", e);
        }
    }

    /**
     * delete 删除文件
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    @Override
    public void delete(String path) {
        try {
            client.removeObject(
                    RemoveObjectArgs.builder()
                            .bucket(config.getBucket())
                            .object(path)
                            .build());
        } catch (Exception e) {
            throw new RuntimeException("删除MinIO文件失败", e);
        }
    }

    /**
     * getContent  获得文件的内容
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    @Override
    public byte[] getContent(String path) {
        try {
            return IoUtil.readBytes(client.getObject(
                    GetObjectArgs.builder()
                            .bucket(config.getBucket())
                            .object(path)
                            .build()));
        } catch (Exception e) {
            throw new RuntimeException("获取MinIO文件内容失败", e);
        }
    }

    /**
     * getPresignedObjectUrl  获得文件预签名地址
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    @Override
    public FilePresignedUrlRespDTO getPresignedObjectUrl(String path) {
        try {
            String presignedUrl = client.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(config.getBucket())
                            .object(path)
                            .expiry(24, TimeUnit.HOURS)
                            .build());
            return new FilePresignedUrlRespDTO(presignedUrl, config.getDomain() + "/" + path);
        } catch (Exception e) {
            throw new RuntimeException("生成MinIO预签名URL失败", e);
        }
    }

    /**
     * 基于 bucket + endpoint 构建访问的 Domain 地址
     *
     * @return Domain 地址
     */
    private String buildDomain() {
        // 如果已经是 http 或者 https，则不进行拼接.主要适配 MinIO
        if (HttpUtil.isHttp(config.getEndpoint()) || HttpUtil.isHttps(config.getEndpoint())) {
            return StrUtil.format("{}/{}", config.getEndpoint(), config.getBucket());
        }
        // 阿里云、腾讯云、华为云都适合。七牛云比较特殊，必须有自定义域名
        return StrUtil.format("https://{}.{}", config.getBucket(), config.getEndpoint());
    }

    /**
     * 节点地址补全协议头
     *
     * @return 节点地址
     */
    private String buildEndpoint() {
        // 如果已经是 http 或者 https，则不进行拼接
        if (HttpUtil.isHttp(config.getEndpoint()) || HttpUtil.isHttps(config.getEndpoint())) {
            return config.getEndpoint();
        }
        return StrUtil.format("https://{}", config.getEndpoint());
    }

    /**
     * uploadStream   minio分片上传 流传输
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    @Override
    public void uploadStream(String partKey, InputStream partStream, long partSize) {
        try {
            // 上传到MinIO
            client.putObject(
                    PutObjectArgs.builder()
                            .bucket(config.getBucket())
                            .object(partKey)
                            .stream(partStream, partSize, -1)
                            .build()
            );
            // 拼接返回路径
        } catch (Exception e) {
            throw new RuntimeException("文件分片上传到MinIO失败", e);
        }
    }

    /**
     * composeObject  上传完成 合并分片
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    @Override
    public String composeObject(Map<Object, Object> parts, UploadSession session) {

        try {
            // 合并分片 并排序
            List<ComposeSource> sources = parts.keySet().stream()
                    .map(partNumObj -> Integer.parseInt(partNumObj.toString()))
                    .sorted() // 按数字升序排序
                    .map(partNumber -> ComposeSource.builder()
                            .bucket(config.getBucket())
                            .object(FileUtils.getPartKey(session.getFileKey(), partNumber))
                            .build())
                    .collect(Collectors.toList());

            // 合并文件
            client.composeObject(
                    ComposeObjectArgs.builder()
                            .bucket(config.getBucket())
                            .object(session.getFilePath())
                            .sources(sources)
                            .build()
            );

            return config.getDomain() + "/" + session.getFilePath();
        } catch (Exception e) {
            throw new RuntimeException("合并分片失败", e);
        }
    }

    /**
     * removeObject  删除临时分片
     *
     * @param 
     * @return 
     * @author turbo
     * @date 2025/8/18
     */
    @Override
    public void removeObject(Map<Object, Object> parts, UploadSession session) {

        try {
            for (Object partNum : parts.keySet()) {
                client.removeObject(
                        RemoveObjectArgs.builder()
                                .bucket(config.getBucket())
                                .object(FileUtils.getPartKey(session.getFileKey(), Integer.parseInt(partNum.toString())))
                                .build()
                );
            }
        } catch (Exception e) {
            System.err.println("临时分片清理失败,名称:" + session.getFileKey() + "后续minio自动清理");
        }
    }

}
