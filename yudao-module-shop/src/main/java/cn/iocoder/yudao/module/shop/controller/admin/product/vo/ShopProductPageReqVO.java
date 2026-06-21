package cn.iocoder.yudao.module.shop.controller.admin.product.vo;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 商品信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopProductPageReqVO extends PageParam {

    @Schema(description = "商品名称，模糊匹配", example = "矿泉水")
    private String name;

    @Schema(description = "分类编号", example = "1")
    private Long categoryId;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", example = "0")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

}
