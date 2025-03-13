package cn.iocoder.yudao.module.haoka.api.liantong.model;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * ZOP请求类
 *
 * @author yandq
 * @since 2022-03-28
 */
public interface ZopRequest<T extends ZopResponse> {
    /**
     * 请求路径
     *
     * @return String
     */
    @JSONField(serialize = false)
    String getPath();

    /**
     * 请求路径说明
     *
     * @return String
     */
    @JSONField(serialize = false)
    String getPathName();

    /**
     * 响应类型
     *
     * @return Class
     */
    @JSONField(serialize = false)
    Class<T> getResponseClass();
}
