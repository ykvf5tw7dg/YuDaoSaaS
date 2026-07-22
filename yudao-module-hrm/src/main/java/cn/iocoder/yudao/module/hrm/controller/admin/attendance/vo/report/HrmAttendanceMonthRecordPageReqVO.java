package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.report;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.validator.constraints.Range;

import java.time.YearMonth;

@Schema(description = "管理后台 - HRM 员工月度考勤汇总分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmAttendanceMonthRecordPageReqVO extends PageParam {

    @Schema(description = "员工姓名或工号，模糊匹配", example = "张三")
    private String search;

    @Schema(description = "员工编号", example = "1024")
    private Long employeeId;

    @Schema(description = "部门编号", example = "100")
    private Long deptId;

    @Schema(description = "月份", requiredMode = Schema.RequiredMode.REQUIRED, example = "2026-07")
    @NotNull(message = "月份不能为空")
    private YearMonth month;

    @Schema(description = "是否全勤", example = "1")
    @Range(min = 0, max = 1, message = "是否全勤必须是 0 或 1")
    private Integer fullAttendance;

}
