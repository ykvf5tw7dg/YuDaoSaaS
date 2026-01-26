package cn.iocoder.yudao.module.system.mq.producer.wxa;

import cn.binarywang.wx.miniapp.bean.shop.request.shipping.WxMaOrderShippingInfoUploadRequest;
import cn.iocoder.yudao.framework.common.core.KeyValue;
import cn.iocoder.yudao.module.system.mq.message.sms.SmsSendMessage;
import cn.iocoder.yudao.module.system.mq.message.wxa.WxMaOrderShippingInfoUploadMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 微信小程序 Producer
 *
 * @author wuKong
 */
@Slf4j
@Component
public class WxaProducer {

    @Resource
    private ApplicationContext applicationContext;

    /**
     * 发送微信小程序订单发货消息
     * @param userType 用户类型
     * @param wxMaOrderShippingInfoUploadRequest 订单信息
     */
    public void retryUploadWxaOrderShippingInfo(Integer userType,
        WxMaOrderShippingInfoUploadRequest wxMaOrderShippingInfoUploadRequest) {
        WxMaOrderShippingInfoUploadMessage message = new WxMaOrderShippingInfoUploadMessage();
        message.setUserType(userType);
        message.setWxMaOrderShippingInfoUploadRequest(wxMaOrderShippingInfoUploadRequest);
        applicationContext.publishEvent(message);
    }

}
