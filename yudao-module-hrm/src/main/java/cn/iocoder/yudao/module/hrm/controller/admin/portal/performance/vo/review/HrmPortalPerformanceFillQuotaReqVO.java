package cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.review;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 员工端绩效指标填写 Request VO")
@Data
public class HrmPortalPerformanceFillQuotaReqVO {

    @NotNull(message = "员工绩效考核不能为空")
    @Schema(description = "员工绩效考核编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long assessmentId;

    @Valid
    @Schema(description = "指标列表")
    private List<HrmPortalPerformanceQuotaSaveReqVO> quotas;

}
