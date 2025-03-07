package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiLianTongService;
import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
import cn.iocoder.yudao.module.haoka.api.liantong.LianTongApiUtil;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongArea;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaUtils;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingAutoNumSyncRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingIdentityCustV2Request;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingOrderSyncV2Request;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingPreOrderSyncRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingAutoNumSyncResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingIdentityCustV2Response;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingOrderSyncResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingPreOrderSyncResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.AddressVo;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig.vo.SuperiorProductConfigRespVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.addressmapper.AddressMapperDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorproductconfig.SuperiorProductConfigDO;
import cn.iocoder.yudao.module.haoka.service.address.HaoKaAddressService;
import cn.iocoder.yudao.module.haoka.service.addressmapper.AddressMapperService;
import cn.iocoder.yudao.module.haoka.service.api.*;
import cn.iocoder.yudao.module.haoka.service.api.models.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import cn.iocoder.yudao.module.haoka.service.superiorproductconfig.SuperiorProductConfigService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Slf4j
@Component(ApiFrom.LianTongApiDealStrategy)
public class LianTongApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiLianTongService apiLianTongService;

    @Resource
    private OnSaleProductService onSaleProductService;

    @Resource
    private SuperiorApiService superiorApiService;
    @Resource
    private SuperiorProductConfigService superiorProductConfigService;

    @Resource
    private HaoKaAddressService haoKaAddressService;

    @Resource
    private AddressMapperService addressMapperService;

    private LianTongArea getAddress( String code) {
        try {
            LianTongArea area = LianTongAreaUtils.getArea(code);

            if (area == null) {

                AddressMapperDO mapperDO = addressMapperService.getOne(new LambdaQueryWrapperX<AddressMapperDO>()
                        .eq(AddressMapperDO::getApiId, ApiFrom.LianTong.getId())
                        .eq(AddressMapperDO::getCommonAddressCode, code));

                if (mapperDO == null) {
                    return null;
                }
                if (StringUtils.isEmpty(mapperDO.getApiAddressCode())) {
                    return null;
                }
                return LianTongAreaUtils.getArea(mapperDO.getApiAddressCode());
            }

            return area;
        } catch (Exception e) {
            log.error("获取联通地址失败:{}--ErrL{}", code, e.getMessage());
        }
        return null;
    }

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) {
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(param.getSuperiorApiId());
        final SuperiorProductConfigDO skuConfigVO = superiorProductConfigService.getById(param.getSuperiorProductConfigId());
        if (skuConfigVO == null) {
            return ApiDealResp.failed("商品对接上游配置不存在");
        }

        Long haokaSuperiorApiId = superiorApi.getId();

        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());


        String addressDistrictCode = param.getAddressDistrictCode();
        LianTongArea receiveAddress = getAddress(addressDistrictCode);
        if (receiveAddress == null) {
            AddressVo address = haoKaAddressService.getAddress(addressDistrictCode);
            String substring = addressDistrictCode.substring(0, 4) + "00";
            receiveAddress = getAddress(substring);
            if (address != null) {
                receiveAddress = new LianTongArea();
                receiveAddress.setName(address.getName());
                receiveAddress.setProvinceCode(address.getProvinceCode() + "0000");
                receiveAddress.setCityCode(address.getCityCode() + "00");
                receiveAddress.setDistrictCode(address.getCode());
                receiveAddress.setDistrictName(address.getName());
            }
        }

        LianTongArea numAddress = getAddress(preProduct.getParentProduct().getBelongAreaCode());


//        // 0、占用号码 lianTongZhanHao
//        KingNumStateChangeRequest stateChangeRequest = new KingNumStateChangeRequest();
//        stateChangeRequest.setCityCode(numAddress.getPhoneCityCode());
//        stateChangeRequest.setProvinceCode(numAddress.getPhoneProvinceCode());
//        stateChangeRequest.setSerialNumber(param.getPlanMobile());
//        stateChangeRequest.setOccupiedFlag("S");
//        stateChangeRequest.setCertCode(param.getIdCardNum());
//        stateChangeRequest.setOccupiedTimeTag("S1");
//
//        logVO.setParam(JSON.toJSONString(stateChangeRequest));
//        KingNumStateChangeResponse stateChangeResponse = apiLianTongService.lianTongZhanHao(stateChangeRequest);
//        logVO.setResponse(JSON.toJSONString(stateChangeResponse));
//        if (!"0".equals(stateChangeResponse.getRspCode())) {
//            return ApiDealResp.failed(stateChangeResponse.getRspDesc());
//        }

        // 1、提交资料 lianTongSubmitUserInfo
        KingIdentityCustV2Request ziLiao = new KingIdentityCustV2Request();
        if (numAddress != null) {
            ziLiao.setProvince(numAddress.getPhoneProvinceCode());
            ziLiao.setCity(numAddress.getPhoneCityCode());
        }
        ziLiao.setCertName(param.getIdCardName());
        ziLiao.setCertNum(param.getIdCardNum());
        if (StringUtils.isNotEmpty(skuConfigVO.getConfig())) {
            String config = skuConfigVO.getConfig();
            JSONObject configs = JSON.parseObject(config);

            {
                String string = configs.getString("ApiPrefix_provinceCode");
                if (StringUtils.isNotEmpty(string)) {
                    ziLiao.setProvince(string);
                }
            }
            {
                String string = configs.getString("ApiPrefix_cityCode");
                if (StringUtils.isNotEmpty(string)) {
                    ziLiao.setCity(configs.getString("ApiPrefix_cityCode"));
                }
            }

        }

        logVO.setParam(JSON.toJSONString(ziLiao));
        KingIdentityCustV2Response ziLiaoResponse
                = apiLianTongService.lianTongSubmitUserInfo(haokaSuperiorApiId, ziLiao);
        logVO.setResponse(JSON.toJSONString(ziLiaoResponse));

        String rspCode = ziLiaoResponse.getaDesc();
        // 提交资料给上游
        OrderApiCreateResp superApiResponse = new OrderApiCreateResp();
        if (!"成功".equals(rspCode)) {
            superApiResponse.setOrderStatusCode("0");
            String rspDesc = ziLiaoResponse.getRspDesc();
            if (StringUtils.isEmpty(rspDesc)) {
                rspDesc = rspCode;
            }
            superApiResponse.setSupplierOrderStatusDesc(rspDesc);
            return ApiDealResp.ok(superApiResponse);
        }


        // 自动选号接口----开始
        if (StringUtils.isEmpty(param.getPlanMobile())) {
            KingAutoNumSyncRequest autoNumSyncRequest = new KingAutoNumSyncRequest();

            // 填充参数到 autoNumSyncRequest
            autoNumSyncRequest.setOrderId(param.getId().toString()); // 订单ID
            autoNumSyncRequest.setGoodsId(skuConfigVO.getSuperiorCode()); // 商品ID
            autoNumSyncRequest.setCertName(param.getIdCardName()); // 入网人姓名
            autoNumSyncRequest.setCertNo(param.getIdCardNum()); // 入网人身份证号码
            autoNumSyncRequest.setContactNum(param.getAddressMobile()); // 联系电话
            autoNumSyncRequest.setPostProvinceCode(receiveAddress.getProvinceCode()); // 收货省份
            autoNumSyncRequest.setPostCityCode(receiveAddress.getCityCode()); // 收货地市
            autoNumSyncRequest.setPostDistrictCode(receiveAddress.getDistrictCode()); // 收货区县
            autoNumSyncRequest.setPostAddr(param.getAddress()); // 详细地址
            autoNumSyncRequest.setChannel(apiLianTongService.getConfigValue(haokaSuperiorApiId, LianTongApiUtil.KEY_channel)); // 触点编码
            autoNumSyncRequest.setCreateTime(format); // 订单创建时间
            autoNumSyncRequest.setUpdateTime(format); // 订单更新时间

            // 如果有其他需要填充的字段，可以根据业务需求继续填充
            if (skuConfigVO != null && StringUtils.isNotEmpty(skuConfigVO.getConfig())) {
                String config = skuConfigVO.getConfig();
                JSONObject configs = JSON.parseObject(config);
                autoNumSyncRequest.setResourceId(configs.getString("ApiPrefix_resourceId")); // 资源ID
                autoNumSyncRequest.setPageUrl(configs.getString("ApiPrefix_pageUrl")); // 下单链接
                autoNumSyncRequest.setReferrerCode(configs.getString("ApiPrefix_referrerCode")); // 发展人编码
                autoNumSyncRequest.setIsOpenCF(configs.getString("ApiPrefix_isOpenCF")); // 开通呼转服务字段
                autoNumSyncRequest.setCustIp(configs.getString("ApiPrefix_custIp")); // 客户IP
                autoNumSyncRequest.setLaunchPlatform(configs.getString("ApiPrefix_launchPlatform")); // 投放平台
            }

            logVO.setParam(JSON.toJSONString(autoNumSyncRequest));
            KingAutoNumSyncResponse kingAutoNumSyncResponse = apiLianTongService.lianTongOrderAutoNumSyn(haokaSuperiorApiId, autoNumSyncRequest);
            logVO.setResponse(JSON.toJSONString(kingAutoNumSyncResponse));

            // 解析 kingAutoNumSyncResponse
            if (!"0000".equals(kingAutoNumSyncResponse.getRspCode())) {
                superApiResponse.setOrderStatusCode("0");
                superApiResponse.setSupplierOrderStatusDesc(kingAutoNumSyncResponse.getRspDesc());
                return ApiDealResp.ok(superApiResponse);
            }

            // 处理返回结果
            String body = kingAutoNumSyncResponse.getBody();
            if (StringUtils.isNotEmpty(body)) {
                JSONObject jsonObject = JSON.parseObject(body);
                superApiResponse.setOrderCreateResponse(JSON.toJSONString(body));
                superApiResponse.setOrderStatusCode("500");
                superApiResponse.setSupplierOrderId(jsonObject.getString("orderNo"));
                superApiResponse.setPlanMobileProduced(jsonObject.getString("preNumber"));
            }

            return ApiDealResp.ok(superApiResponse);
        }
