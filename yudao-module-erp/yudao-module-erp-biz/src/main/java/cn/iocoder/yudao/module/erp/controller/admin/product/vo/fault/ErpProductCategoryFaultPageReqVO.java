package cn.iocoder.yudao.module.erp.controller.admin.product.vo.fault;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 产品分类故障分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpProductCategoryFaultPageReqVO extends PageParam {

    @Schema(description = "类别id", example = "3137")
    private Long productCategoryId;

    @Schema(description = "故障部位")
    private String productFaultPart;

    @Schema(description = "具体故障")
    private String productFault;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "影响销售")
    private Boolean ifAffectSale;

    @Schema(description = "影响销售%")
    private String affectSalePercentage;

    @Schema(description = "影响销售金额")
    private BigDecimal affectSaleMoney;

    @Schema(description = "影响回收")
    private Boolean ifAffectRecycle;

    @Schema(description = "影响回收%")
    private String affectRecyclePercentage;

    @Schema(description = "影响回收金额")
    private BigDecimal affectRecycleMoney;

}