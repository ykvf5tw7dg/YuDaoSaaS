package cn.iocoder.yudao.module.erp.controller.admin.product.vo.category;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - ERP 产品分类部位 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpProductCategoryPartRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7428")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "类别", requiredMode = Schema.RequiredMode.REQUIRED, example = "6029")
    @ExcelProperty("类别")
    private Long productCategoryId;

    @Schema(description = "部位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "部位", converter = DictConvert.class)
    @DictFormat("erp_product_fault_part") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String productFaultPart;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}