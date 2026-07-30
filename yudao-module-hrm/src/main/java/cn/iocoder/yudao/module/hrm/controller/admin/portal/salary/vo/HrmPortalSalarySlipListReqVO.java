package cn.iocoder.yudao.module.hrm.controller.admin.portal.salary.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

import java.time.YearMonth;

// TODO @AI：换行
@Schema(description = "管理后台 - HRM 员工端工资条列表 Request VO")
@Data
public class HrmPortalSalarySlipListReqVO {
    // TODO @AI：不使用 YearMonth 来接收参数，看看别的模块
    @Schema(description = "开始月份", example = "2026-01")
    private YearMonth startMonth;
    @Schema(description = "结束月份", example = "2026-12")
    private YearMonth endMonth;
    @Schema(description = "排序类型", example = "1")
    @Range(min = 1, max = 2, message = "排序类型必须在 1 到 2 之间")
    private Integer orderType;
    @Schema(description = "排序方向", example = "1")
    @Range(min = 1, max = 2, message = "排序方向必须在 1 到 2 之间")
    private Integer order;
}
