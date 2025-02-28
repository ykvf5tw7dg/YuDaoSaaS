package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.module.haoka.api.hunandianxin.HuNanDXApi;
import cn.iocoder.yudao.module.haoka.api.hunandianxin.HaiNanDxInfo;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 湖南电信API服务类，用于调用湖南电信的各个接口。
 */
@Service
public class ApiHuNanDXService extends ApiConfigService {

    public static final String Key_baseUrl = "baseUrl";
    public static final String Key_accessToken = "accessToken";
    public static final String Key_secret = "secret";
    public static final String Key_channel = "channel";

    /**
     * 获取湖南电信API的配置信息。
     *
     * @return 配置信息对象 {@link HaiNanDxInfo.ConfigInfo}
     */
    private HaiNanDxInfo.ConfigInfo getConfig(Long haokaSuperiorApiId) {
        Map<String, String> devConfig = getDevConfig(haokaSuperiorApiId);
        return new HaiNanDxInfo.ConfigInfo(
                devConfig.get(Key_accessToken),
                //devConfig.get(Key_secret),
                devConfig.get(Key_channel),
                devConfig.get(Key_baseUrl)
        );
    }

    /**
     * 校验互联网卡下单资格。
     *
     * @param param 校验参数 {@link HaiNanDxInfo.InternetCardQualificationParam}
     * @return 校验结果 {@link HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.InternetCardQualificationResp>}
     * @throws Exception 如果调用接口时发生异常
     */
    public HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.InternetCardQualificationResp>
    checkInternetCardQualification(final SuperiorApiLogSaveReqVO logVO,Long haokaSuperiorApiId, HaiNanDxInfo.InternetCardQualificationParam param) throws Exception {
        return HuNanDXApi.checkInternetCardQualification(logVO,getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 同步订单信息给BPS。
     *
     * @param param 同步订单参数 {@link HaiNanDxInfo.SyncOrderParam}
     * @return 同步结果 {@link HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SyncOrderResp>}
     * @throws Exception 如果调用接口时发生异常
     */
    public HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SyncOrderResp>
    syncOrder(final SuperiorApiLogSaveReqVO logVO,Long haokaSuperiorApiId,HaiNanDxInfo.SyncOrderParam param) throws Exception {
        return HuNanDXApi.syncOrder(  logVO,getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 查询BPS业务订单详情。
     *
     * @param param 查询订单参数 {@link HaiNanDxInfo.QueryOrderParam}
     * @return 订单详情 {@link HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryOrderResp>}
     * @throws Exception 如果调用接口时发生异常
     */
    public HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryOrderResp>
    queryOrder(final SuperiorApiLogSaveReqVO logVO,Long haokaSuperiorApiId,HaiNanDxInfo.QueryOrderParam param) throws Exception {
        return HuNanDXApi.queryOrder( logVO,getConfig(  haokaSuperiorApiId ), param);
    }

    /**
     * 发送短信验证码。
     *
     * @param param 发送短信验证码参数 {@link HaiNanDxInfo.SendSmsCodeParam}
     * @return 发送结果 {@link HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SendSmsCodeResp>}
     * @throws Exception 如果调用接口时发生异常
     */
    public HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SendSmsCodeResp>
    sendSmsCode(final SuperiorApiLogSaveReqVO logVO,Long haokaSuperiorApiId,HaiNanDxInfo.SendSmsCodeParam param) throws Exception {
        return HuNanDXApi.sendSmsCode(  logVO,getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 验证短信验证码。
     *
     * @param param 验证短信验证码参数 {@link HaiNanDxInfo.VerifySmsCodeParam}
     * @return 验证结果 {@link HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.VerifySmsCodeResp>}
     * @throws Exception 如果调用接口时发生异常
     */
    public HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.VerifySmsCodeResp>
    verifySmsCode(final SuperiorApiLogSaveReqVO logVO,Long haokaSuperiorApiId,HaiNanDxInfo.VerifySmsCodeParam param) throws Exception {
        return HuNanDXApi.verifySmsCode( logVO,getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 查询号码。
     *
     * @param param 查询号码参数 {@link HaiNanDxInfo.QueryPhoneNumberParam}
     * @return 查询结果 {@link HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryPhoneNumberResp>}
     * @throws Exception 如果调用接口时发生异常
     */
    public HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryPhoneNumberResp>
    queryPhoneNumber(final SuperiorApiLogSaveReqVO logVO,Long haokaSuperiorApiId, HaiNanDxInfo.NeedSignQueryParam<HaiNanDxInfo.QueryPhoneNumberParam> param) throws Exception {
        return HuNanDXApi.queryPhoneNumber( logVO, getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 占用号码。
     *
     * @param param 占用号码参数 {@link HaiNanDxInfo.PossessPhoneNumberParam}
     * @return 占用结果 {@link HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.PossessPhoneNumberResp>}
     * @throws Exception 如果调用接口时发生异常
     */
    public HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.PossessPhoneNumberResp>
    possessPhoneNumber(final SuperiorApiLogSaveReqVO logVO,Long haokaSuperiorApiId,HaiNanDxInfo.NeedSignQueryParam<HaiNanDxInfo.PossessPhoneNumberParam>  param) throws Exception {
        return HuNanDXApi.possessPhoneNumber(  logVO,getConfig(haokaSuperiorApiId), param);
    }

    /**
     * 检查黑名单。
     *
     * @param param 检查黑名单参数 {@link HaiNanDxInfo.BlackListCheckParam}
     * @return 检查结果 {@link HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.BlackListCheckResp>}
     * @throws Exception 如果调用接口时发生异常
     */
    public HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.BlackListCheckResp>
    checkBlackList(final SuperiorApiLogSaveReqVO logVO,Long haokaSuperiorApiId,HaiNanDxInfo.BlackListCheckParam param) throws Exception {
        return HuNanDXApi.checkBlackList( logVO, getConfig(haokaSuperiorApiId), param);
    }

}
