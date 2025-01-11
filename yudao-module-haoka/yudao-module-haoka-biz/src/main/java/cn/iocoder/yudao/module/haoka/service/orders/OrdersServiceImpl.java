package cn.iocoder.yudao.module.haoka.service.orders;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo.OrderOperateLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.HaoKaProductRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.ProductLimitAreaRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.ProductLimitCardRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.ProductLimitRespVO;
import cn.iocoder.yudao.module.haoka.service.api.models.ApiDealResp;
import cn.iocoder.yudao.module.haoka.service.api.ApiDealStrategyService;
import cn.iocoder.yudao.module.haoka.service.api.models.OrderApiCreateParam;
import cn.iocoder.yudao.module.haoka.service.api.models.OrderApiCreateResp;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.orderoperatelog.OrderOperateLogService;
import cn.iocoder.yudao.module.haoka.service.product.ProductLimitService;
import cn.iocoder.yudao.module.haoka.service.smstask.SmsTaskService;
import cn.iocoder.yudao.module.haoka.utils.IdCardAgeCalculator;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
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
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, OrdersDO> implements OrdersService {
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
        ordersMapper.updateById(ordersDO);

        // 判断是否需要发送短信
        // 如果订单订单状态变更需要发送短信
        if (statusOld != null && statusOld.equals(ordersDO.getStatus())) {
            // 创建后需要发送短信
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
        }
        return orderId;
    }

    private OrdersDO handleOrderCreate(final OrdersDO ordersDO) {
        OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
        logSaveReqVO.setOrderId(ordersDO.getId());
        logSaveReqVO.setMsg("再次提交上游");
        logSaveReqVO.setMsgType("0");
        logSaveReqVO.setMsgSource("0");
        orderOperateLogService.createOrderOperateLog(logSaveReqVO);
        return createOrder(ordersDO);
    }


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
        orders.setProducerId(onSaleProductPreOrder.getParentProduct().getId());
        orders.setSuperiorProductConfigId(onSaleProductPreOrder.getSuperiorProductConfigRespVO().getId());
        orders.setSuperiorApiId(onSaleProductPreOrder.getSuperiorApiRespVO().getId());
        // 订单就绪
        orders.setStatus(100L);
        // 已支付
        orders.setRefundStatus("800");
        // 未激活
        orders.setActiveStatus("0");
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
        // 返回
        return orders.getId();
    }

    @Override
    public void updateOrders(OrdersSaveReqVO updateReqVO) {
        // 校验存在
        // 更新
        OrdersDO oldOrderDo = ordersMapper.selectById(updateReqVO.getId());
        if (oldOrderDo == null) {
            throw exception(ORDERS_NOT_EXISTS);
        }
        OrdersDO updateObj = BeanUtils.toBean(updateReqVO, OrdersDO.class);
        if ("120".equals(updateReqVO.getStatus())) {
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
                }

            }

        }

        // 保证下面字段信息不会变化
        updateObj.setOnSaleProductId(oldOrderDo.getOnSaleProductId());
        updateObj.setProducerId(oldOrderDo.getProducerId());
        updateObj.setSuperiorProductConfigId(oldOrderDo.getSuperiorProductConfigId());
        updateObj.setSuperiorApiId(oldOrderDo.getSuperiorApiId());

        ordersMapper.updateById(updateObj);

        // 状态变化：发送短信提醒
        if (updateReqVO.getStatus() != null && updateReqVO.getStatus().equals(oldOrderDo.getStatus())) {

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

    @Override
    public void auditOrders(OrdersSaveReqVO updateReqVO) {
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

        ordersMapper.updateById(updateObj);
        Long status = updateObj.getStatus();
//        进入审核流程
        if (status != null && status == 450L) {
            // 450 审核通过
            if ("2".equals(String.valueOf(autoType))) {
                // 自动生产
                OrderOperateLogSaveReqVO logSaveReqVO = new OrderOperateLogSaveReqVO();
                logSaveReqVO.setOrderId(updateObj.getId());
                logSaveReqVO.setMsg("已自动提交到上游");
                logSaveReqVO.setMsgType("0");
                logSaveReqVO.setMsgSource("1");
                orderOperateLogService.createOrderOperateLog(logSaveReqVO);
                createOrder(updateObj);
            } else {
//                手动生产
                updateObj.setStatus(450L);
                ordersMapper.updateById(updateObj);
            }

        }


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

    /**
     * 提交订单
     *
     * @param updateReqVO
     */
    @Override
    public void submitOrders(OrdersSaveReqVO updateReqVO) {
//        OrdersDO updateObj = BeanUtils.toBean(updateReqVO, OrdersDO.class);
        OrdersDO ordersDO = ordersMapper.selectById(updateReqVO.getId());
        createOrder(ordersDO);
    }

    @Override
    public void submitUpStreamStatus(OrdersSaveReqVO updateReqVO) {

    }

    /**
     * 强制修改订单提交状态
     * @param updateReqVO
     */
    @Override
    public void changeStatus(OrdersSaveReqVO updateReqVO) {
        OrdersDO ordersDO = validateOrdersExists(updateReqVO.getId());
        Long status = updateReqVO.getStatus();
        if("1".equals(String.valueOf(status))){
            // 提交成功
            ordersDO.setStatus(470L);
            ordersDO.setUpstreamOrderStatus(470);
        }else {
            // 提交失败
            ordersDO.setStatus(-460L);
            ordersDO.setUpstreamOrderStatus(-460);
        }
        ordersMapper.updateById(ordersDO);
    }

    /**
     * 调用运营商产生订单
     *
     * @param ordersDO
     */
    private OrdersDO createOrder(OrdersDO ordersDO) {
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
                // 提交异常
                logSaveReqVO.setMsgType("1");
                ordersDO.setStatus(-460L);
                logSaveReqVO.setMsg(orderData.getSupplierOrderStatusDesc());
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
            }
        } else {
            // 系统失败操作记录
            logSaveReqVO.setMsg(msg);
            logSaveReqVO.setMsgSource("0");
            logSaveReqVO.setMsgType("1");
            // 产品定义存在问题
            ordersDO.setStatus(450L);
        }
        orderOperateLogService.createOrderOperateLog(logSaveReqVO);
        // 更新订单
        ordersMapper.updateById(ordersDO);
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

}
