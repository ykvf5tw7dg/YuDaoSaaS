package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
import com.mashape.unirest.http.exceptions.UnirestException;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ApiHaiNanDXService extends ApiConfigService {

    public static final String Key_url = "url";
    public static final String Key_appCode = "appCode";
    public static final String Key_abilityCod = "abilityCode";
    public static final String Key_md5Key = "md5Key";
    public static final String Key_publicKey = "publicKey";
    public static final String Key_privateKey = "privateKey";

    private HaiNanDianXinApi.HaiNanDianXinApiConfig getConfig() {
        Map<String, String> devConfig = this.getDevConfig();

        String url = devConfig.get(Key_url);
        String appCode = devConfig.get(Key_appCode);
        String abilityCode = devConfig.get(Key_abilityCod);
        String md5Key = devConfig.get(Key_md5Key);
        String publicKey = devConfig.get(Key_publicKey);
        String privateKey = devConfig.get(Key_privateKey);
        HaiNanDianXinApi.HaiNanDianXinApiConfig config = new HaiNanDianXinApi.HaiNanDianXinApiConfig();
        config.setUrl(url);
        config.setAppCode(appCode);
        config.setAbilityCode(abilityCode);
        config.setMd5Key(md5Key);
        config.setPublicKey(publicKey);
        config.setPrivateKey(privateKey);
        return config;
    }

    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.QryNbrListResponse>
    qryNbrList(HaiNanDianXinApi.QryNbrListRequest param) throws UnirestException {
        return HaiNanDianXinApi.qryNbrList(this.getConfig(), param);
    }

    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.FraudCheckResponse>
    fraudCheck(HaiNanDianXinApi.FraudCheckRequest param) throws UnirestException {
        return HaiNanDianXinApi.fraudCheck(this.getConfig(), param);
    }

    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.QueryOrderInfoResponse>
    queryOrderInfo(HaiNanDianXinApi.QueryOrderInfoRequest param) throws UnirestException {
        return HaiNanDianXinApi.queryOrderInfo(this.getConfig(), param);
    }

    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.GetLogisticsTrajectoryResponse>
    getLogisticsTrajectory(HaiNanDianXinApi.GetLogisticsTrajectoryRequest param) throws UnirestException {
        return HaiNanDianXinApi.getLogisticsTrajectory(this.getConfig(), param);
    }

    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.SynOrderInfoResponse>
    synOrderInfo(HaiNanDianXinApi.SynOrderInfoRequest param) throws UnirestException {
        return HaiNanDianXinApi.synOrderInfo(this.getConfig(), param);
    }

    @Override
    public ApiFrom getApiFrom() {
        return ApiFrom.HaiNanDX;
    }
}
