package cn.iocoder.yudao.module.system.mq.message.wxa;

import cn.binarywang.wx.miniapp.bean.shop.request.shipping.WxMaOrderShippingInfoUploadRequest;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 微信小程序上传订单消息
 *
 * @author wuKong
 */
@Data
public class WxMaOrderShippingInfoUploadMessage {
    /**
     * 用户类型
     */
    @NotNull(message = "用户类型不能为空")
    private Integer userType;
    /**
     * 订单信息
     */
    @NotNull(message = "订单信息不能为空")
    private WxMaOrderShippingInfoUploadRequest wxMaOrderShippingInfoUploadRequest;
}
