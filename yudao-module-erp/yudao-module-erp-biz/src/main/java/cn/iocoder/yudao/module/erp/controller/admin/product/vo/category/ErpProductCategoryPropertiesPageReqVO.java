package cn.iocoder.yudao.module.erp.controller.admin.product.vo.category;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 产品分类属性分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpProductCategoryPropertiesPageReqVO extends PageParam {

    @Schema(description = "类别属性id", example = "5877")
    private Long productCategoryId;

    @Schema(description = "是否单数属性")
    private Boolean ifSingleProperty;

    @Schema(description = "设备属性英文")
    private String productPropertiesEn;

    @Schema(description = "设备属性中文")
    private String productPropertiesCn;

    @Schema(description = "是否必填")
    private Boolean ifRequired;

    @Schema(description = "产品属性分类")
    private Boolean productPropertiesCategory;

    @Schema(description = "是否允许记录sn")
    private Boolean ifSn;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}