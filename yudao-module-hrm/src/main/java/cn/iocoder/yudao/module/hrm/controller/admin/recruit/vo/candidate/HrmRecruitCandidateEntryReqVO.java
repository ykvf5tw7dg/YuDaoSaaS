package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 招聘候选人转员工 Request VO")
@Data
public class HrmRecruitCandidateEntryReqVO {

    @Schema(description = "候选人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "候选人编号不能为空")
    private Long id;

    @Schema(description = "工号", example = "HRM001")
    private String jobNumber;

    @Schema(description = "入职日期")
    private LocalDate entryDate;

    @Schema(description = "入职状态", example = "2")
    @InEnum(value = HrmEmployeeEntryStatusEnum.class, message = "入职状态必须是 {value}")
    private Integer entryStatus;

    @Schema(description = "员工状态", example = "2")
    private Integer employeeStatus;

    @Schema(description = "聘用形式", example = "1")
    private Integer employmentForm;

    @Schema(description = "试用期，单位月；0 表示无试用期", example = "3")
    private Integer probation;

}
