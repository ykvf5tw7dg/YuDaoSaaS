package cn.iocoder.yudao.module.erp.controller.admin.product.vo.category;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - ERP 产品分类属性 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpProductCategoryPropertiesRespVO {

    @Schema(description = "类别属性编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7176")
    @ExcelProperty("类别属性编号")
    private Long id;

    @Schema(description = "类别属性id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5877")
    @ExcelProperty("类别属性id")
    private Long productCategoryId;

    @Schema(description = "是否单数属性", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否单数属性", converter = DictConvert.class)
    @DictFormat("infra_boolean_string") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Boolean ifSingleProperty;

    @Schema(description = "设备属性英文")
    @ExcelProperty("设备属性英文")
    private String productPropertiesEn;

    @Schema(description = "设备属性中文")
    @ExcelProperty("设备属性中文")
    private String productPropertiesCn;

    @Schema(description = "是否必填", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否必填", converter = DictConvert.class)
    @DictFormat("infra_boolean_string") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Boolean ifRequired;

    @Schema(description = "产品属性分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "产品属性分类", converter = DictConvert.class)
    @DictFormat("infra_boolean_string") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Boolean productPropertiesCategory;

    @Schema(description = "是否允许记录sn", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否允许记录sn")
    private Boolean ifSn;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}