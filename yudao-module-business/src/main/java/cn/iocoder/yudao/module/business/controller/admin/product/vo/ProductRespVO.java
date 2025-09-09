package cn.iocoder.yudao.module.business.controller.admin.product.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 产品管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductRespVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6085")
    @ExcelProperty("产品ID")
    private Long id;

    @Schema(description = "产品分类ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("产品分类ID")
    private Long type;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("产品名称")
    private String name;

    @Schema(description = "别名", example = "芋艿")
    @ExcelProperty("别名")
    private String aliasName;

    @Schema(description = "名称hash", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("名称hash")
    private String hash;

    @Schema(description = "日记图片")
    @ExcelProperty("日记图片")
    private List<String> noteImages;

    @Schema(description = "状态", example = "1")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "成本价")
    @ExcelProperty("成本价")
    private BigDecimal costPrice;

    @Schema(description = "结算价")
    @ExcelProperty("结算价")
    private BigDecimal settlementPrice;

    @Schema(description = "17商品属性")
    @ExcelProperty("17商品属性")
    private String attrs;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}