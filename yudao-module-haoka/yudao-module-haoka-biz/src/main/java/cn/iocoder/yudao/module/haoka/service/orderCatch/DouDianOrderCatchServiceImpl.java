package cn.iocoder.yudao.module.haoka.service.orderCatch;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po.Message;
import cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.vo.OrderCatchRepVO;
import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.OrderSyncLogPageReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.OrderSyncLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.onsaleproduct.OnSaleProductDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.ordersynclog.OrderSyncLogDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.onsaleproduct.OnSaleProductMapper;
import cn.iocoder.yudao.module.haoka.dal.mysql.orders.OrdersMapper;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.ordersynclog.OrderSyncLogService;
import cn.iocoder.yudao.module.haoka.service.ordersynclog.OrderSyncLogServiceImpl;
import cn.iocoder.yudao.module.haoka.utils.GroupListUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.doudian.open.api.order_batchDecrypt.OrderBatchDecryptRequest;
import com.doudian.open.api.order_batchDecrypt.OrderBatchDecryptResponse;
import com.doudian.open.api.order_batchDecrypt.data.DecryptInfosItem;
import com.doudian.open.api.order_batchDecrypt.data.OrderBatchDecryptData;
import com.doudian.open.api.order_batchDecrypt.param.CipherInfosItem;
import com.doudian.open.api.order_batchDecrypt.param.OrderBatchDecryptParam;
import com.doudian.open.api.order_orderDetail.OrderOrderDetailRequest;
import com.doudian.open.api.order_orderDetail.OrderOrderDetailResponse;
import com.doudian.open.api.order_orderDetail.data.OrderOrderDetailData;
import com.doudian.open.api.order_orderDetail.data.ShopOrderDetail;
import com.doudian.open.api.order_orderDetail.param.OrderOrderDetailParam;
import com.doudian.open.api.order_searchList.OrderSearchListRequest;
import com.doudian.open.api.order_searchList.OrderSearchListResponse;
import com.doudian.open.api.order_searchList.data.*;
import com.doudian.open.api.order_searchList.param.OrderSearchListParam;
import com.doudian.open.api.token_refresh.TokenRefreshRequest;
import com.doudian.open.api.token_refresh.TokenRefreshResponse;
import com.doudian.open.api.token_refresh.param.TokenRefreshParam;
import com.doudian.open.core.AccessToken;
import com.doudian.open.core.AccessTokenBuilder;
import com.doudian.open.core.GlobalConfig;
import com.doudian.open.gson.Gson;
import com.doudian.open.gson.JsonSyntaxException;
import com.doudian.open.msg.refund_RefundAgreed.param.RefundRefundAgreedParam;
import com.doudian.open.msg.refund_RefundCreated.param.RefundRefundCreatedParam;
import com.doudian.open.msg.refund_ReturnApplyAgreed.param.RefundReturnApplyAgreedParam;
import com.doudian.open.msg.trade_TradeCanceled.param.TradeTradeCanceledParam;
import com.doudian.open.msg.trade_TradePaid.param.TradeTradePaidParam;
import com.doudian.open.msg.trade_TradePending.param.TradeTradePendingParam;
import com.doudian.open.utils.JsonUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@Validated
@Slf4j
public class DouDianOrderCatchServiceImpl implements OrderCatchService {


    private static final String SYNC_APP_KEY = "7381306825771091495"; // initAppKey
    private static final String SYNC_APP_SECRET = "09c06553-b77c-4712-aed9-84cbfe16ca13"; // initAppSecret
    private static final String SYNC_TYPE = "2"; // 同步类型 抖店
    private static final Long SYNC_SHOP_ID = 20811777L; // 抖店店铺id

    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private OnSaleProductMapper onSaleProductMapper;
    @Resource
    private OnSaleProductService onSaleProductService;
    @Resource
    private OrderSyncLogService orderSyncLogService;

    @Override
    public void syncOrder(AccessToken accessToken, long createTimeStart, long createTimeEnd) {
        // 分页查询订单
        List<ShopOrderListItem> allOrders = fetchOrders(accessToken, createTimeStart, createTimeEnd);
        // 将获取的订单插入到数据库
        insertOrdersToDatabase(allOrders);
    }

