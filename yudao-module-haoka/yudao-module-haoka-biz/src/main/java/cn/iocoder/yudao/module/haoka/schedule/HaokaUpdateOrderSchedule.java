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
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.orders.vo.OrdersPageReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.service.api.ApiDealStrategyService;
import cn.iocoder.yudao.module.haoka.service.api.models.ApiDealResp;
import cn.iocoder.yudao.module.haoka.service.api.models.OrderApiQueryResp;
import cn.iocoder.yudao.module.haoka.service.orders.OrdersService;
import cn.iocoder.yudao.module.haoka.service.orders.UpstreamOrderStatusInfo;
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


    @Scheduled(cron = "0 */1 * * * ?")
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

                // 需要更新的订单过滤 todo：从本地查询出需要从上游同步状态的订单
                // 1	订单未就绪	-100
                //2	订单已就绪	100
                //3	待解密	101
                //4	刷单拦截	110
                //5	初步审核	120
                //6	订单欠费	122
                //7	敏感地区待审核	125
                //8	待完善证件信息	150
                //9	照片待审核	200
                //10	待开卡	450
                //11	已领取	460
                //12	开卡中	470
                //13	待发货	500
                //14	已发货	550
                //15	已退货	-700
                //16	发货后失败	-560
                //17	初审失败	-451
                //18	开卡失败	-460
                //19	证件不合格待重传	-200
                //20	订单终止	0
                // pageReqVO.setStatus(Lists.newArrayList(460L,470L,500L,550L)); // 已经完成/取消/删除的订单，不需要再从上游同步，这里过滤掉

                while ((long) pageNo * pageSize < total) {
                    pageNo += 1;
                    pageReqVO.setPageNo(pageNo);
                    pageReqVO.setPageSize(pageSize);
                    PageResult<OrdersDO> ordersPage = ordersService.getOrdersPage(pageReqVO);
                    total = ordersPage.getTotal();
                    for (OrdersDO ordersDO : ordersPage.getList()) {
                        if (554892432475426816L != ordersDO.getId()) {
                            continue;
                        }
                        // 开始从上游同步订单状态，解析，并且更新本地订单状态
                        updateOrderInfo(ordersDO);
                    }

                    Thread.sleep(1000 * 10);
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


    // 开始从上游同步订单状态，解析，并且更新本地订单状态
    private void updateOrderInfo(final OrdersDO ordersDO) {
        log.info("更新前--：{}", JSON.toJSONString(ordersDO));
        // 查询上游的订单结果
        ApiDealResp<OrderApiQueryResp> resp = apiDealStrategyService.getUpdateOrderInfo(ordersDO);
        // 上游是否支持查询接口 ：比如联通不支持查询接口，走消息队列
        if (!resp.getIsSupport()) {
            return;
        }
        // 上游黑名单
        if (resp.getIsBlack()) {

        }
        // 查询成功？
        if (!resp.getSuccess()) {
            // 不成功原因
            String msg = resp.getMsg();
        }

        // 查询结果
        OrderApiQueryResp data = resp.getData();

        if (data == null) {
            return;
        }

        // 订单状态
        String orderStatusCode = data.getOrderStatusCode();
        if (StringUtils.isNotEmpty(orderStatusCode)) {
            try {
                ordersDO.setUpstreamOrderStatus(Integer.valueOf(orderStatusCode));
            } catch (Exception e) {
                log.error(e.getMessage());
            }

        }


        // 上游对订单状态的描述
        String orderStatusDesc = data.getSupplierOrderStatusDesc();
        if (StringUtils.isNotEmpty(orderStatusDesc)) {
            ordersDO.setUpStatus(orderStatusDesc);
        }


        Long orderId = ordersDO.getId();
        Integer upstreamOrderStatus = Integer.valueOf(orderStatusCode);
        String upstreamOrderStatusDescOrReason = data.getSupplierOrderStatusDesc();

        UpstreamOrderStatusInfo upstreamOrderStatusInfo = new UpstreamOrderStatusInfo();

        String trackingNumber = data.getTrackingNumber();
        if (StringUtils.isNotEmpty(trackingNumber)) {
            upstreamOrderStatusInfo.setTrackingNumber(trackingNumber);
        }
        String trackingCompany = data.getTrackingCompany();
        if (StringUtils.isNotEmpty(trackingCompany)) {
            upstreamOrderStatusInfo.setTrackingCompany(trackingCompany);
        }
        if (data.isNeedUpdateProducePhoneNum()) {
            upstreamOrderStatusInfo.setPlanMobileProduced(data.getSupplierPhoneNumber());
        }

        ordersService.changeUpstreamOrderStatus(orderId, upstreamOrderStatus, upstreamOrderStatusDescOrReason,
                upstreamOrderStatusInfo);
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
                continue;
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
                String ordersDO_None = "OrdersDO 本地不存在该订单";
                try {
                    String orderId = msg.getOrder();
                    OrdersDO ordersDO = ordersService.getOne(new LambdaQueryWrapperX<OrdersDO>().eq(OrdersDO::getUpstreamOrderId, orderId));

                    if (ordersDO == null) {
                        logForOrder.setSuccess(false);

                        logForOrder.setErrorInfo(ordersDO_None);
                        log.debug(ordersDO_None);
                        continue;
                    }

                    /** state
                     * 订单变更类型：1：激活,2：退单(激活前),3:转套餐(要根据产品id判断是否为享有特权的套餐),4：销户(激活后),6:首充数据同步,
                     * C1：开户完成,E0：发货,SX:未支付超期,AX:未支付用户取消，SX和AX状态目前仅支持3.27接口同步订单
                     */


                    //    物流单号  发货时必传


                    // 上游状态 要转换为本地状态
                    String state = msg.getState();
                    //
                    if (StringUtils.isNotEmpty(state)) {
                        // E0：发货,
                        if ("E0".equals(state)) {
                            String trackingNumber = msg.getTrackingNumber();
                            ordersDO.setTrackingNumber(trackingNumber);
                            ordersDO.setTrackingCompany("EMS");

                            // ordersService.updateById(ordersDO);
                        }
                        // 1：激活
                        if ("1".equals(state)) {
                            // ordersService.updateById(ordersDO);
                        }

                        // 退单 2 4 SX AX
                        if ("2,4,SX,AX".contains(state)) {
                            // ordersService.updateById(ordersDO);
                        }
                    }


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
