package cn.iocoder.yudao;

import cn.iocoder.yudao.framework.common.util.notice.builder.BaseMessageBuilder;
import cn.iocoder.yudao.framework.common.util.notice.builder.DDLinkMessageBuilder;
import cn.iocoder.yudao.framework.common.util.notice.builder.DDMarkdownMessageBuilder;
import cn.iocoder.yudao.framework.common.util.notice.builder.DDTextMessageBuilder;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.system.dal.dataobject.webhook.WebhookDO;
import cn.iocoder.yudao.module.system.service.webhook.WebhookService;
import cn.iocoder.yudao.module.system.util.robotnotice.DDNoticeUtils;
import cn.iocoder.yudao.server.YudaoServerApplication;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static cn.iocoder.yudao.module.system.enums.webhook.WebhookBizNameConstants.ORDER_CREATED_DD;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/11 17:51
 */
@Slf4j
@SpringBootTest(classes = YudaoServerApplication.class)
public class TestDDNoticeMsg {

    @Resource
    private WebhookService webhookService;
    {
        TenantContextHolder.setTenantId(1L);
    }
    @Test
    public void testMarkdownMessage() {

        WebhookDO test001 = webhookService.getWebhookByBizName(ORDER_CREATED_DD);
        String accessToken = test001.getAccessToken();
        String secret = test001.getSecret();
        DDMarkdownMessageBuilder builder = new  DDMarkdownMessageBuilder() ;
        builder.setTitle("有新的待发货订单")
                .addContentRed("订单编号", String.valueOf(System.currentTimeMillis()))
                .addContentBlue("购买人", "孙悟空")
                .addContentBlue("商品", "收割机")
                .addContentGray("推荐人", "猪八戒")
                .addContentOrange("收货地址", "五指山")
                .addContent(BaseMessageBuilder.colorTextGreen("描述"), "describer")
                .addImageWithAlt("订单编号", "https://img.alicdn.com/tfs/TB1NwmBEL9TBuNjy1zbXXXpepXa-2400-1218.png");
        DDNoticeUtils.sendMarkdownMessage(accessToken,secret,builder);
    }
    @Test
    public void testTextMessage() {
        WebhookDO test001 = webhookService.getWebhookByBizName(ORDER_CREATED_DD);
        String accessToken = test001.getAccessToken();
        String secret = test001.getSecret();
        DDTextMessageBuilder builder = new DDTextMessageBuilder();
        builder.atMobiles(List.of("1815*****331")); //换成群成员的手机号,可艾特
        builder.setTitle("纯文本")
                .addContent("618 爆单")
                .addContent(String.valueOf(System.currentTimeMillis()));
        DDNoticeUtils.sendTextMessage(accessToken,secret,builder);
    }
    @Test
    public void testLinkMessage() {
        WebhookDO test001 = webhookService.getWebhookByBizName(ORDER_CREATED_DD);
        String accessToken = test001.getAccessToken();
        String secret = test001.getSecret();
        DDLinkMessageBuilder builder = new DDLinkMessageBuilder();
        builder.setTitle("爆单啦")
                .setText("这个即将发布的新版本，创始人马玉洁称它为红树林。")
                .setMessageUrl("https://www.dingtalk.com/s?__biz=MzA4NjMwMTA2Ng==&mid=2650316842&idx=1&sn=60da3ea2b29f1dcc43a7c8e4a7c97a16&scene=2&srcid=09189AnRJEdIiWVaKltFzNTw&from=timeline&isappinstalled=0&key=&ascene=2&uin=&devicetype=android-23&version=26031933&nettype=WIFI")
                .setPicUrl("https://img.alicdn.com/tfs/TB1NwmBEL9TBuNjy1zbXXXpepXa-2400-1218.png");
        DDNoticeUtils.sendLinkMessage(accessToken,secret,builder);
    }
}
