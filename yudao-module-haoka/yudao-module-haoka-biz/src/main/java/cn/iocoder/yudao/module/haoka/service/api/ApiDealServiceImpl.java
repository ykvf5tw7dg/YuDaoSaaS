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



    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) {
        logVO.setApiType(1);
        logVO.setHaokaOrderId(param.getId());
        logVO.setHaokaProductId(param.getProductId());
        try {
            OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(param.getProductId());
            if (onSaleProductPreOrder == null) {
                String msg = "关联上级产品不存在";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }
            logVO.setHaokaSuperiorApiId(onSaleProductPreOrder.getApiFrom().getId());
            ApiFrom apiFrom = onSaleProductPreOrder.getApiFrom();
            if (apiFrom == null) {
                String msg = "产品上游接口不存在";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }


            ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(apiFrom);
            if (apiDealStrategy == null) {
                String msg = "NoneService";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }
            ApiDealResp<OrderApiCreateResp> respApiDealResp = apiDealStrategy.createOrder(logVO,param);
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
            OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(param.getProductId());
            if (onSaleProductPreOrder == null) {
                String msg = "关联上级产品不存在";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }
            logVO.setHaokaSuperiorApiId(onSaleProductPreOrder.getApiFrom().getId());
            ApiFrom apiFrom = onSaleProductPreOrder.getApiFrom();
            if (apiFrom == null) {
                String msg = "产品上游接口不存在";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }
            ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(apiFrom);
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
