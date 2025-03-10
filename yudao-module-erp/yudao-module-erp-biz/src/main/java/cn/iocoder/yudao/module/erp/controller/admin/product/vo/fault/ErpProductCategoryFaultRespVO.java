package cn.iocoder.yudao.module.erp.controller.admin.product.vo.fault;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - ERP 产品分类故障 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpProductCategoryFaultRespVO {

    @Schema(description = "类别故障编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "23093")
    @ExcelProperty("类别故障编号")
    private Long id;

    @Schema(description = "类别id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3137")
    @ExcelProperty("类别id")
    private Long productCategoryId;

    @Schema(description = "故障部位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "故障部位", converter = DictConvert.class)
    @DictFormat("erp_product_fault_part") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String productFaultPart;

    @Schema(description = "具体故障", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("具体故障")
    private String productFault;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "影响销售")
    @ExcelProperty("影响销售")
    private Boolean ifAffectSale;

    @Schema(description = "影响销售%")
    @ExcelProperty("影响销售%")
    private String affectSalePercentage;

    @Schema(description = "影响销售金额")
    @ExcelProperty("影响销售金额")
    private BigDecimal affectSaleMoney;

    @Schema(description = "影响回收")
    @ExcelProperty("影响回收")
    private Boolean ifAffectRecycle;

    @Schema(description = "影响回收%")
    @ExcelProperty("影响回收%")
    private String affectRecyclePercentage;

    @Schema(description = "影响回收金额")
    @ExcelProperty("影响回收金额")
    private BigDecimal affectRecycleMoney;

}