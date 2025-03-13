package cn.iocoder.yudao.module.haoka.service.api;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapi.vo.SuperiorApiRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.service.api.models.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import cn.iocoder.yudao.module.haoka.service.superiorapilog.SuperiorApiLogService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component(ApiFrom.ApiDealStrategyImpl)
public class ApiDealServiceImpl implements ApiDealStrategyService {

    @Resource
    private Map<String, ApiDealStrategy> strategyMap;

    @Resource
    private OnSaleProductService onSaleProductService;
    @Resource
    protected SuperiorApiLogService superiorApiLogService;

    @Resource
    private SuperiorApiService superiorApiService;

    @Resource
    private RedissonClient redissonClient;


    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) {
        String redisKey = "ApiDealServiceImpl::createOrder::" + param.getId();
        logVO.setApiType(1);
        logVO.setHaokaOrderId(param.getId());
        logVO.setHaokaProductId(param.getProductId());
        logVO.setHaokaSuperiorApiId(param.getSuperiorApiId());
        // RLock lock = redissonClient.getLock(redisKey);
        try {
//            boolean b = lock.tryLock(1, 20, TimeUnit.SECONDS);
//            if (!b){
//                logVO.setInnerNote("获取不到锁！");
//                return ApiDealResp.failed("获取不到锁");
//            }
            OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
            if (onSaleProductPreOrder == null) {
                String msg = "关联上级产品不存在";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }
            SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(param.getSuperiorApiId());
            if (superiorApi == null) {
                String msg = "关联上游接口不存在";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }

            ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(superiorApi.getApiFrom());
            if (apiDealStrategy == null) {
                String msg = "NoneService";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }
            ApiDealResp<OrderApiCreateResp> respApiDealResp = apiDealStrategy.createOrder(logVO, param);
            if (!respApiDealResp.getIsSupport()) {
                logVO.setSuccess(false);
                logVO.setInnerNote(respApiDealResp.getMsg());
            }
            if (!respApiDealResp.getSuccess()) {
                logVO.setSuccess(false);
                logVO.setInnerNote(respApiDealResp.getMsg());
            }
            return respApiDealResp;
        } catch (Exception e) {
            logVO.setSuccess(false);
            logVO.setResponse(e.getMessage());
            logVO.setErrorInfo(e.getMessage());
            logVO.setInnerNote(e.getMessage());
            return ApiDealResp.failed(e.getMessage());
        } finally {
            // lock.unlock();
            superiorApiLogService.createSuperiorApiLog(logVO);
        }
    }


    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) {
        logVO.setApiType(2);
        logVO.setHaokaOrderId(param.getId());
        logVO.setHaokaProductId(param.getProductId());
        logVO.setHaokaSuperiorApiId(param.getSuperiorApiId());
        Boolean isSupport = true;
        OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
        try {
            // OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
            if (onSaleProductPreOrder == null) {
                String msg = "关联上级产品不存在";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }
            if (onSaleProductPreOrder.getSuperiorApiRespVO() == null) {
                String msg = "关联上游接口不存在--onSaleProductPreOrder.getSuperiorApiRespVO";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }

            SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(onSaleProductPreOrder.getSuperiorApiRespVO().getId());
            if (superiorApi == null) {
                String msg = "关联上游接口不存在";
                logVO.setSuccess(false);
                logVO.setErrorInfo(msg);
                return ApiDealResp.failed(msg);
            }
            ApiDealStrategy apiDealStrategy = this.getApiDealStrategy(superiorApi.getApiFrom());
            if (apiDealStrategy == null) {
                logVO.setSuccess(false);
                String noneService = "NoneService";
                logVO.setErrorInfo(noneService);
                return ApiDealResp.failed(noneService);
            }
            ApiDealResp<OrderApiQueryResp> respApiDealResp = apiDealStrategy.queryOrder(param);
            isSupport = respApiDealResp.getIsSupport();
            if (!isSupport) {
                logVO.setSuccess(false);
                logVO.setInnerNote(respApiDealResp.getMsg());
            }
            if (!respApiDealResp.getSuccess()) {
                logVO.setSuccess(false);
                logVO.setInnerNote(respApiDealResp.getMsg());
            }

            return respApiDealResp;
        } catch (Exception e) {
            logVO.setSuccess(false);
            logVO.setErrorInfo(e.getMessage());
            return ApiDealResp.failed(e.getMessage());
        } finally {
            if (isSupport) {
                if (onSaleProductPreOrder != null
                        && onSaleProductPreOrder.getSuperiorApiRespVO() != null
                        && onSaleProductPreOrder.getSuperiorApiRespVO().getApiFrom() != null
                        && ApiFrom.fromId(onSaleProductPreOrder.getSuperiorApiRespVO().getApiFrom()) == ApiFrom.LianTong) {
                } else {
                    if (!"OrdersDO 本地不存在该订单".equals(logVO.getErrorInfo())){
                        superiorApiLogService.createSuperiorApiLog(logVO);
                    }
                }
            }
        }
    }

    //
    @Override
    public ApiDealResp<OrderApiQueryResp> getUpdateOrderInfo(final OrdersDO ordersDO) {
        OrderApiQueryParam param = new OrderApiQueryParam();

        // 幂等   orderId,上游状态，上游备注

        //

        param.setId(ordersDO.getId());
        param.setOnSaleProductId(ordersDO.getOnSaleProductId());
        param.setSuperiorProductConfigId(ordersDO.getSuperiorProductConfigId());
        param.setProductId(ordersDO.getProductId());
        param.setSupplierOrderId(ordersDO.getUpstreamOrderId());
        param.setPlanMobileProduced(ordersDO.getPlanMobileProduced());
        param.setOrderCreateRequest(ordersDO.getOrderCreateRequest());
        param.setOrderCreateResponse(ordersDO.getOrderCreateResponse());

        return this.queryOrder(new SuperiorApiLogSaveReqVO(), param);

//        // 上游接口不支持根据订单ID查询
//        if (!resp.getIsSupport()) {
//            return;
//        }
//
//        // 查询接口是否调用成功
//        if (!resp.getSuccess()) {
//            return;
//        }
//
//        // 是否被上游拉黑
//        if (resp.getIsBlack()) {
//
//        }
//
//        OrderApiQueryResp data = resp.getData();
//        if (data == null) {
//            return;
//        }
//
//        // 上游对订单状态的描述
//        String orderStatusDesc = data.getSupplierOrderStatusDesc();
//        if (StringUtils.isNotEmpty(orderStatusDesc)) {
//            ordersDO.setUpStatus(orderStatusDesc);
//        }
//        // 对应好卡的订单状态：Todo
//        String orderStatusCode = data.getOrderStatusCode();
//        if (StringUtils.isNotEmpty(orderStatusCode)) {
//            // 对应好卡的订单状态：Todo
//        }
//        // 物流信息 头都
//        String trackingNumber = data.getTrackingNumber();
//        if (StringUtils.isNotEmpty(trackingNumber)) {
//            ordersDO.setTrackingNumber(trackingNumber);
//        }
//        String trackingCompany = data.getTrackingCompany();
//        if (StringUtils.isNotEmpty(trackingCompany)) {
//            ordersDO.setTrackingCompany(trackingCompany);
//        }
    }

    @Override
    public ApiDealStrategy getApiDealStrategy(Long apiFrom) {
        return strategyMap.get(ApiFrom.fromId(apiFrom).getApiDealStrategy());
    }
}
