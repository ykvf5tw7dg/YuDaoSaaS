package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiGuangZhouDXService;
import cn.iocoder.yudao.module.haoka.api.ApiLianTongService;
import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdOrderQueryRequestParam;
import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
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
import com.mashape.unirest.http.exceptions.UnirestException;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component(ApiFrom.GuangZhouDXApiDealStrategy)
public class GuangZhouDxApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiGuangZhouDXService apiGuangZhouDXService;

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

        GdOrderCreateRequestParam createParam = new GdOrderCreateRequestParam();

        String order = apiGuangZhouDXService.createOrder(createParam);


        OrderApiCreateResp orderApiCreateResp = new OrderApiCreateResp();
        orderApiCreateResp.setData(order);

        result.setData(orderApiCreateResp);
        result.setSuccess(true);
        // result.setMsg(response.getRspDesc());
        return result;
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(OrderApiCreateParam param) {
        ApiDealResp<OrderApiQueryResp> result = new ApiDealResp<>();


        GdOrderQueryRequestParam queryParam = new GdOrderQueryRequestParam();
        String responseInfo = apiGuangZhouDXService.queryOrder(queryParam);

        if (responseInfo == null) {
            result.setSuccess(false);
//                result.setMsg(responseInfo.getErrMsg());
            return result;
        }

        OrderApiQueryResp orderApiQueryResp = new OrderApiQueryResp();
        orderApiQueryResp.setData(responseInfo);

        result.setData(orderApiQueryResp);
        result.setSuccess(true);
        // result.setMsg(responseInfo.g());
        return result;

    }
}