// 自动选号接口结束


        // 2、提交预订单 得到token  lianTongPreOrderSync
        KingPreOrderSyncRequest preOrder = new KingPreOrderSyncRequest();
        preOrder.setGoodsId(skuConfigVO.getSuperiorCode());
        preOrder.setOrderId(param.getId().toString());
        preOrder.setCertName(param.getIdCardName());
        preOrder.setCertNo(param.getIdCardNum());
        preOrder.setPostProvinceCode(receiveAddress.getProvinceCode());
        preOrder.setPostCityCode(receiveAddress.getCityCode());
        preOrder.setPostDistrictCode(receiveAddress.getDistrictCode());
        preOrder.setPostAddr(param.getAddress());

        String channel = apiLianTongService.getConfigValue(haokaSuperiorApiId, LianTongApiUtil.KEY_channel);
        preOrder.setChannel(channel);
        preOrder.setCreateTime(format);
        preOrder.setUpdateTime(format);
        preOrder.setContactNum(param.getAddressMobile());
        preOrder.setGoodsId(skuConfigVO.getSuperiorCode());

        if (skuConfigVO != null && StringUtils.isNotEmpty(skuConfigVO.getConfig())) {
            String config = skuConfigVO.getConfig();
            JSONObject configs = JSON.parseObject(config);
            preOrder.setResourceId(configs.getString("ApiPrefix_resourceId"));
            preOrder.setFirstMonthFee(configs.getString("ApiPrefix_firstMonthFee"));
            preOrder.setPageUrl(configs.getString("ApiPrefix_pageUrl"));
            preOrder.setReferrerCode(configs.getString("ApiPrefix_referrerCode"));
            preOrder.setChannel(configs.getString("ApiPrefix_channel"));

            // 填充 preOrder 的其他字段
            String orderTotalFee = configs.getString("ApiPrefix_orderTotalFee");
            preOrder.setOrderTotalFee(orderTotalFee);
            if (orderTotalFee == null) {
                preOrder.setOrderTotalFee("0");
            }
            preOrder.setIsOpenCF(configs.getString("ApiPrefix_isOpenCF"));
            preOrder.setFinanceFlag(configs.getString("ApiPrefix_financeFlag"));
            preOrder.setFinanceChannelCode(configs.getString("ApiPrefix_financeChannelCode"));
            preOrder.setContractId(configs.getString("ApiPrefix_contractId"));
            preOrder.setActId(configs.getString("ApiPrefix_actId"));
            preOrder.setUnicomMallUid(configs.getString("ApiPrefix_unicomMallUid"));
            preOrder.setCustIp(configs.getString("ApiPrefix_custIp"));
            preOrder.setBroadbandIntentionFlag(configs.getString("ApiPrefix_broadbandIntentionFlag"));
            preOrder.setLaunchPlatform(configs.getString("ApiPrefix_launchPlatform"));
        }


        logVO.setParam(JSON.toJSONString(preOrder));
        KingPreOrderSyncResponse preOrderResponse = apiLianTongService.lianTongPreOrderSync(haokaSuperiorApiId, preOrder);
        logVO.setResponse(JSON.toJSONString(preOrderResponse));

        if (!"0000".equals(preOrderResponse.getRspCode())) {

            superApiResponse.setOrderStatusCode("0");
            superApiResponse.setSupplierOrderStatusDesc(preOrderResponse.getRspDesc());
            return ApiDealResp.ok(superApiResponse);
            //  return ApiDealResp.failed(preOrderResponse.getRspDesc());
        }