    /**
     * 抖音消息推送订单，抓取/更新 订单
     *
     * @param catchRepVO
     */
    @Override
    public void catchOrders(List<Message> catchRepVO) {
        // 插入日志
        log.info("抖音消息推送订单，抓取/更新 订单");
        log.error("抖音订单推送:{}", JsonUtil.toJson(catchRepVO));
        try {
            Gson gson = new Gson();
            for (Message message : catchRepVO) {
                String tag = message.getTag();
                String msgId = message.getMsgId();
                Object data = message.getData();
                // 插入日志
                if ("200".equals(tag)) {
//                    200 doudian_refund_RefundCreated
                    // 买家发起售后申请消息
                    RefundRefundCreatedParam refundRefundCreatedParam = gson.fromJson(message.getData() + "", RefundRefundCreatedParam.class);
                } else if ("201".equals(tag)) {
//                    201 doudian_refund_RefundAgreed
                    // 同意退款消息
                    RefundRefundAgreedParam refundRefundAgreedParam = gson.fromJson(message.getData() + "", RefundRefundAgreedParam.class);
                } else if ("202".equals(tag)) {
//                    202 doudian_refund_ReturnApplyAgreed
                    // 同意退货申请消息
                    RefundReturnApplyAgreedParam refundReturnApplyAgreedParam = gson.fromJson(message.getData() + "", RefundReturnApplyAgreedParam.class);
                } else if ("101".equals(tag)) {
//                    101 doudian_trade_TradePaid
                    // 订单支付/确认消息 抓取订单
                    TradeTradePaidParam tradeTradePaidParam = gson.fromJson(message.getData() + "", TradeTradePaidParam.class);
                    // 订单id
                    Long pId = tradeTradePaidParam.getPId();
                    //                根据订单id查询订单详情
                    OrderOrderDetailData orderDetail = orderDetail(String.valueOf(pId));
                    ShopOrderDetail order = orderDetail.getShopOrderDetail();
                    // 所有的订单数据
                    List<com.doudian.open.api.order_orderDetail.data.SkuOrderListItem> skuOrderList = order.getSkuOrderList();
                    // 店铺信息
                    Long shopId = order.getShopId();
                    String shopName = order.getShopName();
                    // 物流信息
                    List<com.doudian.open.api.order_orderDetail.data.LogisticsInfoItem> logisticsInfo = order.getLogisticsInfo();
                    /**
                     *  需判断订单是否存在
                     * 1.不存在 --- 新增
                     * 2.存在 --- 更新
                     *    2.1 需更新的数据： 订单状态 退款状态
                     */
                    // 所有在售商品
                    List<OnSaleProductDO> onSaleProductDOS = onSaleProductMapper.selectList(new LambdaQueryWrapperX<OnSaleProductDO>().eq(OnSaleProductDO::getDeleted, 0)
                            .eq(OnSaleProductDO::getOnSale, true));

                    // 所有在售商品sku
                    List<String> skuList = onSaleProductDOS.stream().map(OnSaleProductDO::getSku).toList();
                    // 买家备注
                    String buyerWords = order.getBuyerWords();
                    // 收件人电话
                    //            String postTel = order.getPostTel();
                    String encryptPostTel = order.getEncryptPostTel();
                    // 收件人姓名
                    //            String postReceiver = order.getPostReceiver();
                    String encryptPostReceiver = order.getEncryptPostReceiver();
                    // 收件人地址
                    com.doudian.open.api.order_orderDetail.data.PostAddr postAddr = order.getPostAddr();
                    // 省
                    com.doudian.open.api.order_orderDetail.data.Province province = postAddr.getProvince();
                    // 市
                    com.doudian.open.api.order_orderDetail.data.City city = postAddr.getCity();
                    // 区
                    com.doudian.open.api.order_orderDetail.data.Town town = postAddr.getTown();
                    // 街道/镇
                    com.doudian.open.api.order_orderDetail.data.Street street = postAddr.getStreet();
                    //            String detail = postAddr.getDetail();
                    String encryptDetail = postAddr.getEncryptDetail();
                    //用户信息
                    com.doudian.open.api.order_orderDetail.data.UserIdInfo userIdInfo = order.getUserIdInfo();
                    //            String idCardNo = userIdInfo.getIdCardNo();
                    String encryptIdCardNo = userIdInfo.getEncryptIdCardNo();
                    //            String idCardName = userIdInfo.getIdCardName();
                    String encryptIdCardName = userIdInfo.getEncryptIdCardName();
                    List<OrdersDO> orderList = new ArrayList<>();
                    List<OrdersDO> orderListAll = new ArrayList<>();
                    for (com.doudian.open.api.order_orderDetail.data.SkuOrderListItem skuOrderListItem : skuOrderList) {
                        String orderId = skuOrderListItem.getOrderId();
                        OrdersDO ordersDO = new OrdersDO();
                        // 售后信息
                        com.doudian.open.api.order_orderDetail.data.AfterSaleInfo afterSaleInfo = skuOrderListItem.getAfterSaleInfo();
                        // 售后状态 0-售后初始化， 6-售后申请， 7-售后退货中， 27-拒绝售后申请， 12-售后成功， 28-售后失败， 11-售后已发货， 29-退货后拒绝退款， 13-售后换货商家发货， 14-售后换货用户收货， 51-取消成功， 53-逆向交易完成
                        Long afterSaleStatus = afterSaleInfo.getAfterSaleStatus();
                        //                    1-待退款；3-退款成功； 4-退款失败；当买家发起售后后又主动取消售后，此时after_sale_status=28并且refund_status=1的状态不变，不会流转至4状态；
                        Long refundStatus = afterSaleInfo.getRefundStatus();
                        // 商品sku 判断是否抓单
                        String code = skuOrderListItem.getCode();
                        if (skuList.contains(code)) {
                            for (OnSaleProductDO onSaleProductDO : onSaleProductDOS) {
                                if (onSaleProductDO.getSku().equals(code)) {
                                    // 注入产品生产方式 记录初始产品+接口相关信息
                                    OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(onSaleProductDO.getId());
                                    ordersDO.setAutoType(onSaleProductPreOrder.getParentProduct().getAutoType());
                                    ordersDO.setOnSaleProductId(onSaleProductPreOrder.getId());
                                    ordersDO.setProductId(onSaleProductPreOrder.getParentProduct().getId());
                                    ordersDO.setSuperiorProductConfigId(onSaleProductPreOrder.getSuperiorProductConfigRespVO().getId());
                                    ordersDO.setSuperiorApiId(onSaleProductPreOrder.getSuperiorApiRespVO().getId());
                                }
                            }
                            // 在售商品
                            ordersDO.setSupplierProductSku(code);
                            Long orderStatus = skuOrderListItem.getOrderStatus();
                            //            1 待确认/待支付-订单创建完毕;105-已支付; 2-备货中； 101-部分发货; 3-已发货（全部发货）;4- 已取消;5 已完成（已收货）;
                            Long HaokaOrderStatus;// 号卡订单状态
                            Long HaokaOrderRefundStatus;// 号卡订单退款状态
                            //                 解析订单状态
                            if (orderStatus == 105L) {
                                HaokaOrderStatus = 100L;
                                ordersDO.setStatus(HaokaOrderStatus);
                            } else if (orderStatus == 101L || orderStatus == 3L) {
                                HaokaOrderStatus = 500L;
                                ordersDO.setStatus(HaokaOrderStatus);
                            } else {
                                // 更新订单退款状态 订单状态不变
                            }
                            ordersDO.setStatusName(skuOrderListItem.getOrderStatusDesc());
                            // 解析售后状态
                            if (0L == afterSaleStatus) {
                                // 未进入售后
                                HaokaOrderRefundStatus = 800L;
                            } else if (afterSaleStatus == 28L || refundStatus == 1L) {
                                // 未进入售后
                                HaokaOrderRefundStatus = 800L;
                            } else if (refundStatus == 3L) {
                                // 进入售后
                                HaokaOrderRefundStatus = 300L;
                            } else {
                                // 进入售后
                                HaokaOrderRefundStatus = 200L;
                            }
                            ordersDO.setRefundStatus(String.valueOf(HaokaOrderRefundStatus));
                            // 获取计划手机号
                            for (com.doudian.open.api.order_orderDetail.data.LogisticsInfoItem logisticsInfoItem : logisticsInfo) {
                                for (com.doudian.open.api.order_orderDetail.data.ProductInfoItem productInfoItem : logisticsInfoItem.getProductInfo()) {
                                    String skuOrderId = productInfoItem.getSkuOrderId();
                                    if (skuOrderId.equals(orderId)) {
                                        String productName = productInfoItem.getProductName();
                                        ordersDO.setSupplierProductName(productName);
                                        List<com.doudian.open.api.order_orderDetail.data.SkuSpecsItem> skuSpecs = productInfoItem.getSkuSpecs();
                                        for (com.doudian.open.api.order_orderDetail.data.SkuSpecsItem skuSpec : skuSpecs) {
                                            String name = skuSpec.getName();
                                            String planMobile = getPlanMobile(name);
                                            if (planMobile != null) {
                                                ordersDO.setPlanMobile(planMobile);
                                            }
                                        }
                                    }
                                }
                            }
                            // 查询订单是否存在 不存在则新增，存在则更新
                            List<OrdersDO> ordersDOS = ordersMapper.selectList(new QueryWrapper<OrdersDO>().eq("real_source_id", orderId).eq("deleted", 0));
                            if (CollectionUtil.isNotEmpty(ordersDOS)) {
                                // 更新订单
                                OrdersDO ordersDO1 = ordersDOS.get(0);
                                ordersDO1.setRefundStatus(String.valueOf(HaokaOrderRefundStatus));
                                ordersMapper.updateById(ordersDO1);
                            } else {
                                // 新增订单
                                ordersDO.setShopId(String.valueOf(shopId));
                                ordersDO.setShopName(shopName);
                                ordersDO.setRoomId(skuOrderListItem.getRoomIdStr());
                                // 真实订单
                                ordersDO.setRealSourceId(orderId);
                                ordersDO.setSourceId(orderId);
                                // 买家备注
                                ordersDO.setBuyerMemo(buyerWords);
                                //证件信息
                                //            ordersDO.setIdCardNum(idCardNo);
                                ordersDO.setEncryptIdCardNum(encryptIdCardNo);
                                //            ordersDO.setIdCardName(idCardName);
                                ordersDO.setEncryptIdCardName(encryptIdCardName);
                                // 收件人信息
                                //            ordersDO.setAddressMobile(postTel);
                                ordersDO.setEncryptAddressMobile(encryptPostTel);
                                //            ordersDO.setAddressName(postReceiver);
                                ordersDO.setEncryptAddressName(encryptPostReceiver);
                                //            收件人地址 省
                                ordersDO.setAddressProvince(province.getName());
                                ordersDO.setAddressProvinceCode(province.getId());
                                //            市
                                ordersDO.setAddressCity(city.getName());
                                ordersDO.setAddressCityCode(city.getId());
                                //            区
                                ordersDO.setAddressDistrict(town.getName());
                                ordersDO.setAddressDistrictCode(town.getId());
                                //            街道/镇
                                ordersDO.setTown(street.getName());
                                // 详细地址
                                //            ordersDO.setAddress(detail);
                                ordersDO.setEncryptAddress(encryptDetail);
                                orderList.add(ordersDO);
                            }

                        }
                    }
                    orderListAll.addAll(orderList);
                    ordersMapper.insertBatch(orderList);
                    // 执行解密，解密后更新数据库
                    for (List<OrdersDO> ordersDOS : GroupListUtil.groupList(orderListAll, 50)) {
                        batchDecryptOrderAndUpdate(ordersDOS);
                    }
                } else if ("106".equals(tag)) {
//                    106 doudian_trade_TradeCanceled
                    // 订单取消消息
                    TradeTradeCanceledParam tradeTradeCanceledParam = gson.fromJson(message.getData() + "", TradeTradeCanceledParam.class);
                } else if ("110".equals(tag)) {
//                    110 doudian_trade_TradePending
                    // 订单已支付待处理
                    TradeTradePendingParam tradeTradePendingParam = gson.fromJson(message.getData() + "", TradeTradePendingParam.class);
                    // 订单id
                    Long pId = tradeTradePendingParam.getPId();
                    //                根据订单id查询订单详情
                    OrderOrderDetailData orderDetail = orderDetail(String.valueOf(pId));
                    ShopOrderDetail order = orderDetail.getShopOrderDetail();
                    // 所有的订单数据
                    List<com.doudian.open.api.order_orderDetail.data.SkuOrderListItem> skuOrderList = order.getSkuOrderList();
                    // 店铺信息
                    Long shopId = order.getShopId();
                    String shopName = order.getShopName();
                    // 物流信息
                    List<com.doudian.open.api.order_orderDetail.data.LogisticsInfoItem> logisticsInfo = order.getLogisticsInfo();
                    /**
                     *  需判断订单是否存在
                     * 1.不存在 --- 新增
                     * 2.存在 --- 更新
                     *    2.1 需更新的数据： 订单状态 退款状态
                     */
                    // 所有在售商品
                    // List<OnSaleProductDO> onSaleProductDOS = onSaleProductMapper.selectList(new QueryWrapper<OnSaleProductDO>().eq("deleted", 0).eq("onSale", true));
                    List<OnSaleProductDO> onSaleProductDOS = onSaleProductMapper.selectList(new LambdaQueryWrapperX<OnSaleProductDO>().eq(OnSaleProductDO::getDeleted, 0)
                            .eq(OnSaleProductDO::getOnSale, true));

                    // 所有在售商品sku
                    List<String> skuList = onSaleProductDOS.stream().map(OnSaleProductDO::getSku).toList();
                    // 买家备注
                    String buyerWords = order.getBuyerWords();
                    // 收件人电话
                    //            String postTel = order.getPostTel();
                    String encryptPostTel = order.getEncryptPostTel();
                    // 收件人姓名
                    //            String postReceiver = order.getPostReceiver();
                    String encryptPostReceiver = order.getEncryptPostReceiver();
                    // 收件人地址
                    com.doudian.open.api.order_orderDetail.data.PostAddr postAddr = order.getPostAddr();
                    // 省
                    com.doudian.open.api.order_orderDetail.data.Province province = postAddr.getProvince();
                    // 市
                    com.doudian.open.api.order_orderDetail.data.City city = postAddr.getCity();
                    // 区
                    com.doudian.open.api.order_orderDetail.data.Town town = postAddr.getTown();
                    // 街道/镇
                    com.doudian.open.api.order_orderDetail.data.Street street = postAddr.getStreet();
                    //            String detail = postAddr.getDetail();
                    String encryptDetail = postAddr.getEncryptDetail();
                    //用户信息
                    com.doudian.open.api.order_orderDetail.data.UserIdInfo userIdInfo = order.getUserIdInfo();
                    //            String idCardNo = userIdInfo.getIdCardNo();
                    String encryptIdCardNo = userIdInfo.getEncryptIdCardNo();
                    //            String idCardName = userIdInfo.getIdCardName();
                    String encryptIdCardName = userIdInfo.getEncryptIdCardName();
                    List<OrdersDO> orderList = new ArrayList<>();
                    List<OrdersDO> orderListAll = new ArrayList<>();
                    for (com.doudian.open.api.order_orderDetail.data.SkuOrderListItem skuOrderListItem : skuOrderList) {
                        String orderId = skuOrderListItem.getOrderId();
                        OrdersDO ordersDO = new OrdersDO();
                        // 售后信息
                        com.doudian.open.api.order_orderDetail.data.AfterSaleInfo afterSaleInfo = skuOrderListItem.getAfterSaleInfo();
                        // 售后状态 0-售后初始化， 6-售后申请， 7-售后退货中， 27-拒绝售后申请， 12-售后成功， 28-售后失败， 11-售后已发货， 29-退货后拒绝退款， 13-售后换货商家发货， 14-售后换货用户收货， 51-取消成功， 53-逆向交易完成
                        Long afterSaleStatus = afterSaleInfo.getAfterSaleStatus();
                        //                    1-待退款；3-退款成功； 4-退款失败；当买家发起售后后又主动取消售后，此时after_sale_status=28并且refund_status=1的状态不变，不会流转至4状态；
                        Long refundStatus = afterSaleInfo.getRefundStatus();
                        // 商品sku 判断是否抓单
                        String code = skuOrderListItem.getCode();
                        if (skuList.contains(code)) {
                            for (OnSaleProductDO onSaleProductDO : onSaleProductDOS) {
                                if (onSaleProductDO.getSku().equals(code)) {
                                    // 注入产品生产方式 记录初始产品+接口相关信息
                                    OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(onSaleProductDO.getId());
                                    ordersDO.setAutoType(onSaleProductPreOrder.getParentProduct().getAutoType());
                                    ordersDO.setOnSaleProductId(onSaleProductPreOrder.getId());
                                    ordersDO.setProductId(onSaleProductPreOrder.getParentProduct().getId());
                                    ordersDO.setSuperiorProductConfigId(onSaleProductPreOrder.getSuperiorProductConfigRespVO().getId());
                                    ordersDO.setSuperiorApiId(onSaleProductPreOrder.getSuperiorApiRespVO().getId());
                                }
                            }
                            // 在售商品
                            ordersDO.setSupplierProductSku(code);
                            Long orderStatus = skuOrderListItem.getOrderStatus();
                            //            1 待确认/待支付-订单创建完毕;105-已支付; 2-备货中； 101-部分发货; 3-已发货（全部发货）;4- 已取消;5 已完成（已收货）;
                            Long HaokaOrderStatus;// 号卡订单状态
                            Long HaokaOrderRefundStatus;// 号卡订单退款状态
                            //                 解析订单状态
                            if (orderStatus == 105L) {
                                HaokaOrderStatus = 100L;
                                ordersDO.setStatus(HaokaOrderStatus);
                            } else if (orderStatus == 101L || orderStatus == 3L) {
                                HaokaOrderStatus = 500L;
                                ordersDO.setStatus(HaokaOrderStatus);
                            } else {
                                // 更新订单退款状态 订单状态不变
                            }
                            ordersDO.setStatusName(skuOrderListItem.getOrderStatusDesc());
                            // 解析售后状态
                            if (0L == afterSaleStatus) {
                                // 未进入售后
                                HaokaOrderRefundStatus = 800L;
                            } else if (afterSaleStatus == 28L || refundStatus == 1L) {
                                // 未进入售后
                                HaokaOrderRefundStatus = 800L;
                            } else if (refundStatus == 3L) {
                                // 进入售后
                                HaokaOrderRefundStatus = 300L;
                            } else {
                                // 进入售后
                                HaokaOrderRefundStatus = 200L;
                            }
                            ordersDO.setRefundStatus(String.valueOf(HaokaOrderRefundStatus));
                            // 获取计划手机号
                            for (com.doudian.open.api.order_orderDetail.data.LogisticsInfoItem logisticsInfoItem : logisticsInfo) {
                                for (com.doudian.open.api.order_orderDetail.data.ProductInfoItem productInfoItem : logisticsInfoItem.getProductInfo()) {
                                    String skuOrderId = productInfoItem.getSkuOrderId();
                                    if (skuOrderId.equals(orderId)) {
                                        String productName = productInfoItem.getProductName();
                                        ordersDO.setSupplierProductName(productName);
                                        List<com.doudian.open.api.order_orderDetail.data.SkuSpecsItem> skuSpecs = productInfoItem.getSkuSpecs();
                                        for (com.doudian.open.api.order_orderDetail.data.SkuSpecsItem skuSpec : skuSpecs) {
                                            String name = skuSpec.getName();
                                            String planMobile = getPlanMobile(name);
                                            if (planMobile != null) {
                                                ordersDO.setPlanMobile(planMobile);
                                            }
                                        }
                                    }
                                }
                            }
                            // 查询订单是否存在 不存在则新增，存在则更新
                            List<OrdersDO> ordersDOS = ordersMapper.selectList(new QueryWrapper<OrdersDO>().eq("real_source_id", orderId).eq("deleted", 0));
                            if (CollectionUtil.isNotEmpty(ordersDOS)) {
                                // 更新订单
                                OrdersDO ordersDO1 = ordersDOS.get(0);
                                ordersDO1.setRefundStatus(String.valueOf(HaokaOrderRefundStatus));
                                ordersMapper.updateById(ordersDO1);
                            } else {
                                // 新增订单
                                ordersDO.setShopId(String.valueOf(shopId));
                                ordersDO.setShopName(shopName);
                                ordersDO.setRoomId(skuOrderListItem.getRoomIdStr());
                                // 真实订单
                                ordersDO.setRealSourceId(orderId);
                                ordersDO.setSourceId(orderId);
                                // 买家备注
                                ordersDO.setBuyerMemo(buyerWords);
                                //证件信息
                                //            ordersDO.setIdCardNum(idCardNo);
                                ordersDO.setEncryptIdCardNum(encryptIdCardNo);
                                //            ordersDO.setIdCardName(idCardName);
                                ordersDO.setEncryptIdCardName(encryptIdCardName);
                                // 收件人信息
                                //            ordersDO.setAddressMobile(postTel);
                                ordersDO.setEncryptAddressMobile(encryptPostTel);
                                //            ordersDO.setAddressName(postReceiver);
                                ordersDO.setEncryptAddressName(encryptPostReceiver);
                                //            收件人地址 省
                                ordersDO.setAddressProvince(province.getName());
                                ordersDO.setAddressProvinceCode(province.getId());
                                //            市
                                ordersDO.setAddressCity(city.getName());
                                ordersDO.setAddressCityCode(city.getId());
                                //            区
                                ordersDO.setAddressDistrict(town.getName());
                                ordersDO.setAddressDistrictCode(town.getId());
                                //            街道/镇
                                ordersDO.setTown(street.getName());
                                // 详细地址
                                //            ordersDO.setAddress(detail);
                                ordersDO.setEncryptAddress(encryptDetail);
                                orderList.add(ordersDO);
                            }

                        }
                    }
                    orderListAll.addAll(orderList);
                    ordersMapper.insertBatch(orderList);
                    // 执行解密，解密后更新数据库
                    for (List<OrdersDO> ordersDOS : GroupListUtil.groupList(orderListAll, 50)) {
                        batchDecryptOrderAndUpdate(ordersDOS);
                    }
                } else {
                    // 未接入的消息类型
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            log.error("订单解析执行报错，错误原因：{}", e);
        }

    }


    /**
     * 将订单数据插入到数据库
     *
     * @param orders 订单数据
     */
    private void insertOrdersToDatabase(List<ShopOrderListItem> orders) {
        // 所有在售商品
        List<OnSaleProductDO> onSaleProductDOS = onSaleProductMapper
                .selectList(new LambdaQueryWrapperX<OnSaleProductDO>()
                        .eq(OnSaleProductDO::getDeleted, 0)
                        .eq(OnSaleProductDO::getOnSale, true));
        // 所有在售商品sku
        List<String> skuList = onSaleProductDOS.stream().map(OnSaleProductDO::getSku).toList();
        //数据分片处理  分片理由 每次最多徐解密50条数据，一条订单解密5个数据，10个订单解密50条
        List<OrdersDO> orderListAll = new ArrayList<>();
        List<List<ShopOrderListItem>> orderGroupList = GroupListUtil.groupList(orders, 10);
//        orderGroupList 的 size 最大为10
        for (List<ShopOrderListItem> orderListItems : orderGroupList) {
            List<OrdersDO> orderList = new ArrayList<>();
            for (ShopOrderListItem order : orderListItems) {
                // 抖音订单id
//                String orderId = order.getOrderId();
                // 买家备注
                String buyerWords = order.getBuyerWords();
                // 店铺id
                Long shopId = order.getShopId();
                // 店铺名称
                String shopName = order.getShopName();
                // 收件人电话
//            String postTel = order.getPostTel();
                String encryptPostTel = order.getEncryptPostTel();
                // 收件人姓名
//            String postReceiver = order.getPostReceiver();
                String encryptPostReceiver = order.getEncryptPostReceiver();
                // 收件人地址
                PostAddr postAddr = order.getPostAddr();
                // 省
                Province province = postAddr.getProvince();
                // 市
                City city = postAddr.getCity();
                // 区
                Town town = postAddr.getTown();
                // 街道/镇
                Street street = postAddr.getStreet();
//            String detail = postAddr.getDetail();
                String encryptDetail = postAddr.getEncryptDetail();
                //用户信息
                UserIdInfo userIdInfo = order.getUserIdInfo();
//            String idCardNo = userIdInfo.getIdCardNo();
                String encryptIdCardNo = userIdInfo.getEncryptIdCardNo();
//            String idCardName = userIdInfo.getIdCardName();
                String encryptIdCardName = userIdInfo.getEncryptIdCardName();
                // 商品信息
                List<SkuOrderListItem> skuOrderList = order.getSkuOrderList();
                List<LogisticsInfoItem> logisticsInfo = order.getLogisticsInfo();

                for (SkuOrderListItem skuOrderListItem : skuOrderList) {
                    String orderId = skuOrderListItem.getOrderId();
                    OrdersDO ordersDO = new OrdersDO();
                    // 售后信息
                    AfterSaleInfo afterSaleInfo = skuOrderListItem.getAfterSaleInfo();
                    // 售后状态 0-售后初始化， 6-售后申请， 7-售后退货中， 27-拒绝售后申请， 12-售后成功， 28-售后失败， 11-售后已发货， 29-退货后拒绝退款， 13-售后换货商家发货， 14-售后换货用户收货， 51-取消成功， 53-逆向交易完成
                    Long afterSaleStatus = afterSaleInfo.getAfterSaleStatus();
//                    1-待退款；3-退款成功； 4-退款失败；当买家发起售后后又主动取消售后，此时after_sale_status=28并且refund_status=1的状态不变，不会流转至4状态；
                    Long refundStatus = afterSaleInfo.getRefundStatus();
                    // 商品sku 判断是否抓单
                    String code = skuOrderListItem.getCode();
                    if (skuList.contains(code)) {
                        for (OnSaleProductDO onSaleProductDO : onSaleProductDOS) {
                            if (onSaleProductDO.getSku().equals(code)) {
                                // 注入产品生产方式 记录初始产品+接口相关信息
                                OnSaleProductPreOrderRespVO onSaleProductPreOrder = onSaleProductService.getOnSaleProductPreOrder(onSaleProductDO.getId());
                                ordersDO.setAutoType(onSaleProductPreOrder.getParentProduct().getAutoType());
                                ordersDO.setOnSaleProductId(onSaleProductPreOrder.getId());
                                ordersDO.setProductId(onSaleProductPreOrder.getParentProduct().getId());
                                ordersDO.setSuperiorProductConfigId(onSaleProductPreOrder.getSuperiorProductConfigRespVO().getId());
                                ordersDO.setSuperiorApiId(onSaleProductPreOrder.getSuperiorApiRespVO().getId());
                            }
                        }
                        // 在售商品
                        ordersDO.setSupplierProductSku(code);
                        Long orderStatus = skuOrderListItem.getOrderStatus();
                        //            1 待确认/待支付-订单创建完毕;105-已支付; 2-备货中； 101-部分发货; 3-已发货（全部发货）;4- 已取消;5 已完成（已收货）;
                        Long HaokaOrderStatus;// 号卡订单状态
                        Long HaokaOrderRefundStatus;// 号卡订单退款状态
//                 解析订单状态
                        if (orderStatus == 105L) {
                            HaokaOrderStatus = 100L;
                            ordersDO.setStatus(HaokaOrderStatus);
                        } else if (orderStatus == 101L || orderStatus == 3L) {
                            HaokaOrderStatus = 500L;
                            ordersDO.setStatus(HaokaOrderStatus);
                        } else {
                            // 更新订单退款状态 订单状态不变
                        }
                        // 解析售后状态
                        if (0L == afterSaleStatus) {
                            // 未进入售后
                            HaokaOrderRefundStatus = 800L;
                        } else if (afterSaleStatus == 28L || refundStatus == 1L) {
                            // 未进入售后
                            HaokaOrderRefundStatus = 800L;
                        } else if (refundStatus == 3L) {
                            // 进入售后
                            HaokaOrderRefundStatus = 300L;
                        } else {
                            // 进入售后
                            HaokaOrderRefundStatus = 200L;
                        }
                        ordersDO.setRefundStatus(String.valueOf(HaokaOrderRefundStatus));
                        ordersDO.setStatusName(skuOrderListItem.getOrderStatusDesc());
                        // 获取计划手机号
                        for (LogisticsInfoItem logisticsInfoItem : logisticsInfo) {
                            for (ProductInfoItem productInfoItem : logisticsInfoItem.getProductInfo()) {
                                String skuOrderId = productInfoItem.getSkuOrderId();
                                if (skuOrderId.equals(orderId)) {
                                    String productName = productInfoItem.getProductName();
                                    ordersDO.setSupplierProductName(productName);
                                    List<SkuSpecsItem> skuSpecs = productInfoItem.getSkuSpecs();
                                    for (SkuSpecsItem skuSpec : skuSpecs) {
                                        String name = skuSpec.getName();
                                        String planMobile = getPlanMobile(name);
                                        if (planMobile != null) {
                                            ordersDO.setPlanMobile(planMobile);
                                        }
                                    }
                                }
                            }
                        }
                        // 查询订单是否存在 不存在则新增，存在则更新
                        List<OrdersDO> ordersDOS = ordersMapper.selectList(new QueryWrapper<OrdersDO>().eq("real_source_id", orderId).eq("deleted", 0));
                        if (CollectionUtil.isNotEmpty(ordersDOS)) {
                            // 更新订单
                            OrdersDO ordersDO1 = ordersDOS.get(0);
                            ordersDO1.setRefundStatus(String.valueOf(HaokaOrderRefundStatus));
                            ordersMapper.updateById(ordersDO1);
                        } else {
                            // 新增订单
                            ordersDO.setShopId(String.valueOf(shopId));
                            ordersDO.setShopName(shopName);
                            // 真实订单
                            ordersDO.setRealSourceId(orderId);
                            ordersDO.setSourceId(orderId);
                            // 买家备注
                            ordersDO.setBuyerMemo(buyerWords);
                            //证件信息
                            //            ordersDO.setIdCardNum(idCardNo);
                            ordersDO.setEncryptIdCardNum(encryptIdCardNo);
                            //            ordersDO.setIdCardName(idCardName);
                            ordersDO.setEncryptIdCardName(encryptIdCardName);
                            // 收件人信息
                            //            ordersDO.setAddressMobile(postTel);
                            ordersDO.setEncryptAddressMobile(encryptPostTel);
                            //            ordersDO.setAddressName(postReceiver);
                            ordersDO.setEncryptAddressName(encryptPostReceiver);
                            //            收件人地址 省
                            ordersDO.setAddressProvince(province.getName());
                            ordersDO.setAddressProvinceCode(province.getId());
                            //            市
                            ordersDO.setAddressCity(city.getName());
                            ordersDO.setAddressCityCode(city.getId());
                            //            区
                            ordersDO.setAddressDistrict(town.getName());
                            ordersDO.setAddressDistrictCode(town.getId());
                            //            街道/镇
                            ordersDO.setTown(street.getName());
                            // 详细地址
                            //            ordersDO.setAddress(detail);
                            ordersDO.setEncryptAddress(encryptDetail);
                            orderList.add(ordersDO);
                        }

                    }
                }
            }
            orderListAll.addAll(orderList);
            ordersMapper.insertBatch(orderList);
        }
        // 执行解密，解密后更新数据库
        for (List<OrdersDO> ordersDOS : GroupListUtil.groupList(orderListAll, 50)) {
            batchDecryptOrderAndUpdate(ordersDOS);
        }
    }

    private CipherInfosItem createCipherItem(String cipherText, String authId) {
        CipherInfosItem item = new CipherInfosItem();
        item.setCipherText(cipherText);
        item.setAuthId(authId);
        return item;
    }

    private void updateOrderFields(OrdersDO order, String cipherText, String decryptText) {
        // 检查并更新每个加密字段
        if (cipherText.equals(order.getEncryptAddress())) {
            order.setEncryptAddress(decryptText); // 更新为解密后的值
        } else if (cipherText.equals(order.getEncryptIdCardName())) {
            order.setEncryptIdCardName(decryptText);
        } else if (cipherText.equals(order.getEncryptAddressName())) {
            order.setEncryptAddressName(decryptText);
        } else if (cipherText.equals(order.getEncryptIdCardNum())) {
            order.setEncryptIdCardNum(decryptText);
        } else if (cipherText.equals(order.getEncryptAddressMobile())) {
            order.setEncryptAddressMobile(decryptText);
        }
    }

    private void batchDecryptOrderAndUpdate(List<OrdersDO> orderList) {
        List<CipherInfosItem> cipherInfos = new ArrayList<>();
        for (OrdersDO ordersDO : orderList) {
            // 构建 CipherInfosItem 列表
            cipherInfos.add(createCipherItem(ordersDO.getEncryptAddress(), ordersDO.getRealSourceId()));
            cipherInfos.add(createCipherItem(ordersDO.getEncryptIdCardName(), ordersDO.getRealSourceId()));
            cipherInfos.add(createCipherItem(ordersDO.getEncryptAddressName(), ordersDO.getRealSourceId()));
            cipherInfos.add(createCipherItem(ordersDO.getEncryptIdCardNum(), ordersDO.getRealSourceId()));
            cipherInfos.add(createCipherItem(ordersDO.getEncryptAddressMobile(), ordersDO.getRealSourceId()));

        }
        List<DecryptInfosItem> objects = batchDecrypt(cipherInfos);
        for (DecryptInfosItem object : objects) {
            String authId = object.getAuthId();
            String decryptText = object.getDecryptText();
            String cipherText = object.getCipherText();

            for (OrdersDO ordersDO : orderList) {
                if (ordersDO.getRealSourceId().equals(authId)) {
                    // 将解密后的字段替换到 order 中
                    updateOrderFields(ordersDO, cipherText, decryptText);
                }
            }
        }
        ordersMapper.updateBatch(orderList);
    }

    /**
     * 使用正则表达式获取手机号
     *
     * @param skuName
     * @return
     */
    private String getPlanMobile(String skuName) {
        // 去除空格
        String noSpace = StringUtils.deleteWhitespace(skuName);
        String pattern = "(?<=\\/)\\d{11}";
        Pattern compile = Pattern.compile(pattern);
        Matcher matcher = compile.matcher(noSpace);
        if (matcher.find()) {
//            找到匹配手机号
            return matcher.group(1);
        } else {
            return null;
        }
    }


    /**
     * 分页查询订单
     *
     * @param accessToken     访问令牌
     * @param createTimeStart 创建时间起始
     * @param createTimeEnd   创建时间结束
     * @return 所有订单数据
     */
    private List<ShopOrderListItem> fetchOrders(AccessToken accessToken, long createTimeStart, long createTimeEnd) {
        OrderSearchListRequest request = new OrderSearchListRequest();
        OrderSearchListParam param = request.getParam();
//        param.setProduct("3473196049974326153");
//        param.setBType(2L);
        param.setAfterSaleStatusDesc("refund_success");
//        param.setTrackingNo("435435");
//        param.setPresellType(0L);
//        param.setOrderType(1L);
        param.setCreateTimeStart(createTimeStart);
        param.setCreateTimeEnd(createTimeEnd);
//        param.setAbnormalOrder(1L);
//        param.setTradeType(1L);
//        param.setUpdateTimeStart(1617355413L);
//        param.setUpdateTimeEnd(1617355413L);
        param.setSize(100L);
        param.setPage(0L);
        param.setOrderBy("create_time");
        param.setOrderAsc(false);
//        param.setFulfilStatus("no_accept");

        List<ShopOrderListItem> allOrders = new ArrayList<>();

        while (true) {
            try {
                OrderSearchListResponse response = request.execute(accessToken);
                OrderSearchListData data = response.getData();
                List<ShopOrderListItem> shopOrderList = data.getShopOrderList();
                Long total = data.getTotal();
                Long size = data.getSize();
                Long currentPage = data.getPage();
                allOrders.addAll(shopOrderList);

                if (currentPage * size >= total) {
                    break;
                }

                param.setPage(++currentPage);
            } catch (Exception e) {
//                do nothing
                break;
            }
        }
        return allOrders;
    }

    /**
     * 批量解密接口
     *
     * @param cipherInfos 待解密数据 一次性最多50条
     * @return
     */
    private List<DecryptInfosItem> batchDecrypt(List<CipherInfosItem> cipherInfos) {
        GlobalConfig.initAppKey(SYNC_APP_KEY);
        GlobalConfig.initAppSecret(SYNC_APP_SECRET);
//入参为code
        AccessToken accessToken = AccessTokenBuilder.build(SYNC_SHOP_ID);
        OrderBatchDecryptRequest request = new OrderBatchDecryptRequest();
        OrderBatchDecryptParam param = request.getParam();
        param.setCipherInfos(cipherInfos);
        OrderBatchDecryptResponse response = request.execute(accessToken);
        OrderBatchDecryptData data = response.getData();
        List<DecryptInfosItem> decryptInfos = data.getDecryptInfos();
        return decryptInfos;
    }


    public OrderOrderDetailData orderDetail(String shopOrderId) {
        GlobalConfig.initAppKey(SYNC_APP_KEY);
        GlobalConfig.initAppSecret(SYNC_APP_SECRET);
//入参为code
        AccessToken accessToken = AccessTokenBuilder.build(SYNC_SHOP_ID);
        OrderOrderDetailRequest request = new OrderOrderDetailRequest();
        OrderOrderDetailParam param = request.getParam();
        param.setShopOrderId(shopOrderId);
        OrderOrderDetailResponse response = request.execute(accessToken);
        return response.getData();
    }

    public void refreshToken() {
        //设置appKey和appSecret，全局设置一次
        GlobalConfig.initAppKey("7381306825771091495");
        GlobalConfig.initAppSecret("09c06553-b77c-4712-aed9-84cbfe16ca13");
//入参为code
        AccessToken accessToken = AccessTokenBuilder.build(20811777L);
        String refreshToken = accessToken.getRefreshToken();//16dde1a3-2d6f-4946-aef2-afbd29d2eb92是code
        TokenRefreshRequest request = new TokenRefreshRequest();
        TokenRefreshParam param = request.getParam();
        param.setRefreshToken(refreshToken);
        param.setGrantType("refresh_token");
        TokenRefreshResponse response = request.execute(accessToken);
        String refreshToken1 = response.getData().getRefreshToken();
        System.out.println(response);
    }


}
