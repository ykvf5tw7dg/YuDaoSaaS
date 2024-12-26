package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * 消息删除接口响应类
 *
 * @author yandq
 * @since 2022-04-07
 */
public class KingMessageDelResponse extends ZopResponse {

    private KingMessageDelBody body;

    public static class KingMessageDelBody {
        /**
         * 成功删除消息数量
         */
        private String delSuccessNum;

        public String getDelSuccessNum() {
            return delSuccessNum;
        }

        public void setDelSuccessNum(String delSuccessNum) {
            this.delSuccessNum = delSuccessNum;
        }
    }

    public KingMessageDelBody getBody() {
        return body;
    }

    public void setBody(KingMessageDelBody body) {
        this.body = body;
    }
}
