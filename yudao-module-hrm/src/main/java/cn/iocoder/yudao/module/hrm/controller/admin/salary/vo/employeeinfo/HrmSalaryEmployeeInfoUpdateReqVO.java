package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.employeeinfo;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option.HrmSalaryOptionValueVO;
import cn.iocoder.yudao.module.hrm.enums.salary.employee.HrmSalaryChangeReasonEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.employee.HrmSalaryChangeRecordTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - HRM 员工薪资信息修改 Request VO")
@Data
public class HrmSalaryEmployeeInfoUpdateReqVO {

    @Schema(description = "定薪/调薪记录编号；编辑待生效或已取消记录时传入", example = "1024")
    private Long id;

    @NotNull(message = "员工不能为空")
    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long employeeId;

    @NotNull(message = "记录类型不能为空")
    @InEnum(value = HrmSalaryChangeRecordTypeEnum.class, message = "记录类型必须是 {value}")
    @Schema(description = "记录类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer recordType;

    @NotNull(message = "调整原因不能为空")
    @InEnum(value = HrmSalaryChangeReasonEnum.class, message = "调整原因必须是 {value}")
    @Schema(description = "调整原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer changeReason;

    @Schema(description = "生效日期")
    private LocalDateTime effectTime;

    @Schema(description = "调整前正式工资", example = "20000")
    private BigDecimal beforeTotal;

    @Schema(description = "调整前试用期工资", example = "18000")
    private BigDecimal probationBeforeTotal;

    @Schema(description = "备注", example = "年度调薪")
    private String remark;

    @Valid
    @Schema(description = "薪资项列表")
    private List<HrmSalaryOptionValueVO> salaryOptions;

    @Valid
    @Schema(description = "试用期薪资项列表")
    private List<HrmSalaryOptionValueVO> probationSalaryOptions;

}
