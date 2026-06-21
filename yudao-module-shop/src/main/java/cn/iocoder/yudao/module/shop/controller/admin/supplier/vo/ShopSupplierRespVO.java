package cn.iocoder.yudao.module.shop.controller.admin.supplier.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 供应商 Response VO")
@Data
public class ShopSupplierRespVO {

    @Schema(description = "供应商编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "供应商名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三批发部")
    private String name;

    @Schema(description = "负责人姓名", example = "李四")
    private String contactName;

    @Schema(description = "电话", example = "13800138000")
    private String phone;

    @Schema(description = "地址", example = "批发市场 1 号")
    private String address;

    @Schema(description = "进货总金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000.00")
    private BigDecimal totalPurchaseAmount;

    @Schema(description = "欠款金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
    private BigDecimal debtAmount;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Integer status;

    @Schema(description = "备注", example = "主营饮料")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
