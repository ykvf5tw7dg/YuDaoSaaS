package cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - CRM 成交订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CrmDealOrderRespVO {

    @Schema(description = "订单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10430")
    @ExcelProperty("订单编号")
    private Long id;

    @Schema(description = "订单名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "年度续费订单")
    @ExcelProperty("订单名称")
    private String name;

    @Schema(description = "订单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "DD202401010001")
    @ExcelProperty("订单编号")
    private String no;

    @Schema(description = "客户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18336")
    @ExcelProperty("客户编号")
    private Long customerId;
    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "商机编号", example = "10864")
    @ExcelProperty("商机编号")
    private Long businessId;
    @Schema(description = "商机名称", example = "10864")
    @ExcelProperty("商机名称")
    private String businessName;

    @Schema(description = "联系人编号", example = "10864")
    private Long contactId;
    @Schema(description = "联系人名称", example = "小李")
    @ExcelProperty("联系人名称")
    private String contactName;

    @Schema(description = "负责人编号", example = "25682")
    @ExcelProperty("负责人编号")
    private Long ownerUserId;
    @Schema(description = "负责人名称", example = "张三")
    @ExcelProperty("负责人名称")
    private String ownerUserName;
    @Schema(description = "负责人部门")
    @ExcelProperty("负责人部门")
    private String ownerUserDeptName;

    @Schema(description = "成交时间")
    @ExcelProperty("成交时间")
    private LocalDateTime orderTime;

    @Schema(description = "产品总金额", example = "19510")
    @ExcelProperty("产品总金额")
    private BigDecimal totalProductPrice;

    @Schema(description = "整单折扣")
    @ExcelProperty("整单折扣")
    private BigDecimal discountPercent;

    @Schema(description = "成交金额", example = "5617")
    @ExcelProperty("成交金额")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "本次成交包含续费与增购")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "是否归档", example = "false")
    @ExcelProperty("是否归档")
    private Boolean archived;

    @Schema(description = "归档时间")
    @ExcelProperty("归档时间")
    private LocalDateTime archiveTime;

    @Schema(description = "归档原因")
    @ExcelProperty("归档原因")
    private String archiveReason;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建人名称")
    @ExcelProperty("创建人名称")
    private String creatorName;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

}
