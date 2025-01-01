package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiGuangZhouDXService;
import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdOrderQueryRequestParam;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongArea;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaUtils;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig.vo.SuperiorProductConfigRespVO;
import cn.iocoder.yudao.module.haoka.service.api.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.superiorproductconfig.SuperiorProductConfigService;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Component(ApiFrom.GuangZhouDXApiDealStrategy)
public class GuangZhouDxApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiGuangZhouDXService apiGuangZhouDXService;

    @Resource
    private OnSaleProductService onSaleProductService;

    @Resource
    private SuperiorProductConfigService superiorProductConfigService;


    private LianTongArea getAddress(String code) {
        return LianTongAreaUtils.getArea(code);
    }

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) throws Exception {
        logVO.setHaokaSuperiorApiId(apiGuangZhouDXService.getApiFrom().getId());
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        final SuperiorProductConfigRespVO skuConfigVO = preProduct.getSuperiorProductConfigRespVO();
        final GdOrderCreateRequestParam createParam = new GdOrderCreateRequestParam();

        createParam.setUserName(param.getIdCardName());
        createParam.setUserIDNumber(param.getIdCardNum());

        final GdOrderCreateRequestParam.OrderProduct orderProduct = new GdOrderCreateRequestParam.OrderProduct();
        createParam.setOrderProduct(orderProduct);

        final GdOrderCreateRequestParam.DeliveryInfo deliveryInfo = new GdOrderCreateRequestParam.DeliveryInfo();
        createParam.setDeliveryInfo(deliveryInfo);
        final LianTongArea receiveAddress = getAddress(param.getAddressDistrict());
        deliveryInfo.setProvince(receiveAddress.getProvinceName());
        deliveryInfo.setCity(receiveAddress.getCityName());
        deliveryInfo.setDistrict(receiveAddress.getDistrictName());
        deliveryInfo.setDetailedAddress(LianTongAreaUtils.format(param.getAddressDistrict()) + param.getAddress());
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

        String supplierOrderId = apiGuangZhouDXService.createOrder(logVO, createParam);

        OrderApiCreateResp orderApiCreateResp = new OrderApiCreateResp();
        orderApiCreateResp.setSupplierOrderId(supplierOrderId);
        orderApiCreateResp.setData(supplierOrderId);

        return ApiDealResp.ok(orderApiCreateResp);
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) throws Exception {
        logVO.setHaokaSuperiorApiId(apiGuangZhouDXService.getApiFrom().getId());
        GdOrderQueryRequestParam queryParam = new GdOrderQueryRequestParam();
        String responseInfo = apiGuangZhouDXService.queryOrder(logVO, queryParam);

        if (responseInfo == null) {
            logVO.setSuccess(false);
            logVO.setInnerNote("接口没有返回信息");
            return ApiDealResp.failed("responseInfo is null");
        }

        OrderApiQueryResp orderApiQueryResp = new OrderApiQueryResp();
        orderApiQueryResp.setData(responseInfo);
        return ApiDealResp.ok(orderApiQueryResp);
    }
}
