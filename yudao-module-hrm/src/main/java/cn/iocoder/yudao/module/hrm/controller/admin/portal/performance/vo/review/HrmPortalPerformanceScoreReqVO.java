package cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.review;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 员工端绩效评分 Request VO")
@Data
public class HrmPortalPerformanceScoreReqVO {

    @NotNull(message = "员工绩效考核不能为空")
    @Schema(description = "员工绩效考核编号")
    private Long assessmentId;

    @Schema(description = "评分阶段编号")
    private Long reviewStageId;

    @Schema(description = "说明")
    private String comment;

    @Schema(description = "自评说明")
    private String selfComment;

    @Schema(description = "评分人说明")
    private String reviewerComment;

    // TODO @AI：quotas；看看其他 VO 有没类似问题
    @Valid
    @Schema(description = "指标列表")
    private List<HrmPortalPerformanceQuotaSaveReqVO> quotaList;

}
