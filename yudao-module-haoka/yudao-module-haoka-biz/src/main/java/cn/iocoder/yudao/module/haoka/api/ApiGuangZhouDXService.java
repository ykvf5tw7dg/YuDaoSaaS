package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdDxApi;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdOrderQueryRequestParam;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import com.mashape.unirest.http.HttpResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ApiGuangZhouDXService extends ApiConfigService {

    public static final String Key_urlPrefix = "urlPrefix";
    public static final String Key_publicKey = "publicKey";

    public static final String Path_createOrder = "";


    public String createOrder( final SuperiorApiLogSaveReqVO logVO , GdOrderCreateRequestParam param) throws Exception {
        logVO.setHaokaSuperiorApiId(getApiFrom().getId());

        Map<String, String> devConfig = getDevConfig();
        String urlPrefix = devConfig.get(Key_urlPrefix);
        String publicKey = devConfig.get(Key_publicKey);
        String url = urlPrefix + Path_createOrder;
        HttpResponse<String> order = GdDxApi.createOrder(logVO, url, publicKey, param);
        return order.getBody();
    }


    public String queryOrder(final SuperiorApiLogSaveReqVO logVO, GdOrderQueryRequestParam param) throws Exception {
        logVO.setHaokaSuperiorApiId(getApiFrom().getId());
        Map<String, String> devConfig = getDevConfig();
        String urlPrefix = devConfig.get(Key_urlPrefix);
        String publicKey = devConfig.get(Key_publicKey);

        HttpResponse<String> order = GdDxApi.queryOrder(logVO, urlPrefix + Path_createOrder, publicKey, param);
        return order.getBody();

    }

    @Override
    public ApiFrom getApiFrom() {
        return ApiFrom.GuangZhouDX;
    }
}
