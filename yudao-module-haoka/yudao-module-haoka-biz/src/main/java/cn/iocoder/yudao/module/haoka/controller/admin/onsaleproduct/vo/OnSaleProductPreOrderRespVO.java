package cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.HaoKaProductRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapi.vo.SuperiorApiRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig.vo.SuperiorProductConfigRespVO;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 在售产品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OnSaleProductPreOrderRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10064")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "产品", requiredMode = Schema.RequiredMode.REQUIRED, example = "17875")
    @ExcelProperty("产品")
    private Long parentProductId;

     private SuperiorProductConfigRespVO superiorProductConfigRespVO;

     private SuperiorApiRespVO superiorApiRespVO;

     private ApiFrom apiFrom;

    @ExcelIgnore
    @Schema(description = "产品", requiredMode = Schema.RequiredMode.REQUIRED)
    private HaoKaProductRespVO parentProduct;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品名称")
    private String name;

    @Schema(description = "商家编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商家编码")
    private String sku;

    @Schema(description = "商品注意点")
    @ExcelProperty("商品注意点")
    private String precautions;

    @Schema(description = "卖点，使用逗号隔开")
    @ExcelProperty("卖点，使用逗号隔开")
    private String sellingPoints;



    @Schema(description = "产品主图")
    @ExcelProperty("产品主图")
    private String mainImg;

    @Schema(description = "商品分享图")
    @ExcelProperty("商品分享图")
    private String shareImg;

    @Schema(description = "商品详情")
    @ExcelProperty("商品详情")
    private String detail;

    @Schema(description = "其他备注")
    @ExcelProperty("其他备注")
    private String otherNote;

    @Schema(description = "月租")
    @ExcelProperty("月租")
    private String monthlyRent;

    @Schema(description = "语言通话")
    @ExcelProperty("语言通话")
    private String voiceCall;

    @Schema(description = "通用流量")
    @ExcelProperty("通用流量")
    private String universalTraffic;

    @Schema(description = "定向流量")
    @ExcelProperty("定向流量")
    private String targetedTraffic;

    @Schema(description = "归属地")
    @ExcelProperty("归属地")
    private String belongArea;

    @Schema(description = "套餐详情")
    @ExcelProperty("套餐详情")
    private String packageDetails;

    @Schema(description = "套餐优惠期")
    @ExcelProperty("套餐优惠期")
    private Integer packageDiscountPeriod;

    @Schema(description = "优惠期起始时间:当月，次月，三月")
    @ExcelProperty("优惠期起始时间:当月，次月，三月")
    private Integer packageDiscountPeriodStart;


}
