package cn.iocoder.yudao.module.business.controller.admin.product.vo;
import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data   
public class ProductExpandReqVO {
    @Schema(description = "图片列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> images;
    @Schema(description = "提示词", requiredMode = Schema.RequiredMode.REQUIRED)
    private String prompt;
    @Schema(description = "尺寸", requiredMode = Schema.RequiredMode.REQUIRED)
    private String size;
}
