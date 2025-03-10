package cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 产品分类属性绑定分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpProductCategoryPropertiesCategoryMapPageReqVO extends PageParam {

    @Schema(description = "类别属性", example = "8374")
    private Long productCategoryPropertiesId;

    @Schema(description = "产品分类", example = "25229")
    private Long productCategoryId;

    @Schema(description = "类别属性值")
    private String productCategoryPropertiesValue;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}