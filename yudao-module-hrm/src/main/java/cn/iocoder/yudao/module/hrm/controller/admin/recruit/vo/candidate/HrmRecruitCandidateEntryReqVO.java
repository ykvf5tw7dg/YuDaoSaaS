package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 招聘候选人转员工 Request VO")
@Data
public class HrmRecruitCandidateEntryReqVO {

    @Schema(description = "候选人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "候选人编号不能为空")
    private Long id;

    @Schema(description = "工号", requiredMode = Schema.RequiredMode.REQUIRED, example = "HRM001")
    @NotBlank(message = "工号不能为空")
    @Size(max = 100, message = "工号长度不能超过 100 个字符")
    private String jobNumber;

    @Schema(description = "入职日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "入职日期不能为空")
    private LocalDate entryDate;

    @Schema(description = "入职状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "入职状态不能为空")
    @InEnum(value = HrmEmployeeEntryStatusEnum.class, message = "入职状态必须是 {value}")
    private Integer entryStatus;

    @Schema(description = "员工状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "员工状态不能为空")
    private Integer employeeStatus;

    @Schema(description = "聘用形式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "聘用形式不能为空")
    private Integer employmentForm;

    @Schema(description = "试用期，单位月；0 表示无试用期", requiredMode = Schema.RequiredMode.REQUIRED,
            example = "3")
    @NotNull(message = "试用期不能为空")
    @Min(value = 0, message = "试用期不能小于 0 个月")
    @Max(value = 12, message = "试用期不能大于 12 个月")
    private Integer probation;

}
