package cn.iocoder.yudao.module.haoka.service.api;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.superiorapilog.SuperiorApiLogService;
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
    @Resource
    protected SuperiorApiLogService superiorApiLogService;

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
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) {
        logVO.setApiType(1);
        try {
            ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(param.getProductId());
            if (apiDealStrategy == null) {
                String noneService = "NoneService";
                logVO.setSuccess(false);
                logVO.setErrorInfo(noneService);
                return ApiDealResp.failed(noneService);
            }
            return apiDealStrategy.createOrder(param);
        } catch (Exception e) {
            logVO.setSuccess(false);
            logVO.setErrorInfo(e.getMessage());
            return ApiDealResp.failed(e.getMessage());
        } finally {
            superiorApiLogService.createSuperiorApiLog(logVO);
        }
    }


    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) {
        logVO.setApiType(2);
        try {
            ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(param.getProductId());
            if (apiDealStrategy == null) {
                logVO.setSuccess(false);
                String noneService = "NoneService";
                logVO.setErrorInfo(noneService);
                return ApiDealResp.failed(noneService);
            }
            return apiDealStrategy.queryOrder(param);
        } catch (Exception e) {
            logVO.setSuccess(false);
            logVO.setErrorInfo(e.getMessage());
            return ApiDealResp.failed(e.getMessage());
        } finally {
            superiorApiLogService.createSuperiorApiLog(logVO);
        }
    }

    @Override
    public ApiDealStrategy getApiDealStrategy(ApiFrom apiFrom) {
        return strategyMap.get(apiFrom.getApiDealStrategy());
    }
}
