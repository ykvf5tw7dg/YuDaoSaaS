package cn.iocoder.yudao.module.shop.controller.admin.point.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 会员积分流水分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopMemberPointRecordPageReqVO extends PageParam {

    @Schema(description = "会员编号", example = "1")
    private Long memberId;

    @Schema(description = "业务类型：10 购买商品获得积分，20 取消订单退回积分，30 管理员手动增加积分，40 管理员手动减少积分")
    private Integer bizType;

    @Schema(description = "业务单号，模糊匹配", example = "XS20260608")
    private String bizNo;

}
