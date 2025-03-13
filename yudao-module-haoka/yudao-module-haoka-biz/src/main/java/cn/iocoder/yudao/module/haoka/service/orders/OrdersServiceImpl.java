package cn.iocoder.yudao.module.haoka.service.orders;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo.OrderOperateLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.HaoKaProductRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.ProductLimitAreaRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.ProductLimitCardRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.ProductLimitRespVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.blacklist.BlackListDO;
import cn.iocoder.yudao.module.haoka.enums.LogisticsCompany;
import cn.iocoder.yudao.module.haoka.service.api.models.ApiDealResp;
import cn.iocoder.yudao.module.haoka.service.api.ApiDealStrategyService;
import cn.iocoder.yudao.module.haoka.service.api.models.OrderApiCreateParam;
import cn.iocoder.yudao.module.haoka.service.api.models.OrderApiCreateResp;
import cn.iocoder.yudao.module.haoka.service.api.models.OrderApiQueryResp;
import cn.iocoder.yudao.module.haoka.service.blacklist.BlackListService;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.orderCatch.DouDianOrderCatchServiceImpl;
import cn.iocoder.yudao.module.haoka.service.orderoperatelog.OrderOperateLogService;
import cn.iocoder.yudao.module.haoka.service.product.ProductLimitService;
import cn.iocoder.yudao.module.haoka.service.smstask.SmsTaskService;
import cn.iocoder.yudao.module.haoka.utils.IdCardAgeCalculator;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.doudian.open.api.order_addOrderRemark.param.OrderAddOrderRemarkParam;
import com.doudian.open.api.order_logisticsAdd.OrderLogisticsAddResponse;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.haoka.controller.admin.orders.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.haoka.dal.mysql.orders.OrdersMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.invalidParamException;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 订单 Service 实现类
 *
 * @author xiongxiong
 */
