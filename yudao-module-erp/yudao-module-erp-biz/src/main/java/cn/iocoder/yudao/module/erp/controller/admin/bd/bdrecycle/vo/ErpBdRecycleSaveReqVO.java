package cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 回收单新增/修改 Request VO")
@Data
public class ErpBdRecycleSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14231")
    private Long id;

    @Schema(description = "回收单编号", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "回收单编号不能为空")
    private String no;

    @Schema(description = "是否是父回收单", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否是父回收单不能为空")
    private Boolean ifParent;

    @Schema(description = "父回收单编号", example = "从本表中if_parent为true")
    private String parentNo;

    @Schema(description = "回收状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "回收状态不能为空")
    private Integer status;

    @Schema(description = "回收类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "回收类型不能为空")
    private Integer type;

    @Schema(description = "供应商编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "从供应商表获取")
    @NotNull(message = "供应商编号不能为空")
    private Long supplierId;

    @Schema(description = "分配时间")
    private LocalDateTime fpTime;

    @Schema(description = "要求完成时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "要求完成时间不能为空")
    private LocalDateTime requestEndTime;

    @Schema(description = "接单时间")
    private LocalDateTime pickOrderTime;

    @Schema(description = "预计上门时间")
    private LocalDateTime preArriveCustomerTime;

    @Schema(description = "上门时间")
    private LocalDateTime arriveCustomerTime;

    @Schema(description = "开始回收时间")
    private LocalDateTime startRecycleTime;

    @Schema(description = "结束回收时间")
    private LocalDateTime endRecycleTime;

    @Schema(description = "到达仓库时间")
    private LocalDateTime arriveWarehouseTime;

    @Schema(description = "合计数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "23077")
    @NotNull(message = "合计数量不能为空")
    private BigDecimal totalCount;

    @Schema(description = "合计价格，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "29452")
    @NotNull(message = "合计价格，单位：元不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "总重量，单位：kg", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    @NotNull(message = "总重量，单位：kg不能为空")
    private BigDecimal totalWeight;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "回收者", example = "25019")
    private Long recycleUserId;

    @Schema(description = "联系人名", example = "芋艿")
    private String connUsername;

    @Schema(description = "联系人手机")
    private String connUserTel;

    @Schema(description = "具体地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "具体地址不能为空")
    private String recycleAddress;

    @Schema(description = "省", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "省不能为空")
    private String province;

    @Schema(description = "市", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "市不能为空")
    private String city;

    @Schema(description = "区/县", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "区/县不能为空")
    private String district;

    @Schema(description = "关联项目经理", requiredMode = Schema.RequiredMode.REQUIRED, example = "从用户表获取")
    @NotNull(message = "关联项目经理不能为空")
    private Long pmId;

    @Schema(description = "关联销售", requiredMode = Schema.RequiredMode.REQUIRED, example = "从用户表获取")
    @NotNull(message = "关联销售不能为空")
    private Long saleId;

    @Schema(description = "回收到场是否超时")
    private Boolean ifRecycleArriveOverTime;

}