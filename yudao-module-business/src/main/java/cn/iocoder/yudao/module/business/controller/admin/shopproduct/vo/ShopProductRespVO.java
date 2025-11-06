package cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.VO;
import java.util.List;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import cn.iocoder.yudao.module.business.dal.dataobject.producttype.ProductTypeDO;
import cn.iocoder.yudao.module.business.dal.dataobject.shop.ShopDO;

@Schema(description = "管理后台 - 店铺商品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ShopProductRespVO implements VO{

    @Schema(description = "店铺产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24103")
    @ExcelProperty("店铺产品ID")
    private Long id;

    @Schema(description = "店铺ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5468")
    @ExcelProperty("店铺ID")
    @Trans(type = TransType.SIMPLE, target = ShopDO.class, fields = {"name"}, refs = {"shopName"}, sort = 2)
    private Long shopId;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("产品名称")
    private String name;

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    @Trans(type = TransType.SIMPLE, target = ProductDO.class, fields = {"name", "type", "noteImages", "createTime"}, refs = {"name", "typeId", "noteImages", "productCreateTime"})
    private Long productId;

    @Schema(description = "产品分类ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @Trans(type = TransType.SIMPLE, target = ProductTypeDO.class, fields = "name", ref = "productTypeName", sort = 1)
    private Long typeId;

    @Schema(description = "产品在线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    @ExcelProperty("产品在线ID")
    private String onlineProductId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    private LocalDateTime productCreateTime;

    @ExcelProperty("店铺名称")
    private String shopName;

    @ExcelProperty("产品分类名称")
    private String productTypeName;

    private List<String> noteImages;

}