package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.api.liantong.LianTongApiUtil;
import cn.iocoder.yudao.module.haoka.api.liantong.client.ZopClient;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.*;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDevConfigDO;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiDevConfigService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HaokaAllSuperiorApiService {
    @Resource
    private SuperiorApiService superiorApiService;

    @Resource
    private SuperiorApiDevConfigService superiorApiDevConfigService;

    private Map<String, String> getDevConfig(ApiFrom apiFrom) {
        List<SuperiorApiDevConfigDO> list = superiorApiDevConfigService.list(
                new LambdaQueryWrapperX<SuperiorApiDevConfigDO>()
                        .eqIfPresent(SuperiorApiDevConfigDO::getHaokaSuperiorApiId, apiFrom.getId())

        );
        return list.stream().collect(Collectors.toMap(SuperiorApiDevConfigDO::getCode, SuperiorApiDevConfigDO::getValue));
    }

    private ZopClient lianTongZopClient(ApiFrom apiFrom) {
        Map<String, String> devConfig = this.getDevConfig(apiFrom);
        return this.lianTongZopClient(devConfig);
    }

    private ZopClient lianTongZopClient(Map<String, String> devConfig) {
        String reqUrl = devConfig.get(LianTongApiUtil.KEY_reqUrl);
        String appCode = devConfig.get(LianTongApiUtil.KEY_appCode);
        String hmac = devConfig.get(LianTongApiUtil.KEY_hmac);
        String aes = devConfig.get(LianTongApiUtil.KEY_aes);
        return LianTongApiUtil.getClient(reqUrl, appCode, hmac, aes);
    }

    public KingNumSelectResponse lianTongSelectNumber(KingNumSelectRequest kingNumSelectRequest) {
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        return zopClient.execute(kingNumSelectRequest);
    }

    /**
     * 联通：占号接口，占号期间类需要把订单同步给联通：调用完成同步订单接口，
     *
     * @param request request
     * @return KingNumStateChangeResponse
     */
    public KingNumStateChangeResponse lianTongZhanHao(KingNumStateChangeRequest request) {
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        return zopClient.execute(request);
    }

    /**
     * 联通---收货地址省市区和号码省市信息查询接口
     * <p>
     * 用于查询收货地址的省市区信息和号码归属省市信息。
     *
     * @param request 请求参数
     * @return KingPostInfoResponse
     */
    public KingPostInfoResponse lianTongPostInfoQuery(KingPostInfoRequest request) {
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        return zopClient.execute(request);
    }

    /**
     * 资料提交
     *
     * @param request request
     * @return KingIdentityCustV2Response
     */
    public KingIdentityCustV2Response lianTongSubmitUserInfo(KingIdentityCustV2Request request) {
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        return zopClient.execute(request);
    }


    /**
     * 联通---意向单同步接口
     * <p>
     * 用于用户填写完身份证信息、联系电话、收货地址信息后，将意向单数据（未选号）同步给联通商城。
     *
     * @param request 请求参数
     * @return KingPreOrderSyncResponse
     */
    public KingPreOrderSyncResponse lianTongPreOrderSync(KingPreOrderSyncRequest request) {
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        return zopClient.execute(request);
    }


    /**
     * 联通---同步订单
     * <p>
     * goodsId	Y	String	V12	商品编码：咨询联通商城管理员；此处商品ID以省份编码开头，意为商城省份商品ID，比如北京的商品ID为11XXXXXXXXXX
     * provinceCode	Y	String	F2	号码省份
     * cityCode	Y	String	F3	号码地市
     * phoneNum	Y	String	V20	号码
     * token	Y	String	V500	预约单同步服务返回参数
     * createTime	Y	String	V30	订单创建时间，格式：yyyy-mm-dd hh24miss
     * isOpenCF	Y	String	V1	是否开通呼叫转移服务: 0不开通 1开通（2C业务必传）
     * actId	N	String	V8	合约id—如果是金融分期必选
     * totalPrice	N	String	V15	总价 = 商品价格+号码预存款的价格 (单位 : 厘)
     * captchaId	N	String	V 19	短信验证码校验流水（短信验证码校验接口返回值 )
     *
     * @param request request
     * @return KingOrderSyncResponse
     * rspCode	Y	String	F4	0000-操作成功;0002-当前客户正在下单（仅在并发请求情况下出现，不是业务逻辑异常）;P002-号码查询服务失败;9999-其他错误;8888-订单已存在注：针对9999报错，建议第三方增加订单同步重试机制，设置重试次数上限，如5。如都返回失败联系商城管理员走运维处理
     * rspDesc	N	String	V256	如果同步失败，此处说明原因
     * uuid	Y	String	V256	流水号
     * body	N	JSONString	V500	{\"mallOrderId\":\"369705189376\",\"orderNo\":\"7019042323299970\",\"preNumber\":\"17600271211\",\"shortUrl\":\"https://url.cn/5t6aZM\"}（shortUrl：非必返回参数，证件信息大于十六岁会返回该参数。）
     */
    public KingOrderSyncResponse lianTongOrderSyncV2(KingOrderSyncV2Request request) {
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        // request.setGoodsId(GOODS_ID);
        // request.setProvinceCode(PROVINCE_CODE);
        // request.setCityCode(CITY_CODE);
        // request.setPhoneNum(number);
        // request.setToken(token);
        // request.setCreateTime(CREATE_TIME);
        return zopClient.execute(request);
    }


    /**
     * @param type 消息类型：3-下单消息；4-订单状态变更消息
     */
    public KingMessageGetResponse lianTongMessageGet(String type) {
        Map<String, String> devConfig = this.getDevConfig(ApiFrom.LianTong);
        String msgChannel = devConfig.get(LianTongApiUtil.KEY_msgChannel);

        KingMessageGetRequest request = new KingMessageGetRequest();
        request.setType(type);
        request.setMsgChannel(msgChannel);

        ZopClient zopClient = this.lianTongZopClient(devConfig);
        return zopClient.execute(request);
    }

    /**
     * @param megIds 消息id,支持传多个，逗号分隔，如：5418052422792399,3018052422792357,1518061322813443
     * @param type   消息类型：3-下单消息；4-订单状态变更消息
     */
    public KingMessageDelResponse lianTongMessageDel(String type, String megIds) {
        KingMessageDelRequest request = new KingMessageDelRequest();
        request.setType(type);
        request.setMsgId(megIds);
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        return zopClient.execute(request);
    }

    /**
     * 联通---token选号接口
     * <p>
     * 用于通过 token 进行选号操作。
     *
     * @param request 请求参数
     * @return KingNumSelectResponse
     */
    public KingNumSelectResponse lianTongTokenSelectNumber(KingNumTokenSelectRequest request) {
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        return zopClient.execute(request);
    }
}
