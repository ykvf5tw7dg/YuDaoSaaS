package cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.process;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 员工端绩效申诉 Request VO")
@Data
public class HrmPortalPerformanceAppealReqVO {

    @NotNull(message = "员工绩效考核不能为空")
    @Schema(description = "员工绩效考核编号")
    private Long assessmentId;

    @NotBlank(message = "申诉原因不能为空")
    @Schema(description = "申诉原因")
    private String appealReason;

    @Schema(description = "申诉附件地址列表")
    private List<String> appealFileUrls;

    @NotNull(message = "退回评分节点不能为空")
    @Schema(description = "退回评分节点编号列表")
    private List<Long> reviewStageIds;

}
