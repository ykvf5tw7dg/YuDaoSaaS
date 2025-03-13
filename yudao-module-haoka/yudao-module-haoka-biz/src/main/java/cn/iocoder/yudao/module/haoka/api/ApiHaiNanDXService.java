package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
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
    public static final String Key_xAppId = "xAppId";
    public static final String Key_xAppKey = "xAppKey";
    public static final String Key_devMobile = "devMobile";
    public static final String Key_devStaffCode = "devStaffCode";

    private HaiNanDianXinApi.HaiNanDianXinApiConfig getConfig(Long haokaSuperiorApiId) {
        Map<String, String> devConfig = this.getDevConfig(haokaSuperiorApiId);

        String url = devConfig.get(Key_url);
        String appCode = devConfig.get(Key_appCode);
        String abilityCode = devConfig.get(Key_abilityCod);
        String md5Key = devConfig.get(Key_md5Key);
        String publicKey = devConfig.get(Key_publicKey);
        String privateKey = devConfig.get(Key_privateKey);
        String xAppId = devConfig.get(Key_xAppId);
        String xAppKey = devConfig.get(Key_xAppKey);
        String devMobile = devConfig.get(Key_devMobile);
        String devStaffCode = devConfig.get(Key_devStaffCode);
        HaiNanDianXinApi.HaiNanDianXinApiConfig config = new HaiNanDianXinApi.HaiNanDianXinApiConfig();
        config.setXAppId(xAppId);
        config.setXAppKey(xAppKey);
        config.setUrl(url);
        config.setAppCode(appCode);
        config.setAbilityCode(abilityCode);
        config.setMd5Key(md5Key);
        config.setPublicKey(publicKey);
        config.setPrivateKey(privateKey);
        config.setDevMobile(devMobile);
        config.setDevStaffCode(devStaffCode);
        return config;
    }

    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.QryNbrListResponse>
    qryNbrList(final SuperiorApiLogSaveReqVO logVO, Long haokaSuperiorApiId, HaiNanDianXinApi.QryNbrListRequest param) throws UnirestException {
        return HaiNanDianXinApi.qryNbrList(logVO, this.getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 收货地址查询
     *
     * @param logVO 日志记录对象
     * @param param 收货地址查询请求参数
     * @return 收货地址查询返回结果
     * @throws UnirestException 请求异常
     */
    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.QryReceiveAddrResponse>
    qryReceiveAddr(final SuperiorApiLogSaveReqVO logVO, Long haokaSuperiorApiId, HaiNanDianXinApi.QryReceiveAddrRequest param) throws UnirestException {
        return HaiNanDianXinApi.qryReceiveAddr(logVO, this.getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 防诈校验接口查询
     */
    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.FraudCheckResponse>
    fraudCheck(final SuperiorApiLogSaveReqVO logVO, Long haokaSuperiorApiId, HaiNanDianXinApi.FraudCheckRequest param) throws UnirestException {
        return HaiNanDianXinApi.fraudCheck(logVO, this.getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 订单信息查询
     */
    public HaiNanDianXinApi.HaiNanResponseInfo<String>
    queryOrderInfo(final SuperiorApiLogSaveReqVO logVO, Long haokaSuperiorApiId, HaiNanDianXinApi.QueryOrderInfoRequest param) throws UnirestException {
        return HaiNanDianXinApi.queryOrderInfo(logVO, this.getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 物流轨迹查询
     *
     * @return 物流轨迹查询返回结果
     * @throws UnirestException 请求异常
     */
    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.GetLogisticsTrajectoryResponse>
    getLogisticsTrajectory(final SuperiorApiLogSaveReqVO logVO, Long haokaSuperiorApiId, HaiNanDianXinApi.GetLogisticsTrajectoryRequest param) throws UnirestException {
        return HaiNanDianXinApi.getLogisticsTrajectory(logVO, this.getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 号卡订单收敛
     *
     * @return 号卡订单收敛返回结果
     * @throws UnirestException 请求异常
     */
    public HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.SynOrderInfoResponse>
    synOrderInfo(final SuperiorApiLogSaveReqVO logVO, Long haokaSuperiorApiId, HaiNanDianXinApi.SynOrderInfoRequest param) throws UnirestException {
        HaiNanDianXinApi.HaiNanDianXinApiConfig config = this.getConfig(haokaSuperiorApiId);
        param.setDevStaffCode(config.getDevStaffCode());
        param.setDevMobile(config.getDevMobile());
        return HaiNanDianXinApi.synOrderInfo(logVO, config, param);
    }
}
