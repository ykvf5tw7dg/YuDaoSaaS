package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiLianTongService;
import cn.iocoder.yudao.module.haoka.api.liantong.LianTongApiUtil;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongArea;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaUtils;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingIdentityCustV2Request;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingNumStateChangeRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingOrderSyncV2Request;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingPreOrderSyncRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingIdentityCustV2Response;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingNumStateChangeResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingOrderSyncResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingPreOrderSyncResponse;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.service.api.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component(ApiFrom.LianTongApiDealStrategy)
public class LianTongApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiLianTongService apiLianTongService;

    @Resource
    private OnSaleProductService onSaleProductService;

    private LianTongArea getAddress(String code) {
        return LianTongAreaUtils.getArea(code);
    }

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(OrderApiCreateParam param) {
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getProductId());

        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());


        LianTongArea receiveAddress = getAddress(param.getAddressDistrict());

        LianTongArea numAddress = getAddress(preProduct.getParentProduct().getBelongAreaCode());


        ApiDealResp<OrderApiCreateResp> result = new ApiDealResp<>();
        // 0、占用号码 lianTongZhanHao
        // 1、提交资料 lianTongSubmitUserInfo
        // 2、提交预订单 得到token  lianTongPreOrderSync
        // 3、用 token提交正式订单  lianTongOrderSyncV2

        // 0、占用号码 lianTongZhanHao
        KingNumStateChangeRequest stateChangeRequest = new KingNumStateChangeRequest();
        stateChangeRequest.setCityCode(numAddress.getPhoneCityCode());
        stateChangeRequest.setProvinceCode(numAddress.getPhoneProvinceCode());
        stateChangeRequest.setSerialNumber(param.getPlanMobile());
        stateChangeRequest.setOccupiedFlag("S");
        stateChangeRequest.setCertCode(param.getIdCardNum());
        stateChangeRequest.setOccupiedTimeTag("S1");
        KingNumStateChangeResponse stateChangeResponse = apiLianTongService.lianTongZhanHao(stateChangeRequest);

        if (!"0".equals(stateChangeResponse.getRspCode())) {
            result.setSuccess(false);
            result.setMsg(stateChangeResponse.getRspDesc());
            return result;
        }

        // 1、提交资料 lianTongSubmitUserInfo
        KingIdentityCustV2Request ziLiao = new KingIdentityCustV2Request();
        ziLiao.setProvince(numAddress.getPhoneProvinceCode());
        ziLiao.setCity(numAddress.getPhoneCityCode());
        ziLiao.setCertName(param.getIdCardName());
        ziLiao.setCertNum(param.getIdCardNum());
        KingIdentityCustV2Response ziLiaoResponse
                = apiLianTongService.lianTongSubmitUserInfo(ziLiao);
        String rspCode = ziLiaoResponse.getaDesc();

        if (!"成功".equals(rspCode)) {
            result.setSuccess(false);
            result.setMsg(ziLiaoResponse.getaDesc());
            return result;
        }

        // 2、提交预订单 得到token  lianTongPreOrderSync
        KingPreOrderSyncRequest preOrder = new KingPreOrderSyncRequest();
        preOrder.setGoodsId(preProduct.getSuperiorProductConfigRespVO().getSuperiorCode());
        preOrder.setOrderId(param.getId().toString());
        preOrder.setCertName(param.getIdCardName());
        preOrder.setCertNo(param.getIdCardNum());
        preOrder.setPostProvinceCode(receiveAddress.getProvinceCode());
        preOrder.setPostCityCode(receiveAddress.getCityCode());
        preOrder.setPostDistrictCode(receiveAddress.getDistrictCode());
        preOrder.setPostAddr(param.getAddress());
        String channel = apiLianTongService.getConfigValue(LianTongApiUtil.KEY_channel);
        preOrder.setChannel(channel);
        preOrder.setCreateTime(format);
        preOrder.setUpdateTime(format);
        preOrder.setContactNum(param.getAddressMobile());
        KingPreOrderSyncResponse preOrderResponse = apiLianTongService.lianTongPreOrderSync(preOrder);
        if (!"0000".equals(preOrderResponse.getRspCode())) {
            result.setSuccess(false);
            result.setMsg(preOrderResponse.getRspDesc());
            return result;
        }
//        String preOrderResponseBody = preOrderResponse.getBody();
//        JSONObject preOrderJSONObject = JSON.parseObject(preOrderResponseBody);
//        String orderNo = preOrderJSONObject.getString("orderNo");
//        String token = preOrderJSONObject.getString("token");


        // 3、用 token提交正式订单  lianTongOrderSyncV2
        KingOrderSyncV2Request syncV2 = new KingOrderSyncV2Request();
        syncV2.setProvinceCode(numAddress.getPhoneProvinceCode());
        syncV2.setCityCode(numAddress.getPhoneCityCode());
        syncV2.setCreateTime(format);
        syncV2.setPhoneNum(param.getPlanMobile());
        syncV2.setGoodsId(preProduct.getSuperiorProductConfigRespVO().getSuperiorCode());
        syncV2.setToken("tokentokentokentoken");
        KingOrderSyncResponse syncV2Response = apiLianTongService.lianTongOrderSyncV2(syncV2);
        if (!"0000".equals(syncV2Response.getRspCode())) {
            result.setSuccess(false);
            result.setMsg(syncV2Response.getRspDesc());
            return result;
        }

        KingOrderSyncResponse response = apiLianTongService.lianTongOrderSyncV2(syncV2);
        OrderApiCreateResp orderApiCreateResp = new OrderApiCreateResp();
        orderApiCreateResp.setData(response);

        result.setData(orderApiCreateResp);
        result.setSuccess(true);
        result.setMsg(response.getRspDesc());
        return result;
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(OrderApiCreateParam param) {
        return null;
    }
}
