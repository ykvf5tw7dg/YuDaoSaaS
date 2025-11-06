package cn.iocoder.yudao.module.business.controller.admin.shop.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 店铺信息新增/修改 Request VO")
@Data
public class ShopSaveReqVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25305")
    private Long id;

    @Schema(description = "店铺名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "店铺名称不能为空")
    private String name;

    @Schema(description = "店铺id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15847")
    @NotEmpty(message = "店铺id不能为空")
    private String shopId;

}