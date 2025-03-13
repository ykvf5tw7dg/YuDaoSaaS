package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiHaiNanDXService;
import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.AddressVo;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig.vo.SuperiorProductConfigRespVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorproductconfig.SuperiorProductConfigDO;
import cn.iocoder.yudao.module.haoka.service.address.HaoKaAddressService;
import cn.iocoder.yudao.module.haoka.service.api.*;
import cn.iocoder.yudao.module.haoka.service.api.models.*;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import cn.iocoder.yudao.module.haoka.service.superiorproductconfig.SuperiorProductConfigService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.mashape.unirest.http.exceptions.UnirestException;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component(ApiFrom.HaiNanDXApiDealStrategy)
public class HaiNanDxApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiHaiNanDXService apiHaiNanDXService;

    @Resource
    private OnSaleProductService onSaleProductService;

    @Resource
    private HaoKaAddressService haoKaAddressService;

    @Resource
    private SuperiorApiService superiorApiService;
    @Resource
    private SuperiorProductConfigService superiorProductConfigService;

    private AddressVo getAddress(String code) {
        return haoKaAddressService.getAddress(code);
    }

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) {
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(param.getSuperiorApiId());
        final SuperiorProductConfigDO skuConfigVO = superiorProductConfigService.getById(param.getSuperiorProductConfigId());
        if (skuConfigVO == null) {
            return ApiDealResp.failed("商品对接上游配置不存在");
        }

        Long haokaSuperiorApiId = superiorApi.getId();
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());


        HaiNanDianXinApi.SynOrderInfoRequest createParam = new HaiNanDianXinApi.SynOrderInfoRequest();
        createParam.setOrderDate(format);
        createParam.setOrderArea("460");
        createParam.setOrderType("28");
        HaiNanDianXinApi.OrderBusiInfo orderBusiInfo = new HaiNanDianXinApi.OrderBusiInfo();
        HaiNanDianXinApi.OrderLogisticInfo orderLogisticInfo = new HaiNanDianXinApi.OrderLogisticInfo();

        AddressVo addressDistrict = getAddress(param.getAddressDistrictCode());
        AddressVo addressProvince = getAddress(addressDistrict.getProvinceCode());
        AddressVo addressCity = getAddress(addressDistrict.getCityCode());

        orderLogisticInfo.setProvinceAddr(addressProvince.getName());
        orderLogisticInfo.setCityAddr(addressCity.getName());
        orderLogisticInfo.setAreaAddr(addressDistrict.getName());
        orderLogisticInfo.setReceiverAddr(param.getAddress());
        orderLogisticInfo.setReceiverPhone(param.getAddressMobile());
        orderLogisticInfo.setReceiverName(param.getIdCardName());
        createParam.setOpenNo(param.getId().toString());

        createParam.setOrderLogisticInfo(orderLogisticInfo);
        createParam.setOrderBusiInfo(orderBusiInfo);
        if (StringUtils.isNotEmpty(skuConfigVO.getConfig())) {
            String config = skuConfigVO.getConfig();
            JSONObject configs = JSON.parseObject(config);

            createParam.setStatusCd(configs.getString("ApiPrefix_statusCd"));
            createParam.setOrderAmount(configs.getString("ApiPrefix_orderAmount"));
            createParam.setBusiScenarioCode(configs.getString("ApiPrefix_busiScenarioCode"));
            createParam.setOrderType(configs.getString("ApiPrefix_orderType"));

            HaiNanDianXinApi.OrderProdInst orderProdInst = new HaiNanDianXinApi.OrderProdInst();
            SuperiorProductConfigRespVO superiorProductConfigRespVO = preProduct.getSuperiorProductConfigRespVO();
            if (superiorProductConfigRespVO!=null){
                String string = superiorProductConfigRespVO.getSuperiorCode();
                orderProdInst.setProdNo(string);
            }
            orderProdInst.setProdName(configs.getString("ApiPrefix_prodName"));
            orderProdInst.setProdInstAct(configs.getString("ApiPrefix_prodInstAct"));
            createParam.setOrderProdInst(orderProdInst);


            orderLogisticInfo.setReceiverType(configs.getString("ApiPrefix_receiverType"));

        }


        // 0、占用号码 lianTongZhanHao
        // 1、提交资料 lianTongSubmitUserInfo
        // 2、提交预订单 得到token  lianTongPreOrderSync
        // 3、用 token提交正式订单  lianTongOrderSyncV2

        OrderApiCreateResp superApiResponse = new OrderApiCreateResp();
        try {
            logVO.setParam(JSON.toJSONString(createParam));
            HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.SynOrderInfoResponse> responseInfo
                    = apiHaiNanDXService.synOrderInfo(logVO, haokaSuperiorApiId, createParam);
            HaiNanDianXinApi.SynOrderInfoResponse data = responseInfo.getData();
            if (data == null) {
//                return ApiDealResp.failed(responseInfo.getErrMsg());
                String msg = "";
                if (StringUtils.isNotEmpty(responseInfo.getErrMsg())) {
                    msg = msg + responseInfo.getErrMsg();
                }
                if (StringUtils.isNotEmpty(responseInfo.getMessage())) {
                    msg = msg + responseInfo.getMessage();
                }
                if (StringUtils.isNotEmpty(responseInfo.getReason())) {
                    msg = msg + responseInfo.getReason();
                }
                if (StringUtils.isNotEmpty(responseInfo.getReferenceError())) {
                    msg = msg + responseInfo.getReferenceError();
                }
                if (StringUtils.isEmpty( msg) ){
                    msg = "上游接口返回信息为空";
                }

                superApiResponse.setOrderStatusCode("0");
                superApiResponse.setSupplierOrderStatusDesc(msg);
                return ApiDealResp.ok(superApiResponse);
            }
            if (!"1000".equals(data.getResultCode())) {
//                return ApiDealResp.failed(responseInfo.getErrMsg());

                superApiResponse.setOrderStatusCode("0");
                superApiResponse.setSupplierOrderStatusDesc(data.getCodeMessage());
                return ApiDealResp.ok(superApiResponse);
            }


            superApiResponse.setOrderStatusCode("470");
            superApiResponse.setSupplierOrderId(data.getOrderCode());
            superApiResponse.setSupplierOrderStatusDesc(data.getCodeMessage());
            superApiResponse.setOrderCreateResponse(JSON.toJSONString(responseInfo));
            return ApiDealResp.ok(superApiResponse);
        } catch (UnirestException e) {
            return ApiDealResp.failed(e.getMessage());
        }

    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) {
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(param.getSuperiorApiId());
        final SuperiorProductConfigDO skuConfigVO = superiorProductConfigService.getById(param.getSuperiorProductConfigId());
        if (skuConfigVO == null) {
            return ApiDealResp.failed("商品对接上游配置不存在");
        }
        OrderApiQueryResp orderApiQueryResp = new OrderApiQueryResp();
        Long haokaSuperiorApiId = superiorApi.getId();
        try {
            HaiNanDianXinApi.QueryOrderInfoRequest queryParam = new HaiNanDianXinApi.QueryOrderInfoRequest();
            queryParam.setQueryType("1");
            queryParam.setOrderCode(param.getSupplierOrderId());

            HaiNanDianXinApi.HaiNanResponseInfo<String> responseInfo = apiHaiNanDXService.queryOrderInfo(logVO, haokaSuperiorApiId, queryParam);

            String data = responseInfo.getData();
            if (data == null) {
                logVO.setResponse(JSON.toJSONString(responseInfo));
                return ApiDealResp.failed(responseInfo.getErrMsg());
            }

            JSONArray jsonArray = JSON.parseArray(data);

            if (null == jsonArray) {
//                return ApiDealResp.failed("上游接口返回信息为空");

                orderApiQueryResp.setOrderStatusCode("0");
                orderApiQueryResp.setSupplierOrderStatusDesc("上游接口返回信息为空");
                return ApiDealResp.ok(orderApiQueryResp);
            }

            JSONObject jsonObject = jsonArray.getJSONObject(0);
            if (null == jsonObject) {
//                return ApiDealResp.failed("上游接口返回信息为空");

                orderApiQueryResp.setOrderStatusCode("0");
                orderApiQueryResp.setSupplierOrderStatusDesc("上游接口返回信息为空");
                return ApiDealResp.ok(orderApiQueryResp);
            }

            // orderApiQueryResp.setOrderStatusCode();
            String statusCd = jsonObject.getString("statusCd");
            String statusName = jsonObject.getString("statusName");
            orderApiQueryResp.setSupplierOrderStatusDesc(statusName);

            orderApiQueryResp.setOrderStatusCode("470");

            JSONObject orderLogisticInfo = jsonObject.getJSONObject("orderLogisticInfo");
            if (orderLogisticInfo != null) {
                // 物流编号 logisticNbr
                String logisticNbr = orderLogisticInfo.getString("logisticNbr");
                orderApiQueryResp.setTrackingNumber(logisticNbr);
                // 物流公司
                String logisticCompany = orderLogisticInfo.getString("logisticCompany");
                orderApiQueryResp.setTrackingCompany(logisticCompany);
                orderApiQueryResp.setOrderStatusCode("550");
            }

            orderApiQueryResp.setData(responseInfo);
            return ApiDealResp.ok(orderApiQueryResp);
        } catch (UnirestException e) {
            return ApiDealResp.failed(e.getMessage());
        }
    }
}
