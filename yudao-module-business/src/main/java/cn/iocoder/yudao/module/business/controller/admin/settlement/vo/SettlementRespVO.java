package cn.iocoder.yudao.module.business.controller.admin.settlement.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.VO;

import cn.iocoder.yudao.module.business.dal.dataobject.shop.ShopDO;

@Schema(description = "管理后台 - 结算 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SettlementRespVO implements VO {

    @Schema(description = "结算单id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25224")
    @ExcelProperty("结算单id")
    private Long id;

    @Schema(description = "店铺id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21053")
    @ExcelProperty("店铺id")
    @Trans(type = TransType.SIMPLE, target = ShopDO.class, fields = "name", refs = "shopName")
    private Long shopId;

    @Schema(description = "店铺在线id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24464")
    @ExcelProperty("店铺在线id")
    private String shopOnlineId;

    @Schema(description = "结算日期(结算哪天的订单)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("结算日期(结算哪天的订单)")
    private LocalDateTime settlementTime;

    @Schema(description = "结算支付时间")
    @ExcelProperty("结算支付时间")
    private LocalDateTime payTime;

    @Schema(description = "状态(1.已结算, 2.未结算)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态(1.已结算, 2.未结算)")
    private Integer status;

    @Schema(description = "总支付金额", example = "24044")
    @ExcelProperty("总支付金额")
    private BigDecimal totalPayPrice;

    @Schema(description = "总结算价格", example = "13900")
    @ExcelProperty("总结算价格")    
    private BigDecimal totalSettlementPrice;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "店铺名称")
    @ExcelProperty("店铺名称")
    private String shopName;

}