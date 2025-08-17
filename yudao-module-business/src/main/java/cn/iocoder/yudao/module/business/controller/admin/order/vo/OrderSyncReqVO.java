package cn.iocoder.yudao.module.business.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

@Schema(description = "管理后台 - 订单同步请求 VO")
@Data
public class OrderSyncReqVO {

    @Schema(description = "平台ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "平台ID不能为空")
    private String platformId;
    
    @Schema(description = "交易创建时间")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime created;
    
    @Schema(description = "交易结束时间")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;
    
    @Schema(description = "买家OpenID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "买家OpenID不能为空")
    private String buyerOpenId;
    
    @Schema(description = "物流信息列表")
    private List<LogisticsInfo> logisticsInfoList;
    
    @Schema(description = "支付时间")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime payTime;
    
    @Schema(description = "支付金额")
    private BigDecimal payment;
    
    @Schema(description = "收货人城市")
    private String receiverCity;
    
    @Schema(description = "收货人区县")
    private String receiverDistrict;
    
    @Schema(description = "收货人省份")
    private String receiverState;
    
    @Schema(description = "卖家价格")
    private BigDecimal sellerPrice;
    
    @Schema(description = "交易状态")
    private String status;
    
    @Schema(description = "交易状态描述")
    private String statusDesc;
    
    @Schema(description = "交易ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "交易ID不能为空")
    private String tid;
    
    @Schema(description = "总费用")
    private BigDecimal totalFee;
    
    @Schema(description = "总促销金额")
    private BigDecimal totalPromotionAmount;

    @Schema(description = "退款状态")
    private String refundStatus;

    @Schema(description = "退款状态描述")
    private String refundStatusStr;
    
    @Schema(description = "发货时间")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime shipTime;

    @Schema(description = "订单子项列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "订单子项列表不能为空")
    private List<OrderItem> orderItems;

    @Schema(description = "物流信息")
    @Data
    public static class LogisticsInfo {
        
        @Schema(description = "物流单号")
        private String ydNo;
        
        @Schema(description = "物流公司")
        private String companyName;
    }

    @Schema(description = "订单子项")
    @Data
    public static class OrderItem {
        
        @Schema(description = "交易ID", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "交易ID不能为空")
        private String tid;
        
        @Schema(description = "订单ID", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "订单ID不能为空")
        private String oid;
        
        @Schema(description = "SKU ID")
        private String skuId;
        
        @Schema(description = "商品标题")
        private String title;
        
        @Schema(description = "订单退款标签状态")
        private String orderRefundTagsStatus;
        
        @Schema(description = "订单状态")
        private String orderStatus;
        
        @Schema(description = "订单状态描述")
        private String orderStatusDesc;
        
        @Schema(description = "外部商品ID")
        private String outerId;
        
        @Schema(description = "外部SKU ID")
        private String outerSkuId;
        
        @Schema(description = "SKU价格")
        private BigDecimal skuPrice;
        
        @Schema(description = "SKU属性名称")
        private String skuPropertiesName;
        
        @Schema(description = "SKU简短属性名称")
        private String skuShortPropertiesName;
        
        @Schema(description = "购买数量")
        private Integer num;
        
        @Schema(description = "商品图片路径")
        private String picPath;
        
        @Schema(description = "物流单号")
        private String logisticNo;
        
        @Schema(description = "物流公司")
        private String logisticCompany;
        
        @Schema(description = "支付金额")
        private BigDecimal payment;
        
        @Schema(description = "调整金额")
        private BigDecimal adjustAmount;

        @Schema(description = "退款状态")
        private String refundStatus;

        @Schema(description = "退款状态描述")
        private String refundStatusStr; 
    }
}
