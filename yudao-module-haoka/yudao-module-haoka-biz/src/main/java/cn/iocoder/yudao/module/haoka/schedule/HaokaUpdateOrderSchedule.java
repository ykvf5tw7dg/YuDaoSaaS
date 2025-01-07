package cn.iocoder.yudao.module.haoka.schedule;


import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.framework.tenant.core.service.TenantFrameworkService;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiLianTongService;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingMessageGetResponse;
import cn.iocoder.yudao.module.haoka.controller.admin.orders.vo.OrdersPageReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.service.api.ApiDealStrategyService;
import cn.iocoder.yudao.module.haoka.service.api.models.ApiDealResp;
import cn.iocoder.yudao.module.haoka.service.api.models.OrderApiQueryResp;
import cn.iocoder.yudao.module.haoka.service.orders.OrdersService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import cn.iocoder.yudao.module.haoka.service.superiorapilog.SuperiorApiLogService;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class HaokaUpdateOrderSchedule {

    @Resource
    private OrdersService ordersService;

    @Autowired
    @Qualifier(ApiFrom.ApiDealStrategyImpl)
    private ApiDealStrategyService apiDealStrategyService;

    @Resource
    private TenantFrameworkService tenantFrameworkService;

    @Resource
    private SuperiorApiService superiorApiService;


    @Resource
    protected SuperiorApiLogService superiorApiLogService;

    @Resource
    private ApiLianTongService apiLianTongService;


    @Scheduled(cron = "0 */22 * * * ?")
    public void updateOrder() {
        log.info("开始-----------更新订单开始--------------------");
        tenantFrameworkService.getTenantIds().forEach((tenantId) -> {
            log.info("开始-----------更新订单开始---------tenantId-----------{}", tenantId);

            TenantContextHolder.setTenantId(tenantId);

            // 通用查询跟新订单
            try {
                OrdersPageReqVO pageReqVO = new OrdersPageReqVO();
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

            } catch (Exception e) {
                log.error(e.getMessage());
            }


            // 联通查询消息队列跟新订单
            try {
                updateLianTongOrderInfo();
            } catch (Exception e) {
                log.error(e.getMessage());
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


    /**
     * 更新联通订单
     */
    private void updateLianTongOrderInfo() {


        List<SuperiorApiDO> list = superiorApiService.list();

        if (list.isEmpty()) {
            return;
        }
        for (SuperiorApiDO superiorApiDO : list) {
            if (superiorApiDO.getApiFrom() != 1) {
                break;
            }
            // if (superiorApiDO.getId() < 100) {
            //     break;
            // }
            final SuperiorApiLogSaveReqVO logVoSys = new SuperiorApiLogSaveReqVO();
            logVoSys.setHaokaOrderId(0L);
            logVoSys.setHaokaSuperiorApiId(superiorApiDO.getId());
            logVoSys.setApiType(2);
            try {

                // 消息类型：3-下单消息；4-订单状态变更消息
                getAndDealSuperiorMsg(superiorApiDO, "3");
                getAndDealSuperiorMsg(superiorApiDO, "4");

            } catch (Exception e) {
                logVoSys.setSuccess(false);
                logVoSys.setInnerNote(e.getMessage());
                logVoSys.setErrorInfo(e.getMessage());
            } finally {
                superiorApiLogService.createSuperiorApiLog(logVoSys);
            }
        }
    }

    private void getAndDealSuperiorMsg(SuperiorApiDO superiorApiDO, String msgType) {
        final SuperiorApiLogSaveReqVO logForOrderSys = new SuperiorApiLogSaveReqVO();
        logForOrderSys.setHaokaSuperiorApiId(superiorApiDO.getId());
        logForOrderSys.setApiType(2);
        logForOrderSys.setParam(msgType);
        logForOrderSys.setHaokaOrderId(2L);

        try {


            KingMessageGetResponse msgResponse = apiLianTongService.lianTongMessageGet(superiorApiDO.getId(), msgType);
            logForOrderSys.setResponse(JSON.toJSONString(msgResponse));

            List<KingMessageGetResponse.KingMessageGetBody> msgList = msgResponse.getBody();
            if (ObjectUtil.isEmpty(msgList)) {
                logForOrderSys.setSuccess(false);
                logForOrderSys.setInnerNote(JSON.toJSONString(msgResponse.getRspDesc()));
                return;
            }


            for (KingMessageGetResponse.KingMessageGetBody msg : msgList) {
                final SuperiorApiLogSaveReqVO logForOrder = new SuperiorApiLogSaveReqVO();
                logForOrder.setHaokaSuperiorApiId(superiorApiDO.getId());
                logForOrder.setApiType(2);
                logForOrder.setParam(msgType);
                logForOrder.setResponse(JSON.toJSONString(msg));
                try {
                    String orderId = msg.getOrder();
                    OrdersDO ordersDO = ordersService.getOne(new LambdaQueryWrapperX<OrdersDO>().eq(OrdersDO::getUpstreamOrderId, orderId));

                    if (ordersDO == null) {
                        logForOrder.setSuccess(false);
                        logForOrder.setErrorInfo("OrdersDO 本地不存在该订单");
                        log.debug("OrdersDO 本地不存在该订单");
                        break;
                    }

                    /**
                     * 订单变更类型：1：激活,2：退单(激活前),3:转套餐(要根据产品id判断是否为享有特权的套餐),4：销户(激活后),6:首充数据同步,
                     * C1：开户完成,E0：发货,SX:未支付超期,AX:未支付用户取消，SX和AX状态目前仅支持3.27接口同步订单
                     */


                    //    物流单号  发货时必传
                    String trackingNumber = msg.getTrackingNumber();

                    // 上游状态 要转换为本地状态
                    String state = msg.getState();
                    // todo XX ordersService.updateById(ordersDO);


                    // ordersDO.setStatus(？？？？)
                    ordersService.updateById(ordersDO);

                    // 日志
                    logForOrder.setSuccess(true);
                    logForOrder.setHaokaOrderId(ordersDO.getId());

                    // 删除上游消息
                    apiLianTongService.lianTongMessageDel(superiorApiDO.getId(), msgType, msg.getId());

                } catch (Exception e) {
                    logForOrder.setSuccess(false);
                    logForOrder.setInnerNote(e.getMessage());
                    logForOrder.setErrorInfo(e.getMessage());
                } finally {
                    superiorApiLogService.createSuperiorApiLog(logForOrder);
                }
            }

        } catch (Exception e) {
            logForOrderSys.setSuccess(false);
            logForOrderSys.setInnerNote(e.getMessage());
            logForOrderSys.setErrorInfo(e.getMessage());
        } finally {
            superiorApiLogService.createSuperiorApiLog(logForOrderSys);
        }

    }
}