//        String preOrderResponseBody = preOrderResponse.getBody();
//        JSONObject preOrderJSONObject = JSON.parseObject(preOrderResponseBody);
//        String orderNo = preOrderJSONObject.getString("orderNo");
//        String token = preOrderJSONObject.getString("token");


        // 3、用 token提交正式订单  lianTongOrderSyncV2
        KingOrderSyncV2Request syncV2 = new KingOrderSyncV2Request();

        if (numAddress != null) {
            syncV2.setProvinceCode(numAddress.getPhoneProvinceCode());
            syncV2.setCityCode(numAddress.getPhoneCityCode());
        }

        syncV2.setCreateTime(format);
        syncV2.setPhoneNum(param.getPlanMobile());
        syncV2.setGoodsId(skuConfigVO.getSuperiorCode());

        String body = preOrderResponse.getBody();
        if (StringUtils.isNotEmpty(body)) {
            JSONObject jsonObject = JSON.parseObject(body);
            syncV2.setToken(jsonObject.getString("token"));
        }

        if (StringUtils.isNotEmpty(skuConfigVO.getConfig())) {
            String config = skuConfigVO.getConfig();
            JSONObject configs = JSON.parseObject(config);
            {
                String string = configs.getString("ApiPrefix_provinceCode");
                if (StringUtils.isNotEmpty(string)) {
                    syncV2.setProvinceCode(string);

                }
            }
            {
                String string = configs.getString("ApiPrefix_cityCode");
                if (StringUtils.isNotEmpty(string)) {
                    syncV2.setCityCode(string);
                }
            }

            // 填充 syncV2 的其他字段
            syncV2.setIsOpenCF(configs.getString("ApiPrefix_isOpenCF"));
            syncV2.setActId(configs.getString("ApiPrefix_actId"));

        }


        logVO.setParam(JSON.toJSONString(syncV2));
        KingOrderSyncResponse response = apiLianTongService.lianTongOrderSyncV2(haokaSuperiorApiId, syncV2);
        logVO.setResponse(JSON.toJSONString(response));
        if (!"0000".equals(response.getRspCode())) {
            superApiResponse.setOrderStatusCode("0");
            superApiResponse.setSupplierOrderStatusDesc(response.getRspDesc());
            return ApiDealResp.ok(superApiResponse);
            // return ApiDealResp.failed(response.getRspDesc());
        }
        //     /**
        //     * 返回体，JSON字符串，包含字段
        //     * 订单号：orderNo
        //     * 上传三照短链：shortUrl
        //     * 商城订单编码：mallOrderId【部分流程返回】
        //     * 预占号码：preNumber
        //     * 例：{\"mallOrderId\":\"363067187203\",\"orderNo\":\"1962041937730469\",\"preNumber\":\"13104876751\",\"shortUrl\":\"https://uc.gtimg.cn/AjIxeJEl\"}
        //     */  {"body":"","rspCode":"E.num.99","rspDesc":"只允许上架、预配、选占号码做选占","uuid":"05e2a454-a896-4055-a94c-cbd2b6c8d98c"}
        //    private String body;


        String body1 = response.getBody();
        superApiResponse.setOrderCreateResponse(JSON.toJSONString(body1));
        JSONObject jsonObject = JSON.parseObject(body1);
        superApiResponse.setOrderStatusCode("470");
        superApiResponse.setSupplierOrderId(jsonObject.getString("orderNo"));

        return ApiDealResp.ok(superApiResponse);
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) {
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        Long haokaSuperiorApiId = param.getSuperiorApiId();
        logVO.setHaokaSuperiorApiId(haokaSuperiorApiId);
        return ApiDealResp.ontSupport("联通不支持查询订单接口，须参照回调接口");
    }
}
