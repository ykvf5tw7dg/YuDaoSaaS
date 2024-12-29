package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdDxApi;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdOrderQueryRequestParam;
import com.mashape.unirest.http.HttpResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ApiGuangZhouDXService extends ApiConfigService {

    public static final String Key_urlPrefix = "urlPrefix";
    public static final String Key_publicKey = "publicKey";

    public static final String Path_createOrder = "";


    public String createOrder(GdOrderCreateRequestParam param) {
        Map<String, String> devConfig = getDevConfig();
        String urlPrefix = devConfig.get(Key_urlPrefix);
        String publicKey = devConfig.get(Key_publicKey);
        try {
            HttpResponse<String> order = GdDxApi.createOrder(urlPrefix + Path_createOrder, publicKey, param);
            return order.getBody();
        } catch (Exception ignored) {

        }
        return "";
    }


    public String queryOrder(GdOrderQueryRequestParam param) {
        Map<String, String> devConfig = getDevConfig();
        String urlPrefix = devConfig.get(Key_urlPrefix);
        String publicKey = devConfig.get(Key_publicKey);
        try {
            HttpResponse<String> order = GdDxApi.queryOrder(urlPrefix + Path_createOrder, publicKey, param);
            return order.getBody();
        } catch (Exception ignored) {

        }
        return "";
    }

    @Override
    public ApiFrom getApiFrom() {
        return ApiFrom.GuangZhouDX;
    }
}
