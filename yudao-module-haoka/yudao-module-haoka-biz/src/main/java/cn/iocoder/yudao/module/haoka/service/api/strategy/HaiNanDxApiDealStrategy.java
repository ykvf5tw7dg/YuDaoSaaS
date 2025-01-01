package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiGuangZhouDXService;
import cn.iocoder.yudao.module.haoka.api.ApiHaiNanDXService;
import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
import cn.iocoder.yudao.module.haoka.api.hunandianxin.HaiNanDxInfo;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongArea;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaUtils;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingOrderSyncResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig.vo.SuperiorProductConfigRespVO;
import cn.iocoder.yudao.module.haoka.service.api.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.mashape.unirest.http.exceptions.UnirestException;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component(ApiFrom.HaiNanDXApiDealStrategy)
public class HaiNanDxApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiHaiNanDXService apiHaiNanDXService;

    @Resource
    private OnSaleProductService onSaleProductService;

    private LianTongArea getAddress(String code) {
        return LianTongAreaUtils.getArea(code);
    }

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) {
        logVO.setHaokaSuperiorApiId(apiHaiNanDXService.getApiFrom().getId());
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        final SuperiorProductConfigRespVO skuConfigVO = preProduct.getSuperiorProductConfigRespVO();

        HaiNanDianXinApi.SynOrderInfoRequest createParam = new HaiNanDianXinApi.SynOrderInfoRequest();
        createParam.setOrderDate(format);
        createParam.setOrderArea("460");
        createParam.setOrderType("28");
        HaiNanDianXinApi.OrderBusiInfo orderBusiInfo = new HaiNanDianXinApi.OrderBusiInfo();
//        orderBusiInfo.setAccNbr()
//        createParam.setOrderBusiInfo(orderBusiInfo);
//        if (skuConfigVO != null && StringUtils.isNotEmpty(skuConfigVO.getConfig())) {
//            String config = skuConfigVO.getConfig();
//            JSONObject configs = JSON.parseObject(config);
//            createParam.set
//        }




        LianTongArea receiveAddress = getAddress(param.getAddressDistrict());

        LianTongArea numAddress = getAddress(preProduct.getParentProduct().getBelongAreaCode());


        // 0、占用号码 lianTongZhanHao
        // 1、提交资料 lianTongSubmitUserInfo
        // 2、提交预订单 得到token  lianTongPreOrderSync
        // 3、用 token提交正式订单  lianTongOrderSyncV2


        try {
            HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.SynOrderInfoResponse> responseInfo
                    = apiHaiNanDXService.synOrderInfo(logVO, createParam);
            HaiNanDianXinApi.SynOrderInfoResponse data = responseInfo.getData();
            if (data == null) {
                return ApiDealResp.failed(responseInfo.getErrMsg());
            }

            OrderApiCreateResp orderApiCreateResp = new OrderApiCreateResp();
            orderApiCreateResp.setData(responseInfo);
            return ApiDealResp.ok(orderApiCreateResp);
        } catch (UnirestException e) {
            return ApiDealResp.failed(e.getMessage());
        }

    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) {
        logVO.setHaokaSuperiorApiId(apiHaiNanDXService.getApiFrom().getId());
        try {

            HaiNanDianXinApi.QueryOrderInfoRequest queryParam = new HaiNanDianXinApi.QueryOrderInfoRequest();
            HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.QueryOrderInfoResponse> responseInfo = apiHaiNanDXService.queryOrderInfo(logVO, queryParam);

            if (responseInfo.getData() == null) {
                return ApiDealResp.failed(responseInfo.getErrMsg());
            }

            OrderApiQueryResp orderApiQueryResp = new OrderApiQueryResp();
            orderApiQueryResp.setData(responseInfo);

            return ApiDealResp.ok(orderApiQueryResp);

        } catch (UnirestException e) {
            return ApiDealResp.failed(e.getMessage());
        }
    }
}
