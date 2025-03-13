package cn.iocoder.yudao.module.haoka.service.api;

import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.service.api.models.*;

public interface ApiDealStrategy {
    default ApiDealResp<OrderApiCreateResp> createOrder(OrderApiCreateParam param) {
        try {
            return createOrder(new SuperiorApiLogSaveReqVO(), param);
        } catch (Exception e) {
              return ApiDealResp.failed(e.getMessage());
        }
    }

    ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) throws Exception;

    default ApiDealResp<OrderApiQueryResp> queryOrder(OrderApiQueryParam param) {
        try {
            return queryOrder(new SuperiorApiLogSaveReqVO(), param);
        } catch (Exception e) {
            return ApiDealResp.failed(e.getMessage());
        }
    }

    ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO,
                                              OrderApiQueryParam param) throws Exception;

    default   ApiDealResp<OrderApiQueryResp> getUpdateOrderInfo(final OrdersDO ordersDO) {
            return ApiDealResp.failed("未处理");
    }
}
