package cn.iocoder.yudao.module.business.controller.admin.product.vo;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "管理后台 - 产品图片扩展 Response VO")
public class ProductExpandRespVO {
    @Schema(description = "图片列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> images;
}
