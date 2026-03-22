package com.jyc.module.labor.service;

import com.jyc.module.labor.dto.MailConfigDTO;
import com.jyc.module.labor.dto.ProcessMessageDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.function.Consumer;

/**
 * 工资条发送服务接口
 */
public interface SalarySlipService {

    /**
     * 处理工资条文件并发送邮件（使用字节数组）
     *
     * @param salaryFileData   工资表文件数据
     * @param employeeFileData 员工花名册文件数据
     * @param mailConfig       邮件配置
     * @param sessionId        会话ID（用于WebSocket通知）
     * @param progressCallback 进度回调
     * @return 处理结果
     */
    ProcessResult processSalarySlips(
            byte[] salaryFileData,
            byte[] employeeFileData,
            MailConfigDTO mailConfig,
            String sessionId,
            Consumer<ProcessMessageDTO> progressCallback);

    /**
     * 异步处理工资条文件（使用字节数组）
     *
     * @param salaryFileData   工资表文件数据
     * @param employeeFileData 员工花名册文件数据
     * @param mailConfig       邮件配置
     * @param userType         用户类型（用于 WebSocket 消息推送）
     * @param userId           用户ID（用于 WebSocket 消息推送）
     */
    void processSalarySlipsAsync(
            byte[] salaryFileData,
            byte[] employeeFileData,
            MailConfigDTO mailConfig,
            Integer userType,
            Long userId);

    /**
     * 加载邮件配置
     *
     * @param tenantId 租户ID
     * @return 邮件配置
     */
    MailConfigDTO loadMailConfig(Long tenantId);

    /**
     * 保存邮件配置
     *
     * @param mailConfig 邮件配置
     */
    void saveMailConfig(MailConfigDTO mailConfig);

    /**
     * 处理结果
     */
    class ProcessResult {
        private final int totalCount;
        private final int successCount;
        private final int failedCount;
        private final java.util.List<String> errors;

        public ProcessResult(int totalCount, int successCount, int failedCount, java.util.List<String> errors) {
            this.totalCount = totalCount;
            this.successCount = successCount;
            this.failedCount = failedCount;
            this.errors = errors;
        }

        public int getTotalCount() {
            return totalCount;
        }

        public int getSuccessCount() {
            return successCount;
        }

        public int getFailedCount() {
            return failedCount;
        }

        public java.util.List<String> getErrors() {
            return errors;
        }
    }
}