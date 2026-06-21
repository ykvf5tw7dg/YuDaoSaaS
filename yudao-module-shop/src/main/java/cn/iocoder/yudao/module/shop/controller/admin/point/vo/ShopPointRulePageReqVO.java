package cn.iocoder.yudao.module.shop.controller.admin.point.vo;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 积分规则分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopPointRulePageReqVO extends PageParam {

    @Schema(description = "规则名称，模糊匹配", example = "默认")
    private String name;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", example = "0")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

}
