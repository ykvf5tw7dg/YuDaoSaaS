package cn.iocoder.yudao.module.shop.controller.admin.supplier.vo;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 供应商分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopSupplierPageReqVO extends PageParam {

    @Schema(description = "关键字，按供应商名称或电话模糊匹配", example = "张三")
    private String keyword;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", example = "0")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

}
