package com.jyc.module.recruit.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 咨询管理 VO
 */
@Data
@Schema(description = "咨询管理 VO")
public class ConsultationVO {

    @Schema(description = "咨询ID", example = "1")
    private Long id;

    @Schema(description = "用户ID", example = "1001")
    private Long userId;

    @Schema(description = "申请ID", example = "2001")
    private Long applicationId;

    @Schema(description = "状态：未联系 / 已联系", example = "未联系")
    private String status;

    @Schema(description = "联系时间")
    private LocalDateTime contactTime;

    @Schema(description = "联系备注", example = "电话沟通，用户有意向")
    private String contactNote;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    // ========== 以下为 JOIN 字段 ==========

    @Schema(description = "姓名（来自 experience_application）", example = "张三")
    private String name;

    @Schema(description = "电话（来自 experience_application）", example = "13800138000")
    private String phone;

    @Schema(description = "简历URL（来自 experience_application）", example = "https://oss.example.com/resume/1.pdf")
    private String resumeUrl;

    @Schema(description = "匹配分数（来自 experience_report）", example = "85.5")
    private Double matchScore;

    @Schema(description = "得分等级（来自 experience_report）")
    private String scoreLevel;

    @Schema(description = "维度得分（来自 experience_report，JSON）")
    private String dimensions;

    @Schema(description = "评估总结（来自 experience_report）")
    private String summary;
}
