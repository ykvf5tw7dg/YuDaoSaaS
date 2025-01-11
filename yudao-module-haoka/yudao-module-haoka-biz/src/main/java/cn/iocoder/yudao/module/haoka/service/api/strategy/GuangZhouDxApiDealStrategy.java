package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiGuangZhouDXService;
import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdOrderQueryRequestParam;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongArea;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaUtils;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapi.vo.SuperiorApiRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig.vo.SuperiorProductConfigRespVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorproductconfig.SuperiorProductConfigDO;
import cn.iocoder.yudao.module.haoka.service.api.*;
import cn.iocoder.yudao.module.haoka.service.api.models.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import cn.iocoder.yudao.module.haoka.service.superiorproductconfig.SuperiorProductConfigService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component(ApiFrom.GuangZhouDXApiDealStrategy)
public class GuangZhouDxApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiGuangZhouDXService apiGuangZhouDXService;

    @Resource
    private OnSaleProductService onSaleProductService;
    @Resource
    private SuperiorApiService superiorApiService;
    @Resource
    private SuperiorProductConfigService superiorProductConfigService;

    private LianTongArea getAddress(String code) {
        return LianTongAreaUtils.getArea(code);
    }

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) throws Exception {
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(param.getSuperiorApiId());
        final SuperiorProductConfigDO skuConfigVO =   superiorProductConfigService.getById(param.getSuperiorProductConfigId());
        if (skuConfigVO == null) {
            return ApiDealResp.failed("商品对接上游配置不存在");
        }

        Long haokaSuperiorApiId = superiorApi.getId();

        final GdOrderCreateRequestParam createParam = new GdOrderCreateRequestParam();

        createParam.setUserName(param.getIdCardName());
        createParam.setUserIDNumber(param.getIdCardNum());

        final GdOrderCreateRequestParam.OrderProduct orderProduct = new GdOrderCreateRequestParam.OrderProduct();
        createParam.setOrderProduct(orderProduct);

        final GdOrderCreateRequestParam.DeliveryInfo deliveryInfo = new GdOrderCreateRequestParam.DeliveryInfo();
        createParam.setDeliveryInfo(deliveryInfo);
        final LianTongArea receiveAddress = getAddress(param.getAddressDistrictCode());
        deliveryInfo.setProvince(receiveAddress.getProvinceName());
        deliveryInfo.setCity(receiveAddress.getCityName());
        deliveryInfo.setDistrict(receiveAddress.getDistrictName());
        deliveryInfo.setDetailedAddress(LianTongAreaUtils.format(param.getAddressDistrictCode()) + param.getAddress());
        deliveryInfo.setContactPhone(param.getAddressMobile());

        final GdOrderCreateRequestParam.LiftingInfo liftingInfo = new GdOrderCreateRequestParam.LiftingInfo();
        createParam.setLiftingInfo(liftingInfo);

        if (skuConfigVO != null && StringUtils.isNotEmpty(skuConfigVO.getConfig())) {
            String config = skuConfigVO.getConfig();
            JSONObject configs = JSON.parseObject(config);
            if (configs.containsKey("ApiPrefix_DeliveryProductproductType")
                    && configs.containsKey("ApiPrefix_DeliveryProductproductQuantity")
                    && configs.containsKey("ApiPrefix_DeliveryProductproductName")) {
                List<GdOrderCreateRequestParam.DeliveryInfo.DeliveryProduct> deliveryProduct = new ArrayList<>();
                GdOrderCreateRequestParam.DeliveryInfo.DeliveryProduct e = new GdOrderCreateRequestParam.DeliveryInfo.DeliveryProduct();
                e.setProductType(configs.getString("ApiPrefix_DeliveryProductproductType"));
                e.setProductQuantity(configs.getString("ApiPrefix_DeliveryProductproductQuantity"));
                e.setProductName(configs.getString("ApiPrefix_DeliveryProductproductName"));
                deliveryProduct.add(e);
                deliveryInfo.setDeliveryProduct(deliveryProduct);
            }
            orderProduct.setProductName(configs.getString("ApiPrefix_productName"));
            createParam.setInterfaceOrderAccount(configs.getString("ApiPrefix_interfaceOrderAccount"));
            createParam.setHandlingType(configs.getString("ApiPrefix_handlingType"));
            createParam.setBusinessType(configs.getString("ApiPrefix_businessType"));
            createParam.setAgentAccount(configs.getString("ApiPrefix_agentAccount"));
            liftingInfo.setLiftingStaffNumber(configs.getString("ApiPrefix_liftingStaffNumber"));
        }

        String supplierOrderId = apiGuangZhouDXService.createOrder(logVO, haokaSuperiorApiId,createParam);

        OrderApiCreateResp superApiResponse = new OrderApiCreateResp();
        if (StringUtils.isEmpty(supplierOrderId)){
            // return ApiDealResp.failed("广州电信同步订单接口：没有返回订单信息");
            superApiResponse.setOrderStatusCode("470");
            superApiResponse.setSupplierOrderStatusDesc("广州电信同步订单接口：没有返回订单信息");
            return ApiDealResp.ok(superApiResponse);
        }

//        OrderApiCreateResp orderApiCreateResp = new OrderApiCreateResp();
//        orderApiCreateResp.setSupplierOrderId(supplierOrderId);
//        orderApiCreateResp.setOrderCreateResponse(supplierOrderId);
//
//        return ApiDealResp.ok(orderApiCreateResp);
//

        superApiResponse.setOrderStatusCode("470");
        superApiResponse.setSupplierOrderId(supplierOrderId);
        // superApiResponse.setSupplierOrderStatusDesc(data.getCodeMessage());
        superApiResponse.setOrderCreateResponse(supplierOrderId);
        return ApiDealResp.ok(superApiResponse);
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) throws Exception {
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(param.getSuperiorApiId());
        final SuperiorProductConfigDO skuConfigVO =   superiorProductConfigService.getById(param.getSuperiorProductConfigId());
        if (skuConfigVO == null) {
            return ApiDealResp.failed("商品对接上游配置不存在");
        }

        Long haokaSuperiorApiId = superiorApi.getId();
        GdOrderQueryRequestParam queryParam = new GdOrderQueryRequestParam();

        queryParam.setOrderCode(param.getSupplierOrderId());
        String responseInfo = apiGuangZhouDXService.queryOrder(logVO,haokaSuperiorApiId, queryParam);

        if (responseInfo == null) {
            logVO.setSuccess(false);
            logVO.setInnerNote("apiGuangZhouDXService.queryOrder-接口没有返回信息");
            return ApiDealResp.failed("responseInfo is null");
        }
        JSONObject body = JSON.parseObject(responseInfo);
        if (body == null) {
            logVO.setSuccess(false);
            logVO.setInnerNote("apiGuangZhouDXService.queryOrder-接口没有返回信息");
            return ApiDealResp.failed("responseInfo is null");
        }
        JSONObject dataData = body.getJSONObject("data");
        if (dataData == null) {
            logVO.setSuccess(false);
            logVO.setInnerNote("apiGuangZhouDXService.queryOrder-接口没有返回信息");
            return ApiDealResp.failed("dataData is null");
        }

        JSONArray dataQ = dataData.getJSONArray("q");
        if (dataQ == null) {
            logVO.setSuccess(false);
            logVO.setInnerNote("apiGuangZhouDXService.queryOrder-接口没有返回信息");
            return ApiDealResp.failed("dataData is null");
        }
        OrderApiQueryResp orderApiQueryResp = new OrderApiQueryResp();
        JSONObject dataOrderInfo = dataQ.getJSONObject(0);
        if (dataOrderInfo == null) {
            logVO.setInnerNote("apiGuangZhouDXService.queryOrder-dataOrderInfo-接口没有返回信息");
        } else {
            {
                JSONObject dataOrderInfoStatus = dataOrderInfo.getJSONObject("订单当前状态");
                if (dataOrderInfoStatus == null) {
                    logVO.setInnerNote("apiGuangZhouDXService.queryOrder-dataOrderInfoStatus-接口没有返回信息");
                } else {
                    String string = dataOrderInfoStatus.getString("订单状态名称");
                    if (StringUtils.isNotEmpty(string)) {
                        orderApiQueryResp.setSupplierOrderStatusDesc(string);
                    }
                    String dataOrderInfoStatusID = dataOrderInfoStatus.getString("订单状态ID");
                    orderApiQueryResp.setSupplierOrderStatusDesc(dataOrderInfoStatusID);
                }
            }

            orderApiQueryResp.setOrderStatusCode("470");
            //- 物流信息--配送公司
            {
                JSONObject jsonObject = dataOrderInfo.getJSONObject("订单配送方式");
                if (jsonObject == null) {
                    logVO.setInnerNote("apiGuangZhouDXService.queryOrder-jsonObject-接口没有返回信息");
                } else {
                    {
                        String string = jsonObject.getString("配送公司");
                        if (StringUtils.isNotEmpty(string)) {
                            orderApiQueryResp.setOrderStatusCode("550");
                            orderApiQueryResp.setTrackingCompany(string);
                        }
                    }
                }
            }
            //- 物流信息--配送单号
            {
                JSONArray jsonArray = dataOrderInfo.getJSONArray("生成运单");
                if (jsonArray == null) {
                    logVO.setInnerNote("apiGuangZhouDXService.queryOrder-生成运单-接口没有返回信息");
                } else {
                    JSONObject jsonObject = jsonArray.getJSONObject(0);
                    if (jsonObject == null) {
                        logVO.setInnerNote("apiGuangZhouDXService.queryOrder-生成运单-接口没有返回信息");
                    } else {
                        {
                            String string = jsonObject.getString("运单号");
                            if (StringUtils.isNotEmpty(string)) {
                                orderApiQueryResp.setOrderStatusCode("550");
                                orderApiQueryResp.setTrackingNumber(string);
                            }
                        }
                    }
                }
            }
        }
        orderApiQueryResp.setData(responseInfo);
        return ApiDealResp.ok(orderApiQueryResp);
    }
}
