package cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - Shop 仪表盘库存预警分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopDashboardWarningProductPageReqVO extends PageParam {

    @Schema(description = "商品名称，模糊匹配", example = "矿泉水")
    private String name;

}
