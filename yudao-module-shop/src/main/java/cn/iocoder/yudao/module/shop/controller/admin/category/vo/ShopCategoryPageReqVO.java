package cn.iocoder.yudao.module.shop.controller.admin.category.vo;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 商品分类分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopCategoryPageReqVO extends PageParam {

    @Schema(description = "分类名称，模糊匹配", example = "饮料")
    private String name;

    @Schema(description = "父分类编号", example = "0")
    private Long parentId;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", example = "0")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

}
