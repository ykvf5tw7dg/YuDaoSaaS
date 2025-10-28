package cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 店铺商品分页 Request VO")
@Data
public class ShopProductPageReqVO extends PageParam {

    @Schema(description = "店铺ID", example = "5468")
    private Long shopId;

    @Schema(description = "产品名称", example = "李四")
    private String name;

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    private Long productId;

    @Schema(description = "产品分类ID", example = "2097")
    private Long productTypeId;

    @Schema(description = "产品在线ID", example = "2097")
    private String onlineProductId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}