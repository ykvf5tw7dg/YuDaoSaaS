package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.HrmAttendanceTeamDailyStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Schema(description = "管理后台 - HRM 团队每日考勤明细 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class HrmAttendanceTeamDailyPageReqVO extends PageParam {

    @Schema(description = "考勤日期")
    @NotNull(message = "考勤日期不能为空")
    private LocalDate attendanceDate;

    @Schema(description = "员工姓名或工号", example = "张三")
    private String search;

    @Schema(description = "部门编号", example = "100")
    private Long deptId;

    @Schema(description = "考勤状态", example = "1")
    @InEnum(HrmAttendanceTeamDailyStatusEnum.class)
    private Integer status;

}
