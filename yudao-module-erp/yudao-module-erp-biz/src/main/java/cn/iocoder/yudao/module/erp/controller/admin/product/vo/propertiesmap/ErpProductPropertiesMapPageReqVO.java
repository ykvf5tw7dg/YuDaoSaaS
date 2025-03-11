package cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 产品属性映射分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpProductPropertiesMapPageReqVO extends PageParam {

    @Schema(description = "产品id", example = "19354")
    private Long productId;

    @Schema(description = "产品分类属性id", example = "21064")
    private Long productCategoryPropertiesId;

    @Schema(description = "产品属性产品id", example = "24270")
    private Long productPropertiesProductId;

    @Schema(description = "产品分类属性值")
    private String productCategoryPropertiesValue;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}