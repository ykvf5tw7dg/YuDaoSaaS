package cn.iocoder.yudao.module.oa.controller.admin.travel.vo.travel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 出差管理新增/修改 Request VO")
@Data
public class TravelSaveReqVO {

    @Schema(description = "ID", example = "18149")
    private Long id;

    @Schema(description = "出差事由", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "出差事由不能为空")
    private String title;

    @Schema(description = "出差人姓名", example = "张三")
    private String travelerName;

    @Schema(description = "部门名称", example = "技术部")
    private String deptName;

    @Schema(description = "目的地城市", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "目的地不能为空")
    private String destination;

    @Schema(description = "开始日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "开始日期不能为空")
    private LocalDate startDate;

    @Schema(description = "结束日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "结束日期不能为空")
    private LocalDate endDate;

    @Schema(description = "出行方式：plane-飞机, train-火车, car-汽车, self-drive-自驾", example = "plane")
    private String transportType;

    @Schema(description = "交通费用", example = "1000.00")
    private BigDecimal expenseTransport;

    @Schema(description = "住宿费用", example = "500.00")
    private BigDecimal expenseHotel;

    @Schema(description = "餐饮费用", example = "300.00")
    private BigDecimal expenseMeal;

    @Schema(description = "其他费用", example = "200.00")
    private BigDecimal expenseOther;

    @Schema(description = "附件，逗号分隔", example = "https://example.com/file1.png,https://example.com/file2.png")
    private String attachmentUrls;

    @Schema(description = "备注", example = "客户项目出差")
    private String remark;

}