@Service
@Validated
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, OrdersDO> implements OrdersService {
    @Lazy
    @Resource
    private OrdersService ordersService;
    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private OnSaleProductService onSaleProductService;
    @Autowired
    @Qualifier(ApiFrom.ApiDealStrategyImpl)
    private ApiDealStrategyService apiDealStrategyService;

    @Resource
    private SmsTaskService smsTaskService;
    @Resource
    private ProductLimitService productLimitService;
    @Resource
    private OrderOperateLogService orderOperateLogService;

    @Resource
    private BlackListService blackListService;

    /**
     * 重新提交订单
     *
     * @param orderId
     * @return
     */
    public Long reCreateOrder(Long orderId) {
        if (ObjectUtil.isEmpty(orderId)) {
            throw invalidParamException("参数orderId不能为空！");
        }
        OrdersDO ordersDO = ordersMapper.selectById(orderId);
        Long statusOld = ordersDO.getStatus();
        if (ObjectUtil.isEmpty(ordersDO)) {
            throw invalidParamException("订单不存在！");
        }
        //  调用上游接口下单，
        //  并且根据上游下单结果处理ordersDO
        // 最后把 处理后的ordersDO 更新存入数据库
        ordersDO = handleOrderCreate(ordersDO);
        updateOrderById(ordersDO);

        return orderId;
    }

    private OrdersDO handleOrderCreate(final OrdersDO ordersDO) {
        OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
        logSaveReqVO.setOrderId(ordersDO.getId());
        logSaveReqVO.setMsg("再次提交上游");
        logSaveReqVO.setMsgType("0");
        logSaveReqVO.setMsgSource("0");
        orderOperateLogService.createOrderOperateLog(logSaveReqVO);
        return createOrderToOperators(ordersDO);
    }

    /**
     * 在号卡系统创建订单
     *
     * @param createReqVO 创建信息
     * @return
     */

    // 19547688    -> 电信  19547688  湖南电信，：号码+号码ID
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createOrders(OrdersSaveReqVO createReqVO) {
        // orderCreateParam='{号码ID:1666666}'
        // createReqVO.getOrderCreateParam();
        // 插入
        OrdersDO orders = BeanUtils.toBean(createReqVO, OrdersDO.class);
        orders.setId(SnowflakeId.generate());
        // 注入产品生产方式 记录初始产品+接口相关信息
        OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(createReqVO.getOnSaleProductId());
        orders.setAutoType(onSaleProductPreOrder.getParentProduct().getAutoType());
        orders.setOnSaleProductId(onSaleProductPreOrder.getId());
        orders.setProductId(onSaleProductPreOrder.getParentProduct().getId());
        orders.setSuperiorProductConfigId(onSaleProductPreOrder.getSuperiorProductConfigRespVO().getId());
        orders.setSuperiorApiId(onSaleProductPreOrder.getSuperiorApiRespVO().getId());
        orders.setProductSku(onSaleProductPreOrder.getParentProduct().getSku());
        // 订单就绪
        orders.setStatus(orders.getStatus() == null ? 100L : orders.getStatus());
        // 已支付
        orders.setRefundStatus(ObjectUtil.isEmpty(orders.getRefundStatus()) ? "800" : orders.getRefundStatus());
        // 未激活
        orders.setActiveStatus(ObjectUtil.isEmpty(orders.getActiveStatus()) ? "0" : orders.getActiveStatus());
        log.error("系统入库订单数据：{}", JSON.toJSONString(orders));
        ordersMapper.insert(orders);


        // 创建后需要发送短信
        OrdersDO ordersDO = ordersMapper.selectById(orders.getId());
        smsTaskService.sendSMS(
                ordersDO.getStatus(),
                ordersDO.getId(),
                ordersDO.getSource(),
                ordersDO.getOnSaleProductId(),
                ordersDO.getRefundStatus(),
                ordersDO.getCallStatus(),
                ordersDO.getAddressMobile(),
                ordersDO
        );
        // 异步判断是否自动提交审核订单
//        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
//            @Override
//            public void afterCommit() {
//                //异步操作
//                asyncSubmitAuditOrders(ordersDO);
//            }
//        });
        log.error("判断自动提交审核前订单数据：{}", JSON.toJSONString(ordersDO));
        ordersService.asyncSubmitAuditOrders(ordersDO);
        // 返回
        return orders.getId();
    }

    /**
     * 异步判断是否自动提交审核订单
     *
     * @param ordersDO
     */
    @Async
    public void asyncSubmitAuditOrders(OrdersDO ordersDO) {
        // 是否自动生产
        Integer autoType = ordersDO.getAutoType();
        if (2 == autoType) {
            // 自动生产 调用提交初审
            OrdersSaveReqVO ordersSaveReqVO = new OrdersSaveReqVO();
            ordersSaveReqVO.setId(ordersDO.getId());
            ordersSaveReqVO.setStatus(120L);
            ordersService.updateOrders(ordersSaveReqVO);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateOrders(OrdersSaveReqVO updateReqVO) {
        // 校验存在
        // 更新
        OrdersDO oldOrderDo = ordersMapper.selectById(updateReqVO.getId());
        if (oldOrderDo == null) {
            throw exception(ORDERS_NOT_EXISTS);
        }
        OrdersDO updateObj = BeanUtils.toBean(updateReqVO, OrdersDO.class);
        // 是否审核通过
        boolean canAudit = true;
        // 是否提交初审
        boolean submit = "120".equals(String.valueOf(updateReqVO.getStatus()));
        if (submit) {
            // 提交初审时判断限制条件
            OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(oldOrderDo.getOnSaleProductId());
            ProductLimitRespVO productLimit = productLimitService.getProductLimit(onSaleProductPreOrder.getParentProduct().getHaokaProductLimitId());
            // 市区编码
            String addressCityCode = oldOrderDo.getAddressCityCode();
            // 省编码
            String addressProvinceCode = oldOrderDo.getAddressProvinceCode();
            // 身份证号码
            String idCardNum = oldOrderDo.getIdCardNum();
            int age = IdCardAgeCalculator.calculateAge(oldOrderDo.getIdCardNum());
            Integer ageMax = productLimit.getAgeMax();
            Integer ageMin = productLimit.getAgeMin();
            if (ObjectUtil.isNotEmpty(ageMax) && ObjectUtil.isNotEmpty(ageMin) && age <= ageMax && age >= ageMin) {
                // 年龄校验不通过 开卡失败
                OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                logSaveReqVO.setOrderId(updateObj.getId());
                logSaveReqVO.setMsg("提交初审:年龄限制校验不通过");
                logSaveReqVO.setMsgType("1");
                logSaveReqVO.setMsgSource("0");
                orderOperateLogService.createOrderOperateLog(logSaveReqVO);
                updateObj.setStatus(-451L);
                updateObj.setReason(oldOrderDo.getReason() + "\n" + "提交初审:年龄限制校验不通过");
                // 初审不通过
                canAudit = false;
            }
            List<ProductLimitCardRespVO> productLimitCardRespVO = productLimit.getProductLimitCardRespVO();
            if (ObjectUtil.isNotEmpty(productLimitCardRespVO)) {
                for (ProductLimitCardRespVO limitCardRespVO : productLimitCardRespVO) {
                    String cardNum = String.valueOf(limitCardRespVO.getCardNum());
                    if (idCardNum.startsWith(cardNum)) {
                        // 身份证号码校验不通过 开卡失败
                        OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                        logSaveReqVO.setOrderId(updateObj.getId());
                        logSaveReqVO.setMsg("提交初审:身份证号码限制校验不通过");
                        logSaveReqVO.setMsgType("1");
                        logSaveReqVO.setMsgSource("0");
                        orderOperateLogService.createOrderOperateLog(logSaveReqVO);
                        updateObj.setStatus(-451L);
                        // 初审不通过
                        updateObj.setReason(oldOrderDo.getReason() + "\n" + "提交初审:身份证号码限制校验不通过");
                        canAudit = false;
                        break;
                    }
                }
            }
            List<ProductLimitAreaRespVO> productLimitAreaVos = productLimit.getProductLimitAreaVos();


            // 地区限制检查
            if (CollectionUtil.isNotEmpty(productLimitAreaVos)) {

                // 允许的地区编码
                List<String> allowedAreaCode = productLimitAreaVos
                        .stream()
                        .filter(ProductLimitAreaRespVO::getAllowed)
                        .map(ProductLimitAreaRespVO::getAddressCode)
                        .toList();
                // 不在允许的地区编码
                if (CollectionUtil.isNotEmpty(allowedAreaCode) && !allowedAreaCode.contains(addressProvinceCode)) {
                    updateObj.setStatus(125L);
                    OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                    logSaveReqVO.setOrderId(updateObj.getId());
                    logSaveReqVO.setMsg("提交初审:敏感地区待审核");
                    logSaveReqVO.setMsgType("1");
                    logSaveReqVO.setMsgSource("0");
                    orderOperateLogService.createOrderOperateLog(logSaveReqVO);
                    // 初审不通过
                    updateObj.setReason(oldOrderDo.getReason() + "\n" + "提交初审:敏感地区待审核");
                    canAudit = false;
                }

                List<String> notAllowedAreaCode = productLimitAreaVos
                        .stream()
                        .filter(o -> !o.getAllowed())
                        .map(ProductLimitAreaRespVO::getAddressCode)
                        .toList();
                // 在不发货的地区编码中
                if (CollectionUtil.isNotEmpty(notAllowedAreaCode) && notAllowedAreaCode.contains(addressProvinceCode)) {
                    updateObj.setStatus(125L);
                    OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                    logSaveReqVO.setOrderId(updateObj.getId());
                    logSaveReqVO.setMsg("提交初审:敏感地区待审核");
                    logSaveReqVO.setMsgType("1");
                    logSaveReqVO.setMsgSource("0");
                    orderOperateLogService.createOrderOperateLog(logSaveReqVO);
                    // 初审不通过
                    updateObj.setReason(oldOrderDo.getReason() + "\n" + "提交初审:敏感地区待审核");
                    canAudit = false;
                }

            }

            // 黑名单判断
            List<BlackListDO> list = blackListService.list();
            boolean blacklisted = isBlacklisted(list, oldOrderDo.getAddressMobile(), idCardNum);
            if (blacklisted) {
                updateObj.setStatus(-451L);
                OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                logSaveReqVO.setOrderId(updateObj.getId());
                logSaveReqVO.setMsg("提交初审:该订单身份证号码或手机号在系统黑名单中");
                logSaveReqVO.setMsgType("1");
                logSaveReqVO.setMsgSource("0");
                orderOperateLogService.createOrderOperateLog(logSaveReqVO);
                // 初审不通过
                updateObj.setReason(oldOrderDo.getReason() + "\n" + "提交初审:该订单身份证号码或手机号在系统黑名单中");
                canAudit = false;
            }
            log.error("提交审核的订单数据：{}", JSON.toJSONString(updateObj));
        }
        log.error("更新订单前的数据：{}", JSON.toJSONString(updateObj));
        updateOrderById(updateObj);
        // 异步处理 审核成功是否自动进单
        Integer autoType = oldOrderDo.getAutoType();
        // 联合条件： 自动生产 && 审核通过 && 提交初审
        if (2 == autoType && canAudit && submit) {
//            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
//                @Override
//                public void afterCommit() {
//                    //异步操作
//                    asyncAuditOrders(updateObj);
//                }
//            });
            ordersService.asyncAuditOrders(updateObj);
        }
    }

    /**
     * 异步判断是否自动审核订单
     *
     * @param ordersDO
     */
    @Async
    public void asyncAuditOrders(OrdersDO ordersDO) {
        // 自动生产 调用审核
        OrdersSaveReqVO ordersSaveReqVO = BeanUtils.toBean(ordersDO, OrdersSaveReqVO.class);
        ordersSaveReqVO.setStatus(450L);
        ordersService.auditOrdersAsync(ordersSaveReqVO);
    }

    /**
     * 判断手机号和身份证是否在黑名单中
     *
     * @param list
     * @param phoneNumber
     * @param idcard
     * @return
     */
    public static boolean isBlacklisted(List<BlackListDO> list, String phoneNumber, String idcard) {
        if (CollectionUtil.isEmpty(list)) {
            return false;
        }
        Set<String> phoneSet = list.stream()
                .map(BlackListDO::getAddressPhone)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        Set<String> idcardSet = list.stream()
                .map(BlackListDO::getPersonIdCard)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        boolean isPhoneBlacklisted = phoneSet.contains(phoneNumber);
        boolean isIdcardBlacklisted = idcardSet.contains(idcard);
        // 如果手机号或身份证号在黑名单中，返回 true
        return isPhoneBlacklisted || isIdcardBlacklisted;
    }


    private void updateOrderById(OrdersDO updateObj) {
        OrdersDO oldOrderDo = ordersMapper.selectById(updateObj.getId());
        if (oldOrderDo == null) {
            throw exception(ORDERS_NOT_EXISTS);
        }
        // 保证下面字段信息不会变化
        updateObj.setOnSaleProductId(oldOrderDo.getOnSaleProductId());
        updateObj.setProducerId(oldOrderDo.getProducerId());
        updateObj.setSuperiorProductConfigId(oldOrderDo.getSuperiorProductConfigId());
        updateObj.setSuperiorApiId(oldOrderDo.getSuperiorApiId());
        ordersMapper.updateById(updateObj);
        // 抖音订单判断备注更新
        ordersService.syncDouDian(oldOrderDo, updateObj);
        // 状态变化：发送短信提醒
        if (updateObj.getStatus() != null && updateObj.getStatus().equals(oldOrderDo.getStatus())) {

            smsTaskService.sendSMS(
                    updateObj.getStatus(),
                    updateObj.getId(),
                    updateObj.getSource(),
                    updateObj.getOnSaleProductId(),
                    updateObj.getRefundStatus(),
                    updateObj.getCallStatus(),
                    updateObj.getAddressMobile(),
                    updateObj
            );
        }
    }

    @Async
    public void syncDouDian(OrdersDO oldOrderDo, OrdersDO updateObj) {
        // 抖音订单判断备注更新
        if ("2".equals(oldOrderDo.getSource())) {
            String sellerMemo = oldOrderDo.getSellerMemo();
            String sellerMemo1 = updateObj.getSellerMemo();
            if (StringUtils.isNotBlank(sellerMemo) && StringUtils.isNotBlank(sellerMemo1) && !sellerMemo.equals(sellerMemo1)) {
                OrderAddOrderRemarkParam param = new OrderAddOrderRemarkParam();
                param.setOrderId(oldOrderDo.getRealSourceId());
                param.setRemark(sellerMemo1);
                Long flag = updateObj.getFlag();
                if (null != flag) {
                    param.setIsAddStar("true");
                    param.setStar(String.valueOf(flag));
                }
                DouDianOrderCatchServiceImpl douDianOrderCatchService = new DouDianOrderCatchServiceImpl();
                douDianOrderCatchService.addOrderRemark(param);
            }
//            抖音判断发货
            String trackingNumber = updateObj.getTrackingNumber();
            if (StringUtils.isNotBlank(trackingNumber)) {
                Long trackingCompanyId = updateObj.getTrackingCompanyId();
                String otherSystemCode = LogisticsCompany.getOtherSystemCode(trackingCompanyId);
                String otherSystemName = LogisticsCompany.getOtherSystemName(trackingCompanyId);
                DouDianOrderCatchServiceImpl douDianOrderCatchService = new DouDianOrderCatchServiceImpl();
                OrderLogisticsAddResponse response = douDianOrderCatchService.logisticsAdd(updateObj.getRealSourceId(), otherSystemName, otherSystemCode, trackingNumber);
                if (response != null) {
                    if ("10000".equals(response.getCode())) {
//             订单发货成功
                        updateObj.setStatus(550L);
                        updateObj.setUpstreamOrderStatus(550);
                        updateObj.setSellerMemo(oldOrderDo + "\n" + "订单发货成功");
                    } else {
                        String subMsg = response.getSubMsg();
                        OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                        logSaveReqVO.setOrderId(updateObj.getId());
                        logSaveReqVO.setMsg("订单发货失败:" + subMsg);
                        logSaveReqVO.setMsgType("0");
                        logSaveReqVO.setMsgSource("1");
                        log.error("订单发货失败,{}", subMsg);
                        updateObj.setReason(oldOrderDo.getReason() + "\n" + "订单发货失败:" + subMsg);
                        orderOperateLogService.createOrderOperateLog(logSaveReqVO);
                    }
                    updateOrderById(updateObj);
                }
            }
        }
    }


    @Async
    @Override
    public void auditOrdersAsync(OrdersSaveReqVO updateReqVO) {
        auditOrders(updateReqVO);
    }

    @Override
    public void auditOrders(OrdersSaveReqVO updateReqVO) {
        log.error("【审核订单开始】,订单数据{}", JSON.toJSONString(updateReqVO));
        // 校验存在
        OrdersDO ordersOld = validateOrdersExists(updateReqVO.getId());
        // 校验是否可以审核
        validateOrdersIfAudit(updateReqVO.getId());
        // 更新
        OrdersDO updateObj = BeanUtils.toBean(updateReqVO, OrdersDO.class);
        // 判断自动发货还是手动发货 根据在售产品查询产品配置中的发货类型
        OnSaleProductPreOrderRespVO onSaleProduct = onSaleProductService.getOnSaleProductPreOrder(updateObj.getOnSaleProductId());
        HaoKaProductRespVO haoKaProduct = onSaleProduct.getParentProduct();
        Integer autoType = haoKaProduct.getAutoType();
        updateObj.setAutoType(autoType);

        updateOrderById(updateObj);
        Long status = updateObj.getStatus();
//        进入审核流程
        log.error("【审核订单开始】,订单状态：{}", status);
        if (status != null && status == 450L) {
            // 450 审核通过
            if ("2".equals(String.valueOf(autoType))) {
                // 自动生产
                OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                logSaveReqVO.setOrderId(updateObj.getId());
                logSaveReqVO.setMsg("已自动提交到上游");
                logSaveReqVO.setMsgType("0");
                logSaveReqVO.setMsgSource("1");
                log.error("【审核订单自动生产】,操作日志数据：{}", JSON.toJSONString(logSaveReqVO));
                orderOperateLogService.createOrderOperateLog(logSaveReqVO);
                log.error("【审核订单自动提交上游】,订单数据：{}", JSON.toJSONString(updateObj));
                try {
                    createOrderToOperators(updateObj);
                } catch (Exception e) {
                    log.error("【审核订单自动提交上游异常】,订单数据：{},异常信息{},异常栈信息{}", JSON.toJSONString(updateObj), e.getMessage(), e);
                    updateObj.setStatus(-460L); // 开卡失败
                    updateObj.setReason(ordersOld.getReason() + "\n" + "自动提交上游异常:" + e.getMessage());
                    log.error("【审核订单手动生产】,订单数据：{}", JSON.toJSONString(updateObj));
                    OrderOperateLogSaveReqVO logSaveReqVO1 = new OrderOperateLogSaveReqVO();
                    logSaveReqVO1.setOrderId(updateObj.getId());
                    logSaveReqVO1.setMsg("自动提交上游异常:" + e.getMessage());
                    logSaveReqVO1.setMsgType("1");
                    logSaveReqVO1.setMsgSource("0");
                    log.error("【审核订单手动生产】,操作日志数据：{}", JSON.toJSONString(logSaveReqVO1));
                    orderOperateLogService.createOrderOperateLog(logSaveReqVO1);
                }
            } else {
//                手动生产
                log.error("【审核订单手动生产】,订单数据：{}", JSON.toJSONString(updateObj));
                updateObj.setStatus(450L);
                OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                logSaveReqVO.setOrderId(updateObj.getId());
                logSaveReqVO.setMsg("进入手动生产订单流程");
                logSaveReqVO.setMsgType("0");
                logSaveReqVO.setMsgSource("0");
                log.error("【审核订单手动生产】,操作日志数据：{}", JSON.toJSONString(logSaveReqVO));
                orderOperateLogService.createOrderOperateLog(logSaveReqVO);
            }
            log.error("【审核订单完成】,订单数据：{}", JSON.toJSONString(updateObj));
            updateOrderById(updateObj);
        }
        // 如果是抖音订单  则需要调用抖音接口 返回审核结果
//        orderRevicer(ordersOld.getSource(), ordersOld.getRealSourceId());
        // 状态变化：发送短信提醒
        if (updateObj.getStatus() != null && !updateObj.getStatus().equals(ordersOld.getStatus())) {
            smsTaskService.sendSMS(
                    updateObj.getStatus(),
                    updateObj.getId(),
                    updateObj.getSource(),
                    updateObj.getOnSaleProductId(),
                    updateObj.getRefundStatus(),
                    updateObj.getCallStatus(),
                    updateObj.getAddressMobile(),
                    updateObj
            );
        }
    }

    private static void orderRevicer(String source, String realSourceId) {
        if ("2".equals(source)) {
//            if(status != null && status == 450L){
            //审核通过
            DouDianOrderCatchServiceImpl douDianOrderCatchService = new DouDianOrderCatchServiceImpl();
            douDianOrderCatchService.reviewOrder(0L, realSourceId);
//            }
//            if(status != null && status == -450L){
//                //审核不通过
//                DouDianOrderCatchServiceImpl douDianOrderCatchService = new DouDianOrderCatchServiceImpl();
//                douDianOrderCatchService.reviewOrder(200005L, realSourceId);
//            }
        }
    }

    /**
     * 提交订单
     *
     * @param updateReqVO
     */
    @Override
    public void submitOrders(OrdersSaveReqVO updateReqVO) {
//        OrdersDO updateObj = BeanUtils.toBean(updateReqVO, OrdersDO.class);
        OrdersDO ordersDO = ordersMapper.selectById(updateReqVO.getId());
        createOrderToOperators(ordersDO);
    }

    @Override
    public void submitUpStreamStatus(OrdersSaveReqVO updateReqVO) {

    }

    /**
     * 强制修改订单提交状态
     *
     * @param updateReqVO
     */
    @Override
    public void changeStatus(OrdersSaveReqVO updateReqVO) {
        OrdersDO ordersDO = validateOrdersExists(updateReqVO.getId());
        Long status = updateReqVO.getStatus();
        if ("1".equals(String.valueOf(status))) {
            // 提交成功
            ordersDO.setStatus(500L);
            ordersDO.setUpstreamOrderStatus(500);
            String source = ordersDO.getSource();
            String realSourceId = ordersDO.getRealSourceId();
            // 如果是抖音订单  则需要调用抖音接口 返回审核结果 source判断了抖音
            orderRevicer(source, realSourceId);
        } else {
            // 提交失败
            ordersDO.setStatus(-460L);
            ordersDO.setUpstreamOrderStatus(-460);
        }
        updateOrderById(ordersDO);
    }

    /**
     * 调用运营商产生订单(在运营商侧创建订单)
     */
    private OrdersDO createOrderToOperators(OrdersDO ordersDOUnreleasable) {
        var ordersDO = getOrders(ordersDOUnreleasable.getId());
        // 向上游提交订单
        OrderApiCreateParam param = new OrderApiCreateParam();
        BeanUtils.copyProperties(ordersDO, param);
        ApiDealResp<OrderApiCreateResp> orderResponse = apiDealStrategyService.createOrder(param);
        // 是否是是上游黑名单  如果是 存本地黑名单 todo
        Boolean isBlack = orderResponse.getIsBlack();
        // 上游是否支持这个接口
        // Boolean isSupport = orderResponse.getIsSupport(); 都支持创建订单的   查询不一定
        // 是否成功？
        Boolean success = orderResponse.getSuccess();
        // 响应信息
        String msg = orderResponse.getMsg();

        // 记录操作记录
        OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
        logSaveReqVO.setOrderId(ordersDO.getId());
        // 失败原因
        String reason = ordersDO.getReason();
        if (success) {
            // 订单调用接口返回结果
            logSaveReqVO.setMsgSource("1");

            // 订单创建结果
            OrderApiCreateResp orderData = orderResponse.getData();
            String orderStatusCode = orderData.getOrderStatusCode();
            // 上游订单状态
            ordersDO.setUpstreamOrderStatus(Integer.valueOf(orderStatusCode));
            // api记录成功操作记录
            if ("0".equals(orderStatusCode)) {
                String supplierOrderStatusDesc = orderData.getSupplierOrderStatusDesc();
                // 提交异常
                logSaveReqVO.setMsgType("1");
                ordersDO.setStatus(-460L);
                logSaveReqVO.setMsg(supplierOrderStatusDesc);
                ordersDO.setReason(reason + "\n" + supplierOrderStatusDesc);
            } else {
                // 成功 470
                // ordersDO 记录 create param 和 响应信息
                ordersDO.setOrderCreateResponse(orderData.getOrderCreateResponse());
                // 上游订单ID
                String supplierOrderId = orderData.getSupplierOrderId();
                ordersDO.setUpstreamOrderId(supplierOrderId);
                logSaveReqVO.setMsgType("0");
                ordersDO.setStatus(470L);
                logSaveReqVO.setMsg("提单成功");
                ordersDO.setMemo("提单成功");
                ordersDO.setPlanMobileProduced(ordersDO.getPlanMobile());
                String planMobileProduced = orderData.getPlanMobileProduced();
                if (StringUtils.isNotEmpty(planMobileProduced)) {
                    ordersDO.setPlanMobileProduced(planMobileProduced);
                }
                // 如果是抖音订单  则需要调用抖音接口 返回审核结果
                orderRevicer(ordersDO.getSource(), ordersDO.getRealSourceId());
            }
        } else {
            // 系统失败操作记录
            logSaveReqVO.setMsg(msg);
            logSaveReqVO.setMsgSource("0");
            logSaveReqVO.setMsgType("1");
            // 产品定义存在问题
            ordersDO.setStatus(450L);
            ordersDO.setReason(reason + "\n" + msg);
        }
        orderOperateLogService.createOrderOperateLog(logSaveReqVO);
        // 更新订单
        updateOrderById(ordersDO);
        return ordersDO;
    }

    @Override
    public void deleteOrders(Long id) {
        // 校验存在
        validateOrdersExists(id);
        // 删除
        ordersMapper.deleteById(id);
    }

    private OrdersDO validateOrdersExists(Long id) {
        OrdersDO ordersDO = ordersMapper.selectById(id);
        if (ordersDO == null) {
            throw exception(ORDERS_NOT_EXISTS);
        }
        return ordersDO;
    }

    private void validateOrdersIfAudit(Long id) {
        OrdersDO ordersDO = ordersMapper.selectById(id);
        ArrayList<Long> longs = Lists.newArrayList(120L, 125L, 200L);
        if (!longs.contains(ordersDO.getStatus())) {
            throw exception(ORDERS_NOT_AUDIT);
        }
    }

    @Override
    public OrdersDO getOrders(Long id) {
        return ordersMapper.selectById(id);
    }

    @Override
    public PageResult<OrdersDO> getOrdersPage(OrdersPageReqVO pageReqVO) {
        return ordersMapper.selectPage(pageReqVO);
    }


    /**
     * 上游订单状态 转换为系统状态
     *
     * @param upstreamOrderStatus 上游订单状态（-430 生产异常 -460 提交异常 0 开卡中470  待发货500 已发货550 已激活700）
     * @return 系统状态
     */
    private Long switchUpstreamOrderStatus(Integer upstreamOrderStatus) {
        return switch (upstreamOrderStatus) {
            case -430 -> 0L;
            case -460 -> 2L;
            case 0 -> 3L;
            case 470 -> 4L;
            case 500 -> 5L;
            case 700 -> 6L;
            default -> {
                log.error("未知上游订单状态{}", upstreamOrderStatus);
                yield 0L;
            }
        };
    }


    /**
     * @param orderId                         订单ID
     * @param upstreamOrderStatus             上游订单状态（-430 生产异常 -460 提交异常 0 开卡中470  待发货500 已发货550 已激活700）
     * @param upstreamOrderStatusDescOrReason 状态描述或者原因
     */
    public void changeUpstreamOrderStatus(Long orderId,
                                          Integer upstreamOrderStatus,
                                          String upstreamOrderStatusDescOrReason,
                                          UpstreamOrderStatusInfo upstreamOrderStatusInfo) {
        OrdersDO ordersDO = validateOrdersExists(orderId);
        if (upstreamOrderStatusDescOrReason != null) {
            String oldReason = ordersDO.getReason() == null ? "" : ordersDO.getReason();
            ordersDO.setReason(upstreamOrderStatusDescOrReason + ";\n" + oldReason);
        }

        if (Objects.equals(upstreamOrderStatus, ordersDO.getUpstreamOrderStatus())) {
            log.debug("上游订单状态没变化,订单ID:{}", orderId);
            return;
        }

        // （-430 生产异常 -460 提交异常 0 开卡中470  待发货500 已发货550 已激活700）
        Long orderStatus = this.switchUpstreamOrderStatus(upstreamOrderStatus);
        ordersDO.setStatus(orderStatus);

        if (upstreamOrderStatusInfo != null) {
            // 上游产生物流信息
            String trackingNumber = upstreamOrderStatusInfo.getTrackingNumber();
            if (trackingNumber != null) {
                ordersDO.setPlanMobileProduced(trackingNumber);
            }
            String trackingCompany = upstreamOrderStatusInfo.getTrackingCompany();
            if (trackingCompany != null) {
                ordersDO.setPlanMobileProduced(trackingCompany);
            }
            // 上游生产号码
            String planMobileProduced = upstreamOrderStatusInfo.getPlanMobileProduced();
            if (planMobileProduced != null) {
                ordersDO.setPlanMobileProduced(planMobileProduced);
            }
        }


        // 更新订单
        this.updateOrderById(ordersDO);
    }

}
