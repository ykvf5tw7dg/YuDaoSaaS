package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import com.alibaba.fastjson.annotation.JSONField;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

import java.util.List;

/**
 * 协议信息查询接口响应类
 *
 * @author yandq
 * @since 2022-04-18
 */
public class KingProtocolQueryResponse extends ZopResponse {
    /**
     * 返回体，JSON字符串，包含字段
     */
    private List<KingProtocolQueryBody> body;

    public List<KingProtocolQueryBody> getBody() {
        return body;
    }

    public void setBody(List<KingProtocolQueryBody> body) {
        this.body = body;
    }

    public static class KingProtocolQueryBody {
        /**
         * 协议ID
         */
        private String id;
        /**
         * 协议名称
         */
        private String name;
        /**
         * 协议内容，HTML文本；该字段为协议接口核心字段，需要合作方展示到页面
         */
        private String content;
        /**
         * 协议版本号
         */
        private String version;
        /**
         * 协议类型：00-入网协议，01-合约协议，02-靓号协议，03-信用额度协议,04-法律告知书，06-用户隐私协议，07-儿童信息保护协议
         */
        private String type;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }
    }

}
