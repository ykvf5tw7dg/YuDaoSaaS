package cn.iocoder.yudao.module.system.util.webhook.fs;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.module.system.util.webhook.builder.BaseMessageBuilder;
import com.alibaba.fastjson.JSON;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * https://open.feishu.cn/document/client-docs/bot-v3/add-custom-bot?lang=zh-CN#f62e72d5
 * @author binny1024
 * {@code @datetime} 2025/6/30 12:56
 * {
 *     "msg_type": "post",
 *     "content": {
 *         "post": {
 *             "zh_cn": {
 *                 "title": "项目更新通知",
 *                 "content": [
 *                     [{
 *                         "tag": "text",
 *                         "text": "项目有更新: "
 *                     }, {
 *                         "tag": "a",
 *                         "text": "请查看",
 *                         "href": "http://www.example.com/"
 *                     }, {
 *                         "tag": "at",
 *                         "user_id": "ou_18eac8********17ad4f02e8bbbb"
 *                     }]
 *                 ]
 *             }
 *         }
 *     }
 * }
 */
@Slf4j
@Data
public class FSRichTextBuilder extends BaseMessageBuilder<FSRichTextBuilder> {
    private int timestamp;
    private String sign;
    private final List<Object> richContentList = new ArrayList<>();
    @Override
    public String getMessageTypeKey() {
        return "msg_type";
    }

    @Override
    public String getMessageTypeValue() {
        return "post";
    }

    /**
     * @return 消息的标志字段
     */
    @Override
    public String getMessageContentKey() {
        return "content";
    }

    @Override
    public Map<String, Object> build() {
        message = new HashMap<>();
        message.put(getMessageTypeKey(), getMessageTypeValue());
        msgData = new HashMap<>();
        initContentMsgData(msgData);
        if (CollectionUtil.isEmpty(msgData)){
            throw new RuntimeException("请设置内容");
        }
        message.put(getMessageContentKey(), msgData);
        if (!at.isEmpty()) {
            message.put("at", at);
        }
        message.put("timestamp", timestamp);
        message.put("sign", sign);
        return message;
    }

    /**
     * markdown格式的消息。
     * @param markdownContent
     */
    @Override
    protected void initContentMsgData(Map<String, Object> markdownContent) {
        List<Object> richContent = new ArrayList<>();
        richContent.add(richContentList);
        Map<String, Object> titleContent = new HashMap<>();
        titleContent.put("title", title);
        titleContent.put("content", richContent);
        Map<String, Object> zhCN = new HashMap<>();
        zhCN.put("zh_cn", titleContent);
        markdownContent.put("post", zhCN);
    }

    public FSRichTextBuilder addSignData(String  sign){
        this.sign = sign;
        return self();
    }


    public FSRichTextBuilder addText(String txt){
        Text text = new Text();
        text.text = txt;
        richContentList.add(text);
        return this;
    }
    public FSRichTextBuilder addA(String txt, String  href){
        A a = new A();
        a.text = txt;
        a.href = href;
        richContentList.add(a);
        return this;
    }
    public FSRichTextBuilder addAt(String user_id ){
        At at = new At();
        at.user_id = user_id;
        richContentList.add(at);
        return this;
    }

    public FSRichTextBuilder addImg(String imageKey ){
        Img img = new Img();
        img.image_key = imageKey;
        richContentList.add(img);
        return this;
    }

    @Override
    protected FSRichTextBuilder self() {
        return this;
    }

    @Data
    static class Text{
        private final String tag = "text";
        private String text ;
//        private boolean un_escape;
    }
    @Data
    static class A {
        private final String tag = "a";
        private String text;
        private String href;
    }

    @Data
    static class At {
        private final String tag = "at";
        private String user_id;
    }
    @Data
    static class Img {
        private final String tag = "img";
        private String image_key;
    }

}
