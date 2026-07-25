package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.socialsecurity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 员工社保信息保存 Request VO")
@Data
public class HrmEmployeeSocialSecuritySaveReqVO {

    @Schema(description = "员工社保信息编号", example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工不能为空")
    private Long employeeId;

    @Schema(description = "是否首次参保", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否首次参保不能为空")
    private Boolean firstSocialSecurity;

    @Schema(description = "是否首次缴纳公积金", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
    @NotNull(message = "是否首次缴纳公积金不能为空")
    private Boolean firstAccumulationFund;

    @Schema(description = "社保账号", example = "SB20260001")
    @Size(max = 64, message = "社保账号不能超过 64 个字符")
    private String socialSecurityNumber;

    @Schema(description = "公积金账号", example = "GJJ20260001")
    @Size(max = 64, message = "公积金账号不能超过 64 个字符")
    private String accumulationFundNumber;

    @Schema(description = "社保起缴月份", example = "2026-07-01")
    private LocalDate socialSecurityStartMonth;

    @Schema(description = "社保方案编号", example = "1024")
    private Long schemeId;

}
