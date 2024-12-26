package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import com.alibaba.fastjson.annotation.JSONField;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * TODO KingMessageCheckV2Response
 *
 * @author yandq
 * @since 2022-05−12
 */
public class KingMessageCheckV2Response extends ZopResponse {

    private KingMessageCheckBody body;

    public static class KingMessageCheckBody {
        /**
         * 验证码流水号
         */
        @JSONField(name = "ID")
        private String id;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }
    }

    public KingMessageCheckBody getBody() {
        return body;
    }

    public void setBody(KingMessageCheckBody body) {
        this.body = body;
    }
}
