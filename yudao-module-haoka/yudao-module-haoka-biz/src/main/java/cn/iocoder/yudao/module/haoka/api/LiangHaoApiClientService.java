package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.module.haoka.api.lianghaoapi.LiangHaoApiClient;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class LiangHaoApiClientService extends ApiConfigService {

    // 原有联通方法保持不变...

    // ================== 靓号API集成 ==================

    /**
     * 获取靓号API客户端配置
     */
    private LiangHaoApiClient.Config getLiangHaoConfig(Long haokaSuperiorApiId) {
        Map<String, String> devConfig = this.getDevConfig(haokaSuperiorApiId);
        LiangHaoApiClient.Config config = new LiangHaoApiClient.Config();
        // 从devConfig中映射配置项，假设配置键与联通类似需要调整
        config.setSecretKey(devConfig.get("secretKey"));
        config.setSelectUrl(devConfig.get("selectUrl"));
        config.setSubmitUrl(devConfig.get("submitUrl"));
        config.setQueryUrl(devConfig.get("queryUrl"));
        config.setAgentMark(devConfig.get("agentMark"));
        return config;
    }

    /**
     * 靓号选号接口
     */
    public LiangHaoApiClient.SelectNumberResponse liangHaoSelectNumber(
            Long haokaSuperiorApiId,
            LiangHaoApiClient.SelectNumberRequest request) throws Exception {
        LiangHaoApiClient.Config config = getLiangHaoConfig(haokaSuperiorApiId);
        return LiangHaoApiClient.selectNumber(config, request);
    }

    /**
     * 靓号下单接口
     */
    public LiangHaoApiClient.SubmitOrderResponse liangHaoSubmitOrder(
            Long haokaSuperiorApiId,
            LiangHaoApiClient.SubmitOrderRequest request) throws Exception {
        LiangHaoApiClient.Config config = getLiangHaoConfig(haokaSuperiorApiId);
        return LiangHaoApiClient.submitOrder(config, request);
    }

    /**
     * 靓号订单查询接口
     */
    public LiangHaoApiClient.QueryOrderResponse liangHaoQueryOrder(
            Long haokaSuperiorApiId,
            LiangHaoApiClient.QueryOrderRequest request) throws Exception {
        LiangHaoApiClient.Config config = getLiangHaoConfig(haokaSuperiorApiId);
        return LiangHaoApiClient.queryOrder(config, request);
    }
}
