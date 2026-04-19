package com.jyc.module.recruit.service;

import com.aliyun.oss.OSSException;
import com.jyc.module.recruit.config.LocalFileConfig;
import com.jyc.module.recruit.config.OssConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 统一文件服务类
 * 提供 OSS → 本地降级逻辑
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ResumeFileService {

    private final OssService ossService;
    private final OssConfig ossConfig;
    private final LocalFileConfig localFileConfig;

    /**
     * 上传文件（OSS优先，失败时降级到本地）
     *
     * @param file 文件
     * @return objectName（如: resumes/20260418_test.pdf）
     */
    public String uploadFile(MultipartFile file) throws IOException {
        // 优先上传到 OSS
        try {
            String objectName = ossService.uploadResumeFile(file);
            log.info("文件上传到OSS成功，objectName: {}", objectName);
            return objectName;
        } catch (Exception e) {
            // OSS 上传失败，降级到本地存储
            if (localFileConfig.getEnabled()) {
                log.warn("OSS上传失败，降级到本地存储: {}", e.getMessage());
                return saveToLocal(file);
            }
            throw new IOException("OSS上传失败且本地降级未启用: " + e.getMessage(), e);
        }
    }

    /**
     * 保存文件到本地（OSS降级）
     *
     * @param file 文件
     * @return objectName（格式与OSS一致，便于后续同步）
     */
    private String saveToLocal(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.isEmpty()) {
            originalFilename = "resume.pdf";
        }

        // 生成文件名：与OSS格式保持一致
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String objectName = ossConfig.getFolder() + timestamp + "_" + originalFilename;

        // 本地完整路径
        Path localPath = Paths.get(localFileConfig.getBasePath(), objectName);

        // 创建目录
        Files.createDirectories(localPath.getParent());

        // 保存文件
        file.transferTo(localPath.toFile());

        log.info("文件保存到本地成功: path={}", localPath);
        return objectName;
    }

    /**
     * 获取文件（OSS → 本地降级）
     *
     * @param objectName objectName
     * @return 文件内容
     */
    public byte[] getFile(String objectName) throws IOException {
        if (objectName == null || objectName.isEmpty()) {
            throw new IllegalArgumentException("objectName不能为空");
        }

        // 优先从 OSS 获取
        try {
            byte[] content = ossService.downloadFile(objectName);
            log.info("从OSS获取文件成功: objectName={}, size={}bytes", objectName, content.length);
            return content;
        } catch (OSSException e) {
            // 只有 NoSuchKey 才降级到本地
            if ("NoSuchKey".equals(e.getErrorCode()) && localFileConfig.getEnabled()) {
                log.warn("OSS文件不存在(NoSuchKey)，降级到本地: objectName={}", objectName);
                return getLocalFile(objectName);
            }
            // 其他 OSS 异常不降级
            log.error("OSS获取文件失败: objectName={}, errorCode={}, message={}",
                objectName, e.getErrorCode(), e.getMessage());
            throw e;
        }
    }

    /**
     * 从本地获取文件
     *
     * @param objectName objectName
     * @return 文件内容
     */
    private byte[] getLocalFile(String objectName) throws IOException {
        String localPath = localFileConfig.getBasePath() + "/" + objectName;
        File file = new File(localPath);

        if (!file.exists()) {
            log.error("本地文件不存在: {}", localPath);
            throw new FileNotFoundException("本地文件不存在: " + localPath);
        }

        byte[] content = Files.readAllBytes(file.toPath());
        log.info("从本地获取文件成功: path={}, size={}bytes", localPath, content.length);
        return content;
    }

    /**
     * 获取文件访问 URL
     *
     * @param objectName objectName
     * @return 完整 URL
     */
    public String getFileUrl(String objectName) {
        return ossService.getObjectUrl(objectName);
    }

    /**
     * 删除文件（OSS 和本地）
     *
     * @param objectName objectName
     */
    public void deleteFile(String objectName) {
        // 删除 OSS 文件
        try {
            ossService.deleteFile(objectName);
        } catch (Exception e) {
            log.warn("删除OSS文件失败: objectName={}, error={}", objectName, e.getMessage());
        }

        // 删除本地文件
        if (localFileConfig.getEnabled()) {
            String localPath = localFileConfig.getBasePath() + "/" + objectName;
            File localFile = new File(localPath);
            if (localFile.exists()) {
                try {
                    Files.delete(localFile.toPath());
                    log.info("本地文件删除成功: path={}", localPath);
                } catch (IOException e) {
                    log.warn("删除本地文件失败: path={}, error={}", localPath, e.getMessage());
                }
            }
        }
    }

    /**
     * 获取文件名
     *
     * @param objectName objectName
     * @return 文件名
     */
    public String getFilename(String objectName) {
        return ossService.getFilename(objectName);
    }

    /**
     * 检查文件是否存在
     *
     * @param objectName objectName
     * @return 是否存在
     */
    public boolean fileExists(String objectName) {
        return ossService.doesObjectExist(objectName);
    }
}