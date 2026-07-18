package cn.iocoder.yudao.module.oa.controller.admin.travel.vo.travel;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.ExcelProperty;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 出差管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TravelRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18149")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "出差事由", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("出差事由")
    private String title;

    @Schema(description = "出差人姓名", example = "张三")
    @ExcelProperty("出差人姓名")
    private String travelerName;

    @Schema(description = "部门名称", example = "技术部")
    @ExcelProperty("部门名称")
    private String deptName;

    @Schema(description = "目的地城市", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("目的地城市")
    private String destination;

    @Schema(description = "开始日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("开始日期")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate startDate;

    @Schema(description = "结束日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("结束日期")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate endDate;

    @Schema(description = "出行方式：plane-飞机, train-火车, car-汽车, self-drive-自驾", example = "plane")
    @ExcelProperty("出行方式")
    private String transportType;

    @Schema(description = "出差天数")
    @ExcelProperty("出差天数")
    private Integer days;

    @Schema(description = "交通费用", example = "1000.00")
    @ExcelProperty("交通费用")
    private BigDecimal expenseTransport;

    @Schema(description = "住宿费用", example = "500.00")
    @ExcelProperty("住宿费用")
    private BigDecimal expenseHotel;

    @Schema(description = "餐饮费用", example = "300.00")
    @ExcelProperty("餐饮费用")
    private BigDecimal expenseMeal;

    @Schema(description = "其他费用", example = "200.00")
    @ExcelProperty("其他费用")
    private BigDecimal expenseOther;

    @Schema(description = "合计费用", example = "2000.00")
    @ExcelProperty("合计费用")
    private BigDecimal expenseTotal;

    @Schema(description = "出差补助", example = "400.00")
    @ExcelProperty("出差补助")
    private BigDecimal allowance;

    @Schema(description = "附件", example = "https://example.com/file1.png")
    @ExcelProperty("附件")
    private String attachmentUrls;

    @Schema(description = "状态：draft-草稿, active-出差中, completed-已完成, cancelled-已取消", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("状态")
    private String status;

    @Schema(description = "备注", example = "客户项目出差")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    /**
     * 合计费用 = 交通费用 + 住宿费用 + 餐饮费用 + 其他费用
     */
    public BigDecimal getExpenseTotal() {
        BigDecimal total = BigDecimal.ZERO;
        if (expenseTransport != null) {
            total = total.add(expenseTransport);
        }
        if (expenseHotel != null) {
            total = total.add(expenseHotel);
        }
        if (expenseMeal != null) {
            total = total.add(expenseMeal);
        }
        if (expenseOther != null) {
            total = total.add(expenseOther);
        }
        return total;
    }

}
