package com.jyc.module.recruit.controller.admin.dto.response;

import lombok.Data;

/**
 * 岗位Excel导入结果
 * 每条记录对应Excel中的一行数据，包含成功/失败状态
 */
@Data
public class ImportJobResult {
    /** 文件名 */
    private String fileName;

    /** 是否导入成功 */
    private boolean success;

    /** 岗位名称 */
    private String positionName;

    /** 创建后的岗位ID（成功时有值） */
    private Integer jobId;

    /** 错误信息（失败时有值） */
    private String error;

    /** 文件大小（字节） */
    private long size;
}
