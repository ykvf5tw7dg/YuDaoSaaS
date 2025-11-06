package cn.iocoder.yudao.module.business.service.imageexpand;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.volcengine.ark.runtime.model.images.generation.GenerateImagesRequest;
import com.volcengine.ark.runtime.model.images.generation.ImagesResponse;
import com.volcengine.ark.runtime.model.images.generation.ResponseFormat;
import com.volcengine.ark.runtime.service.ArkService;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import cn.iocoder.yudao.module.business.controller.admin.imageexpand.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.imageexpand.ImageExpandDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.business.dal.mysql.imageexpand.ImageExpandMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 图片扩展 Service 实现类
 *
 * @author 大红薯
 */
@Service
@Validated
@Slf4j
public class ImageExpandServiceImpl implements ImageExpandService {

    @Resource
    private ImageExpandMapper imageExpandMapper;

    @Resource
    @Qualifier("imageExpandExecutor")
    private ThreadPoolExecutor imageExpandExecutor;

    /**
     * 火山引擎 API Key - 建议从配置文件读取
     */
    private static final String API_KEY = "edf85c6f-7020-436f-a1f4-d172c6101b13";
    
    /**
     * AI 模型名称
     */
    private static final String MODEL_NAME = "doubao-seedream-4-0-250828";
    
    /**
     * 状态常量
     */
    private static final int STATUS_PENDING = 0;   // 处理中
    private static final int STATUS_SUCCESS = 1;   // 成功
    private static final int STATUS_FAILED = 2;    // 失败

    @Override
    public Long createImageExpand(ImageExpandSaveReqVO createReqVO) {
        // 插入记录，设置初始状态为处理中
        ImageExpandDO imageExpand = BeanUtils.toBean(createReqVO, ImageExpandDO.class);
        imageExpand.setStatus(STATUS_PENDING);
        imageExpandMapper.insert(imageExpand);

        // 异步调用 AI 接口生成图片
        final Long imageExpandId = imageExpand.getId();
        imageExpandExecutor.submit(() -> {
            generateImageAsync(imageExpandId, createReqVO.getInputs(), createReqVO.getPrompt(), createReqVO.getSize());
        });

        // 立即返回记录 ID
        return imageExpandId;
    }

    /**
     * 异步生成图片
     *
     * @param imageExpandId 记录ID
     * @param inputs 输入图片列表
     * @param prompt 提示词
     */
    private void generateImageAsync(Long imageExpandId, List<String> inputs, String prompt, String size) {
        log.info("开始异步生成图片，记录ID: {}, 提示词: {}", imageExpandId, prompt);
        
        ArkService service = null;
        try {
            // 1. 构建 ArkService
            ConnectionPool connectionPool = new ConnectionPool(5, 1, TimeUnit.SECONDS);
            Dispatcher dispatcher = new Dispatcher();
            service = ArkService.builder()
                    .dispatcher(dispatcher)
                    .connectionPool(connectionPool)
                    .apiKey(API_KEY)
                    .build();

            // 2. 构建生成请求
            GenerateImagesRequest.SequentialImageGenerationOptions sequentialImageGenerationOptions = 
                    new GenerateImagesRequest.SequentialImageGenerationOptions();
            sequentialImageGenerationOptions.setMaxImages(15);
            
            GenerateImagesRequest generateRequest = GenerateImagesRequest.builder()
                    .model(MODEL_NAME)
                    .prompt(prompt)
                    .image(inputs != null && !inputs.isEmpty() ? inputs.get(0) : null)  // 使用第一张图片
                    .responseFormat(ResponseFormat.Url)
                    .size(size)  // 默认尺寸，可以根据需要调整
                    .sequentialImageGeneration("auto")
                    .sequentialImageGenerationOptions(sequentialImageGenerationOptions)
                    .stream(false)
                    .watermark(false)
                    .build();

            // 3. 调用 API 生成图片
            ImagesResponse imagesResponse = service.generateImages(generateRequest);

            // 4. 处理返回结果
            List<String> outputImages = new ArrayList<>();
            if (imagesResponse != null && imagesResponse.getData() != null) {
                for (int i = 0; i < imagesResponse.getData().size(); i++) {
                    String url = imagesResponse.getData().get(i).getUrl();
                    log.info("生成图片 {} URL: {}", i + 1, url);
                    outputImages.add(url);
                }
            }

            // 5. 更新数据库记录为成功状态
            ImageExpandDO updateObj = new ImageExpandDO();
            updateObj.setId(imageExpandId);
            updateObj.setOutputs(outputImages);
            updateObj.setStatus(STATUS_SUCCESS);
            updateObj.setFinishTime(LocalDateTime.now());
            imageExpandMapper.updateById(updateObj);
            
            log.info("图片生成成功，记录ID: {}, 生成数量: {}", imageExpandId, outputImages.size());

        } catch (Exception e) {
            // 6. 异常处理：更新数据库记录为失败状态
            log.error("图片生成失败，记录ID: {}", imageExpandId, e);
            
            ImageExpandDO updateObj = new ImageExpandDO();
            updateObj.setId(imageExpandId);
            updateObj.setStatus(STATUS_FAILED);
            updateObj.setErr(e.getMessage() != null ? e.getMessage() : e.getClass().getName());
            updateObj.setFinishTime(LocalDateTime.now());
            imageExpandMapper.updateById(updateObj);
            
        } finally {
            // 7. 关闭服务
            if (service != null) {
                try {
                    service.shutdownExecutor();
                } catch (Exception e) {
                    log.warn("关闭 ArkService 失败", e);
                }
            }
        }
    }

    @Override
    public void updateImageExpand(ImageExpandSaveReqVO updateReqVO) {
        // 校验存在
        validateImageExpandExists(updateReqVO.getId());
        // 更新
        ImageExpandDO updateObj = BeanUtils.toBean(updateReqVO, ImageExpandDO.class);
        imageExpandMapper.updateById(updateObj);
    }

    @Override
    public void deleteImageExpand(Long id) {
        // 校验存在
        validateImageExpandExists(id);
        // 删除
        imageExpandMapper.deleteById(id);
    }

    @Override
        public void deleteImageExpandListByIds(List<Long> ids) {
        // 校验存在
        validateImageExpandExists(ids);
        // 删除
        imageExpandMapper.deleteByIds(ids);
        }

    private void validateImageExpandExists(List<Long> ids) {
        List<ImageExpandDO> list = imageExpandMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(IMAGE_EXPAND_NOT_EXISTS);
        }
    }

    private void validateImageExpandExists(Long id) {
        if (imageExpandMapper.selectById(id) == null) {
            throw exception(IMAGE_EXPAND_NOT_EXISTS);
        }
    }

    @Override
    public ImageExpandDO getImageExpand(Long id) {
        return imageExpandMapper.selectById(id);
    }

    @Override
    public PageResult<ImageExpandDO> getImageExpandPage(ImageExpandPageReqVO pageReqVO) {
        return imageExpandMapper.selectPage(pageReqVO);
    }

    @Override
    public void downloadImageExpand(Long id, HttpServletResponse response) throws IOException {
        log.info("开始下载图片扩展任务，ID: {}", id);
        
        // 1. 查询记录
        ImageExpandDO imageExpand = imageExpandMapper.selectById(id);
        if (imageExpand == null) {
            throw exception(IMAGE_EXPAND_NOT_EXISTS);
        }
        
        // 2. 判断状态是否为完成
        if (imageExpand.getStatus() == null || imageExpand.getStatus() != STATUS_SUCCESS) {
            String statusMsg = imageExpand.getStatus() != null && imageExpand.getStatus() == STATUS_PENDING ? "处理中" : 
                              imageExpand.getStatus() != null && imageExpand.getStatus() == STATUS_FAILED ? "失败" : "未知";
            throw new IllegalStateException("图片扩展任务状态为：" + statusMsg + "，无法下载");
        }
        
        // 3. 判断输出图片是否存在
        if (CollUtil.isEmpty(imageExpand.getOutputs())) {
            throw new IllegalStateException("图片扩展任务没有生成图片");
        }
        
        // 4. 在内存中创建 ZIP 文件
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream)) {
            
            // 5. 循环下载每张图片并添加到 ZIP
            int imageIndex = 1;
            for (String imageUrl : imageExpand.getOutputs()) {
                try {
                    log.info("下载图片 {}/{}: {}", imageIndex, imageExpand.getOutputs().size(), imageUrl);
                    
                    // 5.1 从 URL 下载图片到内存
                    byte[] imageBytes = downloadImageFromUrl(imageUrl);
                    
                    // 5.2 获取文件扩展名
                    String fileExtension = getFileExtensionFromUrl(imageUrl);
                    
                    // 5.3 添加到 ZIP（文件名格式：image_001.jpg）
                    String fileName = String.format("image_%03d%s", imageIndex, fileExtension);
                    ZipEntry zipEntry = new ZipEntry(fileName);
                    zipOutputStream.putNextEntry(zipEntry);
                    zipOutputStream.write(imageBytes);
                    zipOutputStream.closeEntry();
                    
                    log.info("图片 {} 添加到 ZIP 成功，文件名: {}", imageIndex, fileName);
                    imageIndex++;
                    
                } catch (Exception e) {
                    log.error("下载图片失败: {}", imageUrl, e);
                    // 继续处理其他图片
                }
            }
            
            zipOutputStream.finish();
            
        } catch (IOException e) {
            log.error("创建 ZIP 文件失败", e);
            throw e;
        }
        
        // 6. 设置响应头
        String fileName = generateFileName(imageExpand);
        response.setContentType("application/zip");
        response.setHeader("Content-Disposition", 
                "attachment; filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
        
        // 7. 将 ZIP 数据写入响应
        byte[] zipBytes = byteArrayOutputStream.toByteArray();
        response.setContentLength(zipBytes.length);
        
        try (ServletOutputStream outputStream = response.getOutputStream()) {
            outputStream.write(zipBytes);
            outputStream.flush();
        }
        
        log.info("图片扩展任务下载完成，ID: {}, 文件名: {}, 图片数量: {}", 
                id, fileName, imageExpand.getOutputs().size());
    }
    
    /**
     * 从 URL 下载图片到内存
     *
     * @param imageUrl 图片URL
     * @return 图片字节数组
     * @throws IOException IO异常
     */
    private byte[] downloadImageFromUrl(String imageUrl) throws IOException {
        URL url = URI.create(imageUrl).toURL();
        URLConnection connection = url.openConnection();
        connection.setConnectTimeout(10000);  // 连接超时 10 秒
        connection.setReadTimeout(30000);     // 读取超时 30 秒
        connection.setRequestProperty("User-Agent", "Mozilla/5.0");
        
        try (InputStream inputStream = connection.getInputStream();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            
            return outputStream.toByteArray();
        }
    }
    
    /**
     * 从 URL 获取文件扩展名
     *
     * @param imageUrl 图片URL
     * @return 文件扩展名（包含点号，如 .jpg）
     */
    private String getFileExtensionFromUrl(String imageUrl) {
        if (StrUtil.isBlank(imageUrl)) {
            return ".jpg";  // 默认扩展名
        }
        
        // 去除查询参数
        int queryIndex = imageUrl.indexOf('?');
        String urlWithoutQuery = queryIndex > 0 ? imageUrl.substring(0, queryIndex) : imageUrl;
        
        // 获取最后一个点号后的内容
        int lastDotIndex = urlWithoutQuery.lastIndexOf('.');
        if (lastDotIndex > 0 && lastDotIndex < urlWithoutQuery.length() - 1) {
            String extension = urlWithoutQuery.substring(lastDotIndex).toLowerCase();
            // 验证是否为常见图片格式
            if (extension.matches("\\.(jpg|jpeg|png|gif|bmp|webp)")) {
                return extension;
            }
        }
        
        return ".jpg";  // 默认扩展名
    }
    
    /**
     * 生成下载文件名
     *
     * @param imageExpand 图片扩展记录
     * @return 文件名
     */
    private String generateFileName(ImageExpandDO imageExpand) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String timestamp = imageExpand.getFinishTime() != null ? 
                imageExpand.getFinishTime().format(formatter) : 
                LocalDateTime.now().format(formatter);
        
        String name = StrUtil.isNotBlank(imageExpand.getName()) ? 
                imageExpand.getName() + "_" : "";
        
        return name + "images_" + timestamp + ".zip";
    }

}