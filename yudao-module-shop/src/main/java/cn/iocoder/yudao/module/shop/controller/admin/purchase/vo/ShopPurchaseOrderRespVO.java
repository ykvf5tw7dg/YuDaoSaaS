package cn.iocoder.yudao.module.shop.controller.admin.purchase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 进货单 Response VO")
@Data
public class ShopPurchaseOrderRespVO {

    @Schema(description = "进货单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "进货单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "JH202606081200000001")
    private String no;

    @Schema(description = "供应商编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long supplierId;

    @Schema(description = "供应商名称快照", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三批发部")
    private String supplierNameSnapshot;

    @Schema(description = "供应商负责人姓名快照", example = "李四")
    private String supplierContactNameSnapshot;

    @Schema(description = "供应商电话快照", example = "13800138000")
    private String supplierPhoneSnapshot;

    @Schema(description = "供应商地址快照", example = "批发市场 1 号")
    private String supplierAddressSnapshot;

    @Schema(description = "进货单状态：10 未结清，20 已结清，30 已取消", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer status;

    @Schema(description = "进货时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime purchaseTime;

    @Schema(description = "进货总金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000.00")
    private BigDecimal totalAmount;

    @Schema(description = "已付金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
    private BigDecimal paidAmount;

    @Schema(description = "欠款金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "900.00")
    private BigDecimal debtAmount;

    @Schema(description = "取消时间")
    private LocalDateTime cancelTime;

    @Schema(description = "取消原因")
    private String cancelReason;

    @Schema(description = "操作人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long operatorId;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "进货明细")
    private List<ShopPurchaseOrderItemRespVO> items;

}
