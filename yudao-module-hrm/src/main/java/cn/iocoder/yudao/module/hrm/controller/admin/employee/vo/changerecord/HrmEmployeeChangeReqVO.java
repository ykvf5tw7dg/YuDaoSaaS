package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeReasonEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 员工异动 Request VO")
@Data
public class HrmEmployeeChangeReqVO {

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工编号不能为空")
    private Long employeeId;

    @Schema(description = "异动原因", example = "1")
    @InEnum(value = HrmEmployeeChangeReasonEnum.class, message = "异动原因必须是 {value}")
    private Integer reason;

    @Schema(description = "新部门编号", example = "200")
    private Long newDeptId;

    @Schema(description = "新岗位名称")
    private String newPostName;

    @Schema(description = "新职级")
    private String newPostLevel;

    @Schema(description = "新工作地点")
    private String newWorkAddress;

    @Schema(description = "新直属上级员工编号")
    private Long newLeaderEmployeeId;

    @Schema(description = "试用期，单位：月")
    private Integer probation;

    @Schema(description = "生效日期")
    private LocalDate effectTime;

    @Schema(description = "备注")
    private String remark;

}
