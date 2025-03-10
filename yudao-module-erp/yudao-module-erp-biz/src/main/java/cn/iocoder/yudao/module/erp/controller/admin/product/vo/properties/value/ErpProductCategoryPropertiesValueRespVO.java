package cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - ERP 产品分类属性值 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpProductCategoryPropertiesValueRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12742")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "产品分类属性", requiredMode = Schema.RequiredMode.REQUIRED, example = "19012")
    @ExcelProperty(value = "产品分类属性", converter = DictConvert.class)
    @DictFormat("erp_product_common_properties") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Long productCategoryPropertiesId;

    @Schema(description = "产品分类属性值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("产品分类属性值")
    private String productCategoryPropertiesValue;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}