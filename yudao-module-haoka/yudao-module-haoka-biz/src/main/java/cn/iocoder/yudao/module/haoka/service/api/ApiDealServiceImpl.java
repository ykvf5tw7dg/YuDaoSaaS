package cn.iocoder.yudao.module.haoka.service.api;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Map;

@Component(ApiFrom.ApiDealStrategyImpl)
public class ApiDealServiceImpl implements ApiDealStrategyService {

    @Resource
    private Map<String, ApiDealStrategy> strategyMap;

    @Resource
    private OnSaleProductService onSaleProductService;


    private ApiDealStrategy getApiDealStrategy(Long productId) {
        OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(productId);
        if (onSaleProductPreOrder == null) {
            return null;
        }
        ApiFrom apiFrom = onSaleProductPreOrder.getApiFrom();
        if (apiFrom == null) {
            return null;
        }
        return this.getApiDealStrategy(apiFrom);
    }

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(OrderApiCreateParam param) {
        ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(param.getProductId());
        if (apiDealStrategy == null) {
            return new ApiDealResp<>(false, "NoneService", null);
        }
        return apiDealStrategy.createOrder(param);
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(OrderApiQueryParam param) {
        ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(param.getProductId());
        if (apiDealStrategy == null) {
            return new ApiDealResp<>(false, "NoneService", null);
        }
        return apiDealStrategy.queryOrder(param);
    }

    @Override
    public ApiDealStrategy getApiDealStrategy(ApiFrom apiFrom) {
        return strategyMap.get(apiFrom.getApiDealStrategy());
    }
}
