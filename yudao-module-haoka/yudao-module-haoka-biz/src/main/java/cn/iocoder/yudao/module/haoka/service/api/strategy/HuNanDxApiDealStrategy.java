package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiGuangZhouDXService;
import cn.iocoder.yudao.module.haoka.api.ApiHuNanDXService;
import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
import cn.iocoder.yudao.module.haoka.api.hunandianxin.HaiNanDxInfo;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongArea;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaUtils;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingOrderSyncResponse;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.service.api.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import com.mashape.unirest.http.exceptions.UnirestException;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component(ApiFrom.HuNanDXApiDealStrategy)
public class HuNanDxApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiHuNanDXService apiHuNanDXService;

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

        HaiNanDxInfo.SyncOrderParam orderParam = new HaiNanDxInfo.SyncOrderParam();

        HaiNanDianXinApi.SynOrderInfoRequest createParam = new HaiNanDianXinApi.SynOrderInfoRequest();
        try {

            HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SyncOrderResp> responseInfo = apiHuNanDXService.syncOrder(orderParam);

            if (responseInfo.getData() == null) {
                result.setSuccess(false);
                result.setMsg(responseInfo.getRes_message());
                return result;
            }

            OrderApiCreateResp orderApiCreateResp = new OrderApiCreateResp();
            orderApiCreateResp.setData(responseInfo);

            result.setData(orderApiCreateResp);
            result.setSuccess(true);
            result.setMsg(responseInfo.getRes_message());
            return result;

        } catch (Exception e) {
            result.setSuccess(false);
            result.setMsg(e.getMessage());
            return result;
        }
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(OrderApiCreateParam param) {


        ApiDealResp<OrderApiQueryResp> result = new ApiDealResp<>();
        try {

            HaiNanDxInfo.QueryOrderParam queryParam = new HaiNanDxInfo.QueryOrderParam();
            queryParam.setOutId(param.getOuterOrderId());
            HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryOrderResp> responseInfo = apiHuNanDXService.queryOrder(queryParam);

            if (responseInfo.getData() == null) {
                result.setSuccess(false);
                result.setMsg(responseInfo.getRes_message());
                return result;
            }

            OrderApiQueryResp orderApiQueryResp = new OrderApiQueryResp();
            orderApiQueryResp.setData(responseInfo);

            result.setData(orderApiQueryResp);
            result.setSuccess(true);
            result.setMsg(responseInfo.getRes_message());
            return result;

        } catch (Exception e) {
            result.setSuccess(false);
            result.setMsg(e.getMessage());
            return result;
        }
    }
}
