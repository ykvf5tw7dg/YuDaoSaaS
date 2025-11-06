package cn.iocoder.yudao.module.business.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;

@Schema(description = "管理后台 - 订单提货单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OrderBillOfLadingRespVO {
    /**
     * SKU编码
     */
    private String skuCode;

    /**
     * SKU属性
     */
    private String attr;

    /**
     * 数量
     */
    private Integer num;
}
