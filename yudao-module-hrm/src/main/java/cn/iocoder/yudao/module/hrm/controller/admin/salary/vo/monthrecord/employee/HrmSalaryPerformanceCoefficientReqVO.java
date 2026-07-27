package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

// TODO @AI：换行；
@Schema(description = "管理后台 - HRM 绩效系数查询 Request VO")
@Data
public class HrmSalaryPerformanceCoefficientReqVO {

    @NotNull(message = "年份不能为空")
    @Schema(description = "年份")
    private Integer year;
    @NotNull(message = "月份不能为空")
    @Schema(description = "月份")
    private Integer month;
    @Schema(description = "员工编号列表")
    private List<Long> employeeIds;

}
