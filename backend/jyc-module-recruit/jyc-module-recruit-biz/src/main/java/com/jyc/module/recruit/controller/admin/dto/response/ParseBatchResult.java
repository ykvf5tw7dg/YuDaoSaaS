package com.jyc.module.recruit.controller.admin.dto.response;

import lombok.Data;
import java.util.Map;

/**
 * 批量解析简历结果
 * 每条记录对应一个文件，包含成功/失败状态
 */
@Data
public class ParseBatchResult {
    /** 文件名 */
    private String fileName;

    /** 是否解析成功 */
    private boolean success;

    /** 解析后的结构化数据（成功时有值） */
    private Map<String, Object> data;

    /** 错误信息（失败时有值） */
    private String error;

    /** 文件大小（字节） */
    private long size;

    /** 关联的岗位ID（可选，用户选择岗位后传入） */
    private Integer jobId;

    /** 关联的岗位名称（可选） */
    private String positionName;
}
