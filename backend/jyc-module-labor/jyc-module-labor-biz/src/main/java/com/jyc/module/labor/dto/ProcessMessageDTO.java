package com.jyc.module.labor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 处理进度消息DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcessMessageDTO {

    /**
     * 消息类型
     */
    private String type;

    /**
     * 消息内容
     */
    private String message;

    /**
     * 当前进度（0-100）
     */
    private Integer progress;

    /**
     * 当前处理的员工姓名
     */
    private String currentEmployee;

    /**
     * 已处理数量
     */
    private Integer processedCount;

    /**
     * 总数量
     */
    private Integer totalCount;

    /**
     * 成功数量
     */
    private Integer successCount;

    /**
     * 失败数量
     */
    private Integer failedCount;

    /**
     * 错误信息
     */
    private String error;

    /**
     * 时间戳
     */
    private Long timestamp;

    /**
     * 创建信息消息
     */
    public static ProcessMessageDTO info(String message) {
        return ProcessMessageDTO.builder()
                .type("info")
                .message(message)
                .timestamp(System.currentTimeMillis())
                .build();
    }

    /**
     * 创建成功消息
     */
    public static ProcessMessageDTO success(String message) {
        return ProcessMessageDTO.builder()
                .type("success")
                .message(message)
                .timestamp(System.currentTimeMillis())
                .build();
    }

    /**
     * 创建错误消息
     */
    public static ProcessMessageDTO error(String message, String error) {
        return ProcessMessageDTO.builder()
                .type("error")
                .message(message)
                .error(error)
                .timestamp(System.currentTimeMillis())
                .build();
    }

    /**
     * 创建进度消息
     */
    public static ProcessMessageDTO progress(String message, int progress, 
            int processedCount, int totalCount, int successCount, int failedCount) {
        return ProcessMessageDTO.builder()
                .type("progress")
                .message(message)
                .progress(progress)
                .processedCount(processedCount)
                .totalCount(totalCount)
                .successCount(successCount)
                .failedCount(failedCount)
                .timestamp(System.currentTimeMillis())
                .build();
    }

    /**
     * 创建完成消息
     */
    public static ProcessMessageDTO completed(int successCount, int failedCount) {
        return ProcessMessageDTO.builder()
                .type("completed")
                .message("处理完成")
                .progress(100)
                .successCount(successCount)
                .failedCount(failedCount)
                .timestamp(System.currentTimeMillis())
                .build();
    }
}