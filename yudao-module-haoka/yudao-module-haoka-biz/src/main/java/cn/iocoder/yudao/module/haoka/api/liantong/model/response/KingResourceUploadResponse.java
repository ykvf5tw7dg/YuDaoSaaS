package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * 资源上传接口响应类
 *
 * @author yandq
 * @since 2023-03−27
 */
public class KingResourceUploadResponse extends ZopResponse {

    private KingResourceUploadData body;

    public KingResourceUploadData getBody() {
        return body;
    }

    public void setBody(KingResourceUploadData body) {
        this.body = body;
    }

    public static class KingResourceUploadData {

        /**
         * 资源ID
         */
        private String resourceId;

        public String getResourceId() {
            return resourceId;
        }

        public void setResourceId(String resourceId) {
            this.resourceId = resourceId;
        }
    }
}
