package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingResourceUploadResponse;

import java.util.List;

/**
 * 资源上传接口请求类
 *
 * @author yandq
 * @since 2023-03−27
 */
public class KingResourceUploadRequest implements ZopRequest<KingResourceUploadResponse> {

    @Override
    public String getPath() {
        return "/link/king/resource/upload/v1";
    }

    @Override
    public String getPathName() {
        return "资源上传接口";
    }

    @Override
    public Class<KingResourceUploadResponse> getResponseClass() {
        return KingResourceUploadResponse.class;
    }

    /**
     * 商城商品id（一般是98开头），商品id由联通需求人员配置联通商品，并提供给调用方
     */
    @FieldValidate(notNull = true, fixLen = 12, matches = "^\\d{12}$")
    private String goodsId;
    /**
     * 触点编码：联通业务需求方指定分配,17位固定格式，如 08-1234-av23-89o6
     */
    @FieldValidate(notNull = true, matches = "^\\d{2}-\\w{4}-\\w{4}-\\w{4}$")
    private String channel;
    /**
     * 资源内容
     */
    @FieldValidate(notNull = true)
    List<ResourceContent> resourceContents;

    public static class ResourceContent {
        /**
         * 排序序号，如：图片的顺序 1，2，3，4 用于展示
         */
        @FieldValidate(notNull = true)
        private Integer sort;
        /**
         * 图片base64后的字符串
         */
        @FieldValidate(notNull = true)
        private String content;

        public Integer getSort() {
            return sort;
        }

        public void setSort(Integer sort) {
            this.sort = sort;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public List<ResourceContent> getResourceContents() {
        return resourceContents;
    }

    public void setResourceContents(List<ResourceContent> resourceContents) {
        this.resourceContents = resourceContents;
    }
}
