package cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 店铺商品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ShopProductRespVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24103")
    @ExcelProperty("产品ID")
    private Long id;

    @Schema(description = "店铺ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5468")
    @ExcelProperty("店铺ID")
    private Long shopId;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("产品名称")
    private String name;

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    private Long productId;

    @Schema(description = "产品在线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    @ExcelProperty("产品在线ID")
    private String onlineProductId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}