package cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 产品分类属性绑定 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpProductCategoryPropertiesCategoryMapRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "20938")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "类别属性", requiredMode = Schema.RequiredMode.REQUIRED, example = "8374")
    @ExcelProperty("类别属性")
    private Long productCategoryPropertiesId;

    @Schema(description = "产品分类id", example = "25229")
    @ExcelProperty("产品分类id")
    private Long productCategoryId;

    @Schema(description = "产品分类", example = "25229")
    @ExcelProperty("产品分类")
    private String productCategoryValue;

    @Schema(description = "类别属性值")
    @ExcelProperty("类别属性值")
    private String productCategoryPropertiesValue;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}