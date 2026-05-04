package com.jyc.module.recruit.service;

import com.aliyun.oss.ClientBuilderConfiguration;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.common.auth.CredentialsProviderFactory;
import com.aliyun.oss.common.auth.EnvironmentVariableCredentialsProvider;
import com.aliyun.oss.common.comm.SignVersion;
import com.aliyun.oss.model.OSSObject;
import com.jyc.module.recruit.config.OssConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 阿里云 OSS 服务类
 * 提供文件上传和下载功能
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class OssService {

    private final OssConfig ossConfig;
    private OSS ossClient;

    @PostConstruct
    public void init() {
        try {
            // 从环境变量中获取访问凭证
            EnvironmentVariableCredentialsProvider credentialsProvider =
                    CredentialsProviderFactory.newEnvironmentVariableCredentialsProvider();

            // 创建OSSClient实例
            ClientBuilderConfiguration clientBuilderConfiguration = new ClientBuilderConfiguration();
            clientBuilderConfiguration.setSignatureVersion(SignVersion.V4);
            ossClient = OSSClientBuilder.create()
                    .endpoint(ossConfig.getEndpoint())
                    .credentialsProvider(credentialsProvider)
                    .clientConfiguration(clientBuilderConfiguration)
                    .region(ossConfig.getRegion())
                    .build();
            log.info("OSS客户端初始化成功，Endpoint: {}, Bucket: {}",
                    ossConfig.getEndpoint(), ossConfig.getBucketName());
        } catch (Exception e) {
            log.error("OSS客户端初始化失败，请检查环境变量配置: OSS_ACCESS_KEY_ID, OSS_ACCESS_KEY_SECRET。错误信息: {}",
                    e.getMessage());
            // 初始化失败时 ossClient 保持为 null，后续操作会抛出 NullPointerException
            // 这样可以确保应用能启动，但 OSS 操作会失败并降级到本地
        }
    }

    @PreDestroy
    public void destroy() {
        if (ossClient != null) {
            ossClient.shutdown();
            log.info("OSS客户端关闭成功");
        }
    }

    /**
     * 上传文件到指定目录
     *
     * @param file   文件
     * @param folder 目录前缀，如 "posters/"
     * @return objectName
     */
    public String uploadFile(MultipartFile file, String folder) throws IOException {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.isEmpty()) {
            originalFilename = "file_" + UUID.randomUUID();
        }
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String objectName = timestamp + "_" + originalFilename;
        try (InputStream inputStream = file.getInputStream()) {
            ossClient.putObject(ossConfig.getBucketName(), folder + objectName, inputStream);
        }
        log.info("文件上传成功，objectName: {}", objectName);
        return objectName;
    }

    /**
     * 上传简历文件到 OSS
     *
     * @param file 简历文件
     * @return objectName（如: resumes/20260418_test.pdf）
     */
    public String uploadResumeFile(MultipartFile file) throws IOException {
        return uploadFile(file, ossConfig.getFolder());
    }

    /**
     * 获取 OSS 文件 URL
     *
     * @param objectName objectName（如: resumes/xxx.pdf）
     * @return 完整 URL
     */
    public String getObjectUrl(String objectName) {
        return getObjectUrl(objectName, ossConfig.getFolder());
    }

    /**
     * 获取 OSS 文件 URL（指定目录）
     *
     * @param objectName objectName
     * @param folder     目录前缀
     * @return 完整 URL
     */
    public String getObjectUrl(String objectName, String folder) {
        return "https://" + ossConfig.getBucketName() + "." + ossConfig.getEndpoint() + "/" + folder + objectName;
    }

    /**
     * 获取指定目录的 OSS URL 前缀
     *
     * @param folder 目录前缀
     * @return 完整 URL 前缀
     */
    public String getFolderUrl(String folder) {
        return "https://" + ossConfig.getBucketName() + "." + ossConfig.getEndpoint() + "/" + folder;
    }

    /**
     * 从 OSS 下载文件
     *
     * @param objectName objectName（如: resumes/xxx.pdf）
     * @return 文件内容（字节数组）
     */
    public byte[] downloadFile(String objectName) throws IOException {
        return downloadFile(objectName, ossConfig.getFolder());
    }

    /**
     * 从 OSS 下载文件（指定目录）
     *
     * @param objectName objectName
     * @param folder     目录前缀
     * @return 文件内容（字节数组）
     */
    public byte[] downloadFile(String objectName, String folder) throws IOException {
        OSSObject ossObject = ossClient.getObject(ossConfig.getBucketName(), folder + objectName);

        try (InputStream inputStream = ossObject.getObjectContent();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            log.info("文件下载成功，objectName: {}, size: {} bytes", objectName, outputStream.size());
            return outputStream.toByteArray();
        }
    }

    /**
     * 删除 OSS 文件
     *
     * @param objectName objectName（如: resumes/xxx.pdf）
     */
    public void deleteFile(String objectName) {
        ossClient.deleteObject(ossConfig.getBucketName(), objectName);
        log.info("文件删除成功，objectName: {}", objectName);
    }

    /**
     * 检查文件是否存在
     *
     * @param objectName objectName（如: resumes/xxx.pdf）
     * @return 是否存在
     */
    public boolean doesObjectExist(String objectName) {
        return ossClient.doesObjectExist(ossConfig.getBucketName(), objectName);
    }

    /**
     * 获取文件名（从 objectName 中提取）
     *
     * @param objectName objectName（如: resumes/xxx.pdf）
     * @return 文件名（如: xxx.pdf）
     */
    public String getFilename(String objectName) {
        int lastSlash = objectName.lastIndexOf('/');
        if (lastSlash >= 0) {
            return objectName.substring(lastSlash + 1);
        }
        return objectName;
    }

    /**
     * 上传图片字节数组到 OSS
     *
     * @param imageBytes 图片字节数组
     * @param folder     目录前缀，如 "generated-posters/"
     * @return objectName（存储路径，如 "generated-posters/20260503_xxx.png"）
     */
    public String uploadImageBytes(byte[] imageBytes, String folder) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String objectName = timestamp + "_poster_" + UUID.randomUUID().toString().substring(0, 8) + ".png";

        ossClient.putObject(ossConfig.getBucketName(), folder + objectName, 
                new ByteArrayInputStream(imageBytes));

        log.info("图片上传成功，objectName: {}", folder + objectName);
        return folder + objectName;
    }

    /**
     * 下载生成的海报图片
     *
     * @param objectName objectName（已包含folder路径，如 "generated-posters/xxx.png"）
     * @return 图片字节数组
     */
    public byte[] downloadGeneratedPoster(String objectName) throws IOException {
        OSSObject ossObject = ossClient.getObject(ossConfig.getBucketName(), objectName);

        try (InputStream inputStream = ossObject.getObjectContent();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            log.info("海报图片下载成功，objectName: {}, size: {} bytes", objectName, outputStream.size());
            return outputStream.toByteArray();
        }
    }
}