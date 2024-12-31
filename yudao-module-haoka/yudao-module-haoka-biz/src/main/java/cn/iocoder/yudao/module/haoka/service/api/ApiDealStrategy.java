package cn.iocoder.yudao.module.haoka.service.api;

import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;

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
}
