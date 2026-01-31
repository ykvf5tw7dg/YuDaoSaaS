package com.jyc.module.recruit.controller.admin.dto.response;

import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 简历分析响应 DTO
 */
@Data
@Schema(description = "简历分析响应")
public class ResumeAnalyzeResponse {

    @Schema(description = "简历ID", example = "1")
    private Integer id;

    @Schema(description = "简历ID（兼容字段）", example = "1")
    private Integer resumeId;

    @Schema(description = "分析数据")
    private ResumeAnalysisDO analysisData;

    @Schema(description = "分析版本", example = "2.0")
    private String analysisVersion;

    @Schema(description = "分析时间戳", example = "2023-01-01T10:00:00")
    private LocalDateTime analysisTimestamp;

    @Schema(description = "创建时间", example = "2023-01-01T10:00:00")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2023-01-01T10:00:00")
    private LocalDateTime updateTime;
}
