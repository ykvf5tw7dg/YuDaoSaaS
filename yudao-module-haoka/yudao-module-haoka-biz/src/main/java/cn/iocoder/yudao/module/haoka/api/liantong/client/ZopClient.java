package cn.iocoder.yudao.module.haoka.api.liantong.client;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

/**
 * ZopClient
 *
 * @author yandq
 * @since 2022-03-28
 */
public interface ZopClient {
    /**
     * 默认请求
     *
     * @param request 请求参数
     * @param <T>     返回对象
     * @return 返回参数
     */
    <T extends ZopResponse> T execute(ZopRequest<T> request);

    /**
     * 请求reqObj节点是否需要加密
     *
     * @param request   请求参数
     * @param reqSecTag 加密标：0：不加密 1：加密
     * @param <T>       返回对象
     * @return 返回参数
     */
    <T extends ZopResponse> T execute(ZopRequest<T> request, String reqSecTag);
}
