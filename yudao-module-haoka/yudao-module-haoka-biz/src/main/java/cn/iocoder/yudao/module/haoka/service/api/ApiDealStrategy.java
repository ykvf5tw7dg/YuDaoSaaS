package cn.iocoder.yudao.module.haoka.service.api;

public interface ApiDealStrategy {
   ApiDealResp<OrderApiCreateResp>  createOrder(OrderApiCreateParam param);

   ApiDealResp<OrderApiQueryResp >  queryOrder(
           OrderApiQueryParam param);
}
