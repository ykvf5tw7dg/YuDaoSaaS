package cn.iocoder.yudao;

import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.system.service.webhook.WebhookNoticeService;
import cn.iocoder.yudao.module.system.util.webhook.dd.DLinkMessageBuilder;
import cn.iocoder.yudao.module.system.util.webhook.dd.DMarkdownMessageBuilder;
import cn.iocoder.yudao.module.system.util.webhook.fs.FSRichTextBuilder;
import cn.iocoder.yudao.module.system.util.webhook.qw.QWMarkdownMessageBuilder;
import cn.iocoder.yudao.module.system.util.webhook.builder.*;
import cn.iocoder.yudao.server.YudaoServerApplication;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static cn.iocoder.yudao.module.system.enums.WebhookBizTypeConstants.BizName.ORDER_CREATED_DD;
import static cn.iocoder.yudao.module.system.enums.WebhookBizTypeConstants.BizName.ORDER_CREATED_QW;
import static cn.iocoder.yudao.module.system.enums.webhook.WebhookBizNameConstants.ORDER_CREATED_SF;


/**
 * @author binny1024
 * {@code @datetime} 2025/6/11 17:51
 */
@Slf4j
@SpringBootTest(classes = YudaoServerApplication.class)
public class TestDDNoticeMsg {

    @Resource
    private WebhookNoticeService webhookNoticeService;
    {
        TenantContextHolder.setTenantId(1L);
    }
    @Test
    public void test() {
        webhookNoticeService.sendMessage(ORDER_CREATED_DD, "钉钉一句话");
    }

    @Test
    public void test1() {
        webhookNoticeService.sendMessage(ORDER_CREATED_SF, "飞书一句话");
    }
    @Test
    public void test2() {
        webhookNoticeService.sendMessage(ORDER_CREATED_QW, "企微订单 #20250617 已创建");
    }

    @Test
    public void test3() {
        MarkdownMessageBuilder builder = new QWMarkdownMessageBuilder() ;
        builder.setTitle("企微 markdown").addContentRed("订单编号", String.valueOf(System.currentTimeMillis()))
                .addContentBlue("购买人", "孙悟空")
                .addContentBlue("商品", "收割机")
                .addContentGray("推荐人", "猪八戒")
                .addContentOrange("收货地址", "五指山")
                .addContent(MessageBuilder.colorTextGreen("描述"), "describer")
                .addImageWithAlt("订单编号", "https://img.alicdn.com/tfs/TB1NwmBEL9TBuNjy1zbXXXpepXa-2400-1218.png");
        webhookNoticeService.sendMessage(ORDER_CREATED_QW, builder);
    }
    @Test
    public void test4() {
        FSRichTextBuilder builder = new FSRichTextBuilder() ;
        builder.setTitle("飞书富文本")
                .addText("订单编号\n")
                .addA("订单编号", "https://img.alicdn.com/tfs/TB1NwmBEL9TBuNjy1zbXXXpepXa-2400-1218.png");
        webhookNoticeService.sendMessage(ORDER_CREATED_SF, builder);
    }
    @Test
    public void test5() {
        MarkdownMessageBuilder builder = new DMarkdownMessageBuilder() ;
        builder.setTitle("钉钉 markdown")
                .addContentRed("订单编号", String.valueOf(System.currentTimeMillis()))
                .addContentBlue("购买人", "孙悟空")
                .addContentBlue("商品", "收割机")
                .addContentGray("推荐人", "猪八戒")
                .addContentOrange("收货地址", "五指山")
                .addContent(MessageBuilder.colorTextGreen("描述"), "describer")
                .addImageWithAlt("订单编号", "https://img.alicdn.com/tfs/TB1NwmBEL9TBuNjy1zbXXXpepXa-2400-1218.png");
        webhookNoticeService.sendMessage(ORDER_CREATED_DD, builder);
    }
    @Test
    public void test6() {
        DLinkMessageBuilder builder = new DLinkMessageBuilder();
        builder.setTitle("钉钉 LinkMessage")
                .setText("区块链，创始人马玉洁称它为红树林。")
                .setMessageUrl("https://www.dingtalk.com/s?__biz=MzA4NjMwMTA2Ng==&mid=2650316842&idx=1&sn=60da3ea2b29f1dcc43a7c8e4a7c97a16&scene=2&srcid=09189AnRJEdIiWVaKltFzNTw&from=timeline&isappinstalled=0&key=&ascene=2&uin=&devicetype=android-23&version=26031933&nettype=WIFI")
                .setPicUrl("https://img.alicdn.com/tfs/TB1NwmBEL9TBuNjy1zbXXXpepXa-2400-1218.png");
        webhookNoticeService.sendMessage(ORDER_CREATED_DD, builder);
    }

}
