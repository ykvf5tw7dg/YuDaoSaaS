package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

// TODO @AI：换行；
@Schema(description = "管理后台 - HRM 月度工资表创建 Request VO")
@Data
public class HrmSalaryMonthRecordCreateReqVO {
    @NotNull(message = "年份不能为空")
    @Schema(description = "年份")
    private Integer year;
    @NotNull(message = "月份不能为空")
    @Schema(description = "月份")
    private Integer month;
    @Schema(description = "标题")
    private String title;
    @Schema(description = "开始日期")
    private LocalDateTime startDate;
    @Schema(description = "结束日期")
    private LocalDateTime endDate;
}
