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

    public static final String Key_publicKey = "publicKey";

    public static final String Key_createOrderUrl = "createOrderUrl";
    public static final String Key_queryOrderUrl = "queryOrderUrl";


    public String createOrder(final SuperiorApiLogSaveReqVO logVO, Long haokaSuperiorApiId, GdOrderCreateRequestParam param) throws Exception {
        logVO.setHaokaSuperiorApiId(haokaSuperiorApiId);
        Map<String, String> devConfig = getDevConfig(haokaSuperiorApiId);
        String publicKey = devConfig.get(Key_publicKey);
        String url = devConfig.get(Key_createOrderUrl);
        param.setUserIDNumber(devConfig.get("userIDNumber"));
        param.setUserName(devConfig.get("userName"));
        param.setAgentAccount(devConfig.get("agentAccount"));
        HttpResponse<String> order = GdDxApi.createOrder(logVO, url, publicKey, param);
        return order.getBody();
    }


    public String queryOrder(final SuperiorApiLogSaveReqVO logVO, Long haokaSuperiorApiId, GdOrderQueryRequestParam param) throws Exception {
        logVO.setHaokaSuperiorApiId(haokaSuperiorApiId);
        Map<String, String> devConfig = getDevConfig(haokaSuperiorApiId);
        String publicKey = devConfig.get(Key_publicKey);
        String url = devConfig.get(Key_queryOrderUrl);
        param.setUserIDNumber(devConfig.get("userIDNumber"));
        param.setUserName(devConfig.get("userName"));
        param.setAgentAccount(devConfig.get("agentAccount"));
        HttpResponse<String> order = GdDxApi.queryOrder(logVO, url, publicKey, param);
        return order.getBody();
    }
}
