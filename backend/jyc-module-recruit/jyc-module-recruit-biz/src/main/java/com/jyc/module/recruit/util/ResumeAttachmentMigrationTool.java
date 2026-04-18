package com.jyc.module.recruit.util;

import cn.iocoder.yudao.module.infra.api.file.FileApi;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

/**
 * 简历附件迁移工具
 * 将本地历史附件批量迁移到OSS
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ResumeAttachmentMigrationTool {

    private final ResumeMapper resumeMapper;
    private final FileApi fileApi;

    // 本地附件存储路径
    private static final String LOCAL_ATTACHMENT_PATH = System.getProperty("user.home") + "/uploads/resumes";

    /**
     * 执行迁移
     * @return 迁移结果统计
     */
    public MigrationResult migrate() {
        log.info("开始简历附件迁移...");

        MigrationResult result = new MigrationResult();

        // 1. 查询所有简历
        List<ResumeDO> resumes = resumeMapper.selectList(
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<ResumeDO>()
                .isNotNull(ResumeDO::getResumeAttachment)
                .eq(ResumeDO::getDeleted, 0)
        );

        result.totalCount = resumes.size();
        log.info("共找到 {} 条简历记录", result.totalCount);

        // 2. 遍历处理
        for (ResumeDO resume : resumes) {
            String attachmentPath = resume.getResumeAttachment();

            // 判断是否为本地路径（非http开头）
            if (attachmentPath != null && !attachmentPath.startsWith("http")) {
                result.localCount++;

                // 读取本地文件
                File localFile = new File(LOCAL_ATTACHMENT_PATH, attachmentPath);
                if (localFile.exists()) {
                    try {
                        byte[] content = Files.readAllBytes(localFile.toPath());

                        // 上传到OSS
                        String newUrl = fileApi.createFile(attachmentPath, attachmentPath, content);

                        // 更新数据库
                        resume.setResumeAttachment(newUrl);
                        resumeMapper.updateById(resume);

                        result.migratedCount++;
                        log.info("迁移成功 - 简历ID: {}, 新URL: {}", resume.getId(), newUrl);

                    } catch (Exception e) {
                        result.failedCount++;
                        log.error("迁移失败 - 简历ID: {}, 错误: {}", resume.getId(), e.getMessage());
                    }
                } else {
                    result.fileNotFoundCount++;
                    log.warn("本地文件不存在 - 简历ID: {}, 路径: {}", resume.getId(), localFile.getAbsolutePath());
                }
            } else {
                result.alreadyMigratedCount++;
            }
        }

        log.info("迁移完成 - 总数: {}, 本地路径: {}, 已迁移: {}, 文件不存在: {}, 失败: {}",
            result.totalCount, result.localCount, result.migratedCount, result.fileNotFoundCount, result.failedCount);

        return result;
    }

    /**
     * 迁移结果统计
     */
    public static class MigrationResult {
        public int totalCount;           // 总记录数
        public int localCount;           // 本地路径记录数
        public int migratedCount;        // 成功迁移数
        public int alreadyMigratedCount; // 已经是OSS URL的记录数
        public int fileNotFoundCount;    // 本地文件不存在数
        public int failedCount;          // 迁移失败数
    }
}