package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工再入职 Request VO")
@Data
public class HrmEmployeeRehireReqVO {

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工编号不能为空")
    private Long employeeId;

    @Schema(description = "再入职日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "再入职日期不能为空")
    @PastOrPresent(message = "再入职日期不能晚于今天")
    private LocalDate entryDate;

    @Schema(description = "司龄开始时间")
    @PastOrPresent(message = "司龄开始时间不能晚于当前时间")
    private LocalDateTime companyAgeStartDate;

    @Schema(description = "部门编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    @NotNull(message = "部门不能为空")
    private Long deptId;

    @Schema(description = "直属上级员工编号", example = "1")
    private Long leaderEmployeeId;

    @Schema(description = "职位名称", example = "Java 工程师")
    private String postName;

    @Schema(description = "岗位职级", example = "P6")
    private String postLevel;

    @Schema(description = "工作城市", example = "杭州")
    private String workCity;

    @Schema(description = "工作地址", example = "西湖区")
    private String workAddress;

    @Schema(description = "工作详细地址", example = "文三路 1 号")
    private String workDetailAddress;

    @Schema(description = "聘用形式：1 正式，2 非正式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "聘用形式不能为空")
    @InEnum(value = HrmEmployeeTypeEnum.class, message = "聘用形式必须是 {value}")
    private Integer type;

    @Schema(description = "员工状态；正式员工由试用期自动计算", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "员工状态不能为空")
    @InEnum(value = HrmEmployeeStatusEnum.class, message = "员工状态必须是 {value}")
    private Integer status;

    @Schema(description = "试用期，单位月", example = "3")
    @Min(value = 0, message = "试用期不能小于 0")
    @Max(value = 6, message = "试用期不能超过 6 个月")
    private Integer probation;

    @Schema(description = "再入职备注")
    private String remark;

}
