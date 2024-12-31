package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiGuangZhouDXService;
import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdOrderQueryRequestParam;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongArea;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.service.api.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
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
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) throws Exception {
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getProductId());

        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());


        LianTongArea receiveAddress = getAddress(param.getAddressDistrict());

        LianTongArea numAddress = getAddress(preProduct.getParentProduct().getBelongAreaCode());




        GdOrderCreateRequestParam createParam = new GdOrderCreateRequestParam();


        logVO.setId(SnowflakeId.generate());
        logVO.setHaokaOrderId(param.getId());
        logVO.setHaokaProductId(preProduct.getId());

        String order = apiGuangZhouDXService.createOrder(logVO,  createParam);


        OrderApiCreateResp orderApiCreateResp = new OrderApiCreateResp();
        orderApiCreateResp.setData(order);


        return ApiDealResp.ok(orderApiCreateResp);
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) throws Exception {

        GdOrderQueryRequestParam queryParam = new GdOrderQueryRequestParam();
        String responseInfo = apiGuangZhouDXService.queryOrder(logVO,queryParam);

        if (responseInfo == null) {
            return ApiDealResp.failed("responseInfo is null");
        }

        OrderApiQueryResp orderApiQueryResp = new OrderApiQueryResp();
        orderApiQueryResp.setData(responseInfo);

        return ApiDealResp.ok(orderApiQueryResp);


    }
}
