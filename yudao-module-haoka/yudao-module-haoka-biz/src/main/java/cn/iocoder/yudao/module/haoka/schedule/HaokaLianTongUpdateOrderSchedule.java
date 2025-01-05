package cn.iocoder.yudao.module.haoka.schedule;


import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.framework.tenant.core.service.TenantFrameworkService;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiLianTongService;
import cn.iocoder.yudao.module.haoka.controller.admin.orders.vo.OrdersPageReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.service.api.ApiDealStrategyService;
import cn.iocoder.yudao.module.haoka.service.api.models.ApiDealResp;
import cn.iocoder.yudao.module.haoka.service.api.models.OrderApiQueryResp;
import cn.iocoder.yudao.module.haoka.service.orders.OrdersService;
import com.alibaba.fastjson.JSON;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class HaokaLianTongUpdateOrderSchedule {

    @Resource
    private OrdersService ordersService;

    @Autowired
    @Qualifier(ApiFrom.ApiDealStrategyImpl)
    private ApiDealStrategyService apiDealStrategyService;

    @Resource
    private TenantFrameworkService tenantFrameworkService;

    @Resource
    private ApiLianTongService apiLianTongService;

    @Scheduled(cron = "0 */10 * * * ?")
    public void updateOrder() {
        String type = new String();

        log.info("开始-----------更新订单开始--------------------");
        tenantFrameworkService.getTenantIds().forEach((tenantId) -> {
            log.info("开始-----------更新订单开始---------tenantId-----------{}",tenantId);
            OrdersPageReqVO pageReqVO = new OrdersPageReqVO();

            TenantContextHolder.setTenantId(tenantId);
            int pageNo = 0;
            int pageSize = 100;
            Long total = 100L;

            while ((long) pageNo * pageSize < total) {
                pageNo += 1;
                pageReqVO.setPageNo(pageNo);
                pageReqVO.setPageSize(pageSize);

                // 需要更新的订单过滤 todo
                // pageReqVO.setStatus(Lists.asList(1));

                PageResult<OrdersDO> ordersPage = ordersService.getOrdersPage(pageReqVO);
                total = ordersPage.getTotal();
                for (OrdersDO ordersDO : ordersPage.getList()) {
                    updateOrderInfo(ordersDO);
                }
            }
        });
        log.info("结束-----------更新订单结束--------------------");
    }


    private void updateOrderInfo(final OrdersDO ordersDO) {
        log.info("更新前--：{}", JSON.toJSONString(ordersDO));
        ApiDealResp<OrderApiQueryResp> updateOrderInfo = apiDealStrategyService.getUpdateOrderInfo(ordersDO);
        // todo 上游更新
        ordersService.updateById(ordersDO);
        log.info("更新后--：{}", JSON.toJSONString(ordersDO));
    }
}
