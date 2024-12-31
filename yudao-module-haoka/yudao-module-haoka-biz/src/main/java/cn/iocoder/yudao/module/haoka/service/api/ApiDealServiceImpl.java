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
        logVO.setHaokaOrderId(param.getId());
        logVO.setHaokaProductId(param.getProductId());
        try {
            ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(param.getProductId());
            if (apiDealStrategy == null) {
                String noneService = "NoneService";
                logVO.setSuccess(false);
                logVO.setErrorInfo(noneService);
                return ApiDealResp.failed(noneService);
            }
            ApiDealResp<OrderApiCreateResp> respApiDealResp = apiDealStrategy.createOrder(param);
            if (!respApiDealResp.getIsSupport()){
                logVO.setSuccess(false);
                logVO.setInnerNote(respApiDealResp.getMsg());
            }
            if (!respApiDealResp.getSuccess()){
                logVO.setSuccess(false);
                logVO.setInnerNote(respApiDealResp.getMsg());
            }
            return respApiDealResp;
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
        logVO.setHaokaOrderId(param.getId());
        logVO.setHaokaProductId(param.getProductId());
        try {
            ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(param.getProductId());
            if (apiDealStrategy == null) {
                logVO.setSuccess(false);
                String noneService = "NoneService";
                logVO.setErrorInfo(noneService);
                return ApiDealResp.failed(noneService);
            }
            ApiDealResp<OrderApiQueryResp> respApiDealResp = apiDealStrategy.queryOrder(param);
            if (!respApiDealResp.getIsSupport()){
                logVO.setSuccess(false);
                logVO.setInnerNote(respApiDealResp.getMsg());
            }
            if (!respApiDealResp.getSuccess()){
                logVO.setSuccess(false);
                logVO.setInnerNote(respApiDealResp.getMsg());
            }
            return respApiDealResp;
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
