package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.ApiHuNanDXService;
import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
import cn.iocoder.yudao.module.haoka.api.hunandianxin.HaiNanDxInfo;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.AddressVo;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapi.vo.SuperiorApiRespVO;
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
import com.alibaba.fastjson.JSONObject;
import jakarta.annotation.Resource;
import lombok.val;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component(ApiFrom.HuNanDXApiDealStrategy)
public class HuNanDxApiDealStrategy implements ApiDealStrategy {

    @Resource
    private ApiHuNanDXService apiHuNanDXService;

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

    private String defaultString(String value) {
        if (value == null) {
            return "";
        }
        return value;
    }

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) throws Exception {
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
        logVO.setHaokaSuperiorApiId(haokaSuperiorApiId);


        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        // 0、占用号码 lianTongZhanHao
        // 1、提交资料 lianTongSubmitUserInfo
        // 2、提交预订单 得到token  lianTongPreOrderSync
        // 3、用 token提交正式订单  lianTongOrderSyncV2
//
//
//        HaiNanDianXinApi.SynOrderInfoRequest createParam = new HaiNanDianXinApi.SynOrderInfoRequest();


        AddressVo addressDistrict = getAddress(param.getAddressDistrictCode());
        AddressVo addressProvince = getAddress(addressDistrict.getProvinceCode());
        AddressVo addressCity = getAddress(addressDistrict.getCityCode());

        // 校验互联网下单资格
        HaiNanDxInfo.InternetCardQualificationParam cardQualificationParam = new HaiNanDxInfo.InternetCardQualificationParam();

        cardQualificationParam.setReceiverProv(addressProvince.getName());
        cardQualificationParam.setReceiverCity(addressCity.getName());
        cardQualificationParam.setReceiverDistrict(addressDistrict.getName());
        cardQualificationParam.setReceiverAdress(param.getAddress());

        cardQualificationParam.setCartNo(param.getIdCardNum());
        cardQualificationParam.setBuyerName(param.getIdCardName());
        cardQualificationParam.setReceiverName(param.getIdCardName());
        cardQualificationParam.setServiceOrderSalesNumber(skuConfigVO.getSuperiorCode());
        cardQualificationParam.setMobilePhone(param.getAddressMobile());

        // 占用号码参数
        HaiNanDxInfo.PossessPhoneNumberParam possessParam = new HaiNanDxInfo.PossessPhoneNumberParam();
        // 下单参数
        HaiNanDxInfo.SyncOrderParam orderParam = new HaiNanDxInfo.SyncOrderParam();
        orderParam.setServiceOrderOutOrderId(param.getId().toString());
        orderParam.setServiceOrderSubmitTime(format);
        orderParam.setServiceOrderCusName(param.getIdCardName());
        orderParam.setServiceOrderCusCardNo(param.getIdCardNum());
        orderParam.setServiceOrderCusAccPhone(param.getPlanMobile());
        orderParam.setServiceOrderCusContactPhone(param.getAddressMobile());
        orderParam.setServiceOrderSalesNumber(skuConfigVO.getSuperiorCode());
        orderParam.setServiceOrderReceiverProvCode(addressProvince.getName());
        orderParam.setServiceOrderReceiverCityCode(addressCity.getName());
        orderParam.setServiceOrderReceiverDistrictCode(addressDistrict.getName());
        orderParam.setServiceOrderReceiverAddress(param.getAddress());

        if (StringUtils.isNotEmpty(param.getOrderCreateParam())) {
            JSONObject objectParam = JSON.parseObject(param.getOrderCreateParam());
            possessParam.setNumberId(objectParam.getString("numberId"));
            possessParam.setPoolId(objectParam.getString("poolId"));
        }

        if (StringUtils.isNotEmpty(skuConfigVO.getConfig())) {
            String config = skuConfigVO.getConfig();
            JSONObject configs = JSON.parseObject(config);
            String string = configs.getString("ApiPrefix_serviceOrderSource");

            cardQualificationParam.setServiceOrderSource(string);

            orderParam.setServiceOrderSource(configs.getString("ApiPrefix_serviceOrderSource"));
            String string1 = configs.getString("ApiPrefix_serviceOrderType");
            orderParam.setServiceOrderType(string1 != null ? string1 : configs.getString("ApiPrefix_serviceOrderSource"));

// 补充其他字段，如果 configs.getString 返回 null，则填入 ""

            orderParam.setServiceOrderIccid(defaultString(configs.getString("ApiPrefix_serviceOrderIccid")));
            orderParam.setServiceOrderPhoneCellcore(defaultString(configs.getString("ApiPrefix_serviceOrderPhoneCellcore")));
            orderParam.setServiceOrderReceiverName(defaultString(configs.getString("ApiPrefix_serviceOrderReceiverName")));
            orderParam.setServiceOrderCpsRefereePeople(defaultString(configs.getString("ApiPrefix_serviceOrderCpsRefereePeople")));
            orderParam.setServiceOrderRefereePeople(defaultString(configs.getString("ApiPrefix_serviceOrderRefereePeople")));
            orderParam.setServiceOrderPayMethod(defaultString(configs.getString("ApiPrefix_serviceOrderPayMethod")));
            orderParam.setServiceOrderPayStatus(defaultString(configs.getString("ApiPrefix_serviceOrderPayStatus")));
            orderParam.setServiceOrderPayTranid(defaultString(configs.getString("ApiPrefix_serviceOrderPayTranid")));
            orderParam.setServiceOrderPayOrderid(defaultString(configs.getString("ApiPrefix_serviceOrderPayOrderid")));
            orderParam.setServiceOrderCardPic1(defaultString(configs.getString("ApiPrefix_serviceOrderCardPic1")));
            orderParam.setServiceOrderActivationReferee(defaultString(configs.getString("ApiPrefix_serviceOrderActivationReferee")));
            orderParam.setFingerNum(defaultString(configs.getString("ApiPrefix_fingerNum")));
            orderParam.setInstallAddress(defaultString(configs.getString("ApiPrefix_installAddress")));
            orderParam.setTbBusOppBroadBusAcc(defaultString(configs.getString("ApiPrefix_tbBusOppBroadBusAcc")));
            orderParam.setServiceOrderRemark(defaultString(configs.getString("ApiPrefix_serviceOrderRemark")));
        }

        HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.InternetCardQualificationResp> checked =
                apiHuNanDXService.checkInternetCardQualification(logVO, haokaSuperiorApiId, cardQualificationParam);
        OrderApiCreateResp superApiResponse = new OrderApiCreateResp();
        if (!"00000".equals(checked.getRes_code())) {
            logVO.setResponse(JSON.toJSONString(checked));

            superApiResponse.setOrderStatusCode("0");
            superApiResponse.setSupplierOrderStatusDesc(checked.getRes_message());
            return ApiDealResp.ok(superApiResponse);
            // return ApiDealResp.failed(checked.getRes_message());
        } else if (checked.getResult() == null) {
            logVO.setResponse(JSON.toJSONString(checked));
            superApiResponse.setOrderStatusCode("0");
            superApiResponse.setSupplierOrderStatusDesc(checked.getRes_message());
            return ApiDealResp.ok(superApiResponse);
            // return ApiDealResp.failed(checked.getRes_message());
        } else {
            if ("1003".equals(checked.getResult().getString("code"))) {
                logVO.setResponse(JSON.toJSONString(checked));
//                ApiDealResp<OrderApiCreateResp> message = ApiDealResp.failed(checked.getResult().getString("message"));
//                message.setIsBlack(true);
//                return message;

                superApiResponse.setOrderStatusCode("0");
                superApiResponse.setSupplierOrderStatusDesc(checked.getResult().getString("message"));
                return ApiDealResp.ok(superApiResponse);
            }

            if (!"0".equals(checked.getResult().getString("code"))) {
                logVO.setResponse(JSON.toJSONString(checked));
//                return ApiDealResp.failed(checked.getResult().getString("message"));

                superApiResponse.setOrderStatusCode("0");
                superApiResponse.setSupplierOrderStatusDesc(checked.getResult().getString("message"));
                return ApiDealResp.ok(superApiResponse);
            }
        }


        // HaiNanDxInfo.NeedSignQueryParam<HaiNanDxInfo.PossessPhoneNumberParam> needSignQueryParam = new HaiNanDxInfo.NeedSignQueryParam<>();
//        // 预占 1
//        {
//            needSignQueryParam.setData(possessParam);
//            needSignQueryParam.setApiName("num.accept.possessNumber2To3");
//            HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.PossessPhoneNumberResp> possessResponse = apiHuNanDXService.possessPhoneNumber(logVO,haokaSuperiorApiId, needSignQueryParam);
//            if (!"00000".equals(possessResponse.getRes_code())) {
//                logVO.setResponse(JSON.toJSONString(possessResponse));
////                return ApiDealResp.failed(checked.getRes_message());
//
//                superApiResponse.setOrderStatusCode("0");
//                superApiResponse.setSupplierOrderStatusDesc(checked.getRes_message());
//                return ApiDealResp.ok(superApiResponse);
//            }
//            JSONObject result = possessResponse.getResult();
//            if (result == null || result.getJSONObject("respData") == null) {
//                logVO.setResponse(JSON.toJSONString(possessResponse));
////                return ApiDealResp.failed(checked.getRes_message());
//
//                superApiResponse.setOrderStatusCode("0");
//                superApiResponse.setSupplierOrderStatusDesc(checked.getRes_message());
//                return ApiDealResp.ok(superApiResponse);
//            }
//            if (!"0000".equals(result.getJSONObject("respData").getString("respCode"))) {
//                logVO.setResponse(result.getJSONObject("respData").getString("respDesc"));
////                return ApiDealResp.failed(checked.getRes_message());
//
//                superApiResponse.setOrderStatusCode("0");
//                superApiResponse.setSupplierOrderStatusDesc(checked.getRes_message());
//                return ApiDealResp.ok(superApiResponse);
//            }
//        }
//
//        // 正式占用
//        {
//            needSignQueryParam.setData(possessParam);
//            needSignQueryParam.setApiName("num.accept.possessNumber3To5");
//            HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.PossessPhoneNumberResp> possessResponse = apiHuNanDXService.possessPhoneNumber(logVO, haokaSuperiorApiId,needSignQueryParam);
//            if (!"00000".equals(possessResponse.getRes_code())) {
//                logVO.setResponse(JSON.toJSONString(possessResponse));
////                return ApiDealResp.failed(checked.getRes_message());
//
//                superApiResponse.setOrderStatusCode("0");
//                superApiResponse.setSupplierOrderStatusDesc(checked.getRes_message());
//                return ApiDealResp.ok(superApiResponse);
//            }
//            JSONObject result = possessResponse.getResult();
//            if (result == null || result.getJSONObject("respData") == null) {
//                logVO.setResponse(JSON.toJSONString(possessResponse));
////                return ApiDealResp.failed(checked.getRes_message());
//
//                superApiResponse.setOrderStatusCode("0");
//                superApiResponse.setSupplierOrderStatusDesc(checked.getRes_message());
//                return ApiDealResp.ok(superApiResponse);
//            }
//            if (!"0000".equals(result.getJSONObject("respData").getString("respCode"))) {
//                logVO.setResponse(result.getJSONObject("respData").getString("respDesc"));
////                return ApiDealResp.failed(checked.getRes_message());
//
//                superApiResponse.setOrderStatusCode("0");
//                superApiResponse.setSupplierOrderStatusDesc(result.getJSONObject("respData").getString("respDesc"));
//                return ApiDealResp.ok(superApiResponse);
//            }
//        }

        // 下单


        HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SyncOrderResp> responseInfo = apiHuNanDXService.syncOrder(logVO, haokaSuperiorApiId, orderParam);

        if (!"00000".equals(responseInfo.getRes_code())) {
            logVO.setResponse(JSON.toJSONString(responseInfo));
//            return ApiDealResp.failed(checked.getRes_message());

            superApiResponse.setOrderStatusCode("0");
            superApiResponse.setSupplierOrderStatusDesc(responseInfo.getRes_message());
            return ApiDealResp.ok(superApiResponse);
        }
        JSONObject result = responseInfo.getResult();
        if (result == null || result.getString("code") == null) {
            logVO.setResponse(JSON.toJSONString(responseInfo));
//            return ApiDealResp.failed(checked.getRes_message());
            superApiResponse.setOrderStatusCode("0");
            superApiResponse.setSupplierOrderStatusDesc(responseInfo.getRes_message());
            return ApiDealResp.ok(superApiResponse);
        }
        if (!"0".equals(result.getString("code"))) {
            logVO.setResponse(result.getString("message"));
//            return ApiDealResp.failed(checked.getRes_message());
            superApiResponse.setOrderStatusCode("0");
            superApiResponse.setSupplierOrderStatusDesc(result.getString("message"));
            return ApiDealResp.ok(superApiResponse);
        }


        superApiResponse.setOrderStatusCode("470");
        superApiResponse.setOrderCreateResponse(JSON.toJSONString(responseInfo));
        superApiResponse.setSupplierOrderId(param.getId().toString());
        return ApiDealResp.ok(superApiResponse);


    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(final SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) {
        logVO.setHaokaSuperiorApiId(param.getSuperiorApiId());
        OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
        if (preProduct == null) {
            return ApiDealResp.failed("商品下架或者不存在");
        }
        SuperiorApiRespVO superiorApi = preProduct.getSuperiorApiRespVO();
        final SuperiorProductConfigDO skuConfigVO = superiorProductConfigService.getById(param.getSuperiorProductConfigId());
        if (skuConfigVO == null) {
            return ApiDealResp.failed("商品对接上游配置不存在");
        }

        Long haokaSuperiorApiId = superiorApi.getId();

        try {
            HaiNanDxInfo.QueryOrderParam queryParam = new HaiNanDxInfo.QueryOrderParam();
            queryParam.setOutId(param.getId().toString());
            HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryOrderResp> responseInfo = apiHuNanDXService.queryOrder(logVO, haokaSuperiorApiId, queryParam);
            logVO.setResponse(JSON.toJSONString(responseInfo));
            OrderApiQueryResp orderApiQueryResp = new OrderApiQueryResp();
            JSONObject result = responseInfo.getResult();
            if (result == null) {
                orderApiQueryResp.setOrderStatusCode("0");
                orderApiQueryResp.setSupplierOrderStatusDesc(responseInfo.getRes_message());
                return ApiDealResp.ok(orderApiQueryResp);
//                return ApiDealResp.failed(responseInfo.getRes_message());
            }
            JSONObject data = result.getJSONObject("data");
            if (data == null) {
//                return ApiDealResp.failed(responseInfo.getResult().getString("message"));

                orderApiQueryResp.setOrderStatusCode("0");
                orderApiQueryResp.setSupplierOrderStatusDesc(result.getString("message"));
                return ApiDealResp.ok(orderApiQueryResp);
            }
            JSONObject serviceOrder = data.getJSONObject("serviceOrder");
            if (serviceOrder != null) {
                // 订单状态 pending 待处理,processing 处理中,completed 处理完成,ORDER_CANCEL 业务订单作废
                String serviceOrderState = serviceOrder.getString("serviceOrderState");
                // RM状态
                //pending:待同步;CHARGE_SUCCESS:收费成功;IS_COMPLETED:已竣工;WRITE_EXCEPTION:
                // 写卡异常;CHARGE_EXCEPTION:收费异常；WRITE_SUCCESS:写卡成功；WRITE_FAIL:写卡失败;NO_COMPLETED:未竣工，PIPEI SUCCESS集团配卡成功
                String serviceOrderCrmStatus = serviceOrder.getString("serviceOrderCrmStatus");


                if ("IS_COMPLETED".equals(serviceOrderCrmStatus)) {
                    orderApiQueryResp.setOrderStatusCode("500");
                    orderApiQueryResp.setSupplierOrderStatusDesc("CrmStatus IS_COMPLETED 已竣工");
                    String serviceOrderCusAccPhone = serviceOrder.getString("serviceOrderCusAccPhone");
                    if (serviceOrderCusAccPhone != null) {
                        orderApiQueryResp.setNeedUpdateProducePhoneNum(true);
                        orderApiQueryResp.setSupplierPhoneNumber(serviceOrderCusAccPhone);
                    }
                    return ApiDealResp.ok(orderApiQueryResp);
                }

                if ("pending".equals(serviceOrderState)) {
                    orderApiQueryResp.setOrderStatusCode("470");
                    orderApiQueryResp.setSupplierOrderStatusDesc("订单状态 pending 待处理");
                    return ApiDealResp.ok(orderApiQueryResp);
                }

                if ("completed".equals(serviceOrderState)) {
                    orderApiQueryResp.setOrderStatusCode("500");
                    orderApiQueryResp.setSupplierOrderStatusDesc("订单状态 completed 待处理");
                    return ApiDealResp.ok(orderApiQueryResp);
                }

                if ("ORDER_CANCEL".equals(serviceOrderState)) {
                    orderApiQueryResp.setOrderStatusCode("-460");
                    orderApiQueryResp.setSupplierOrderStatusDesc("订单状态 IS_COMPLETED 业务订单作废");
                    return ApiDealResp.ok(orderApiQueryResp);
                }


                orderApiQueryResp.setOrderStatusCode("0");
                orderApiQueryResp.setSupplierOrderStatusDesc("busOppOrder null");
                return ApiDealResp.ok(orderApiQueryResp);
            }


            JSONObject busOppOrder = data.getJSONObject("busOppOrder");
            if (busOppOrder == null) {
//                return ApiDealResp.failed("busOppOrder null");

                orderApiQueryResp.setOrderStatusCode("0");
                orderApiQueryResp.setSupplierOrderStatusDesc("busOppOrder null");
                return ApiDealResp.ok(orderApiQueryResp);
            }

            String tbBusOppOrderThState = busOppOrder.getString("tbBusOppOrderThState");

            String stateReason = busOppOrder.getString("tbBusOppCancelReason");
            if (stateReason==null){
                stateReason = "";
            }

            if (tbBusOppOrderThState == null) {
//                return ApiDealResp.failed("tbBusOppOrderThState null");

                orderApiQueryResp.setOrderStatusCode("0");
                orderApiQueryResp.setSupplierOrderStatusDesc("tbBusOppOrderThState null");
                return ApiDealResp.ok(orderApiQueryResp);
            }


            Map<String, String> tbStateDescMap = new HashMap<>();
            tbStateDescMap.put("0", "0待确认");
            tbStateDescMap.put("1", "1生产");
            tbStateDescMap.put("2", "2作废");
            tbStateDescMap.put("3", "3同步失败");
            tbStateDescMap.put("4", "4待下单");
            tbStateDescMap.put("5", "5待转业务单");
            tbStateDescMap.put("8", "8业务单挂起状态");


            // 状态说明：0待确认，1生产，2作废，3同步失败，4待下单，5待转业务单，8业务单挂起状态
            String supplierOrderStatusDesc = tbStateDescMap.getOrDefault(tbBusOppOrderThState,"")+stateReason;
            if ("2,3,5,8".contains(tbBusOppOrderThState)) {
                orderApiQueryResp.setOrderStatusCode("-460");
                orderApiQueryResp.setSupplierOrderStatusDesc(supplierOrderStatusDesc);
                return ApiDealResp.ok(orderApiQueryResp);

            }

            if (!tbBusOppOrderThState.equals("1")) {
                orderApiQueryResp.setOrderStatusCode("470");
            } else {
                orderApiQueryResp.setData(responseInfo);
                orderApiQueryResp.setOrderStatusCode("500");
            }
            orderApiQueryResp.setSupplierOrderStatusDesc(supplierOrderStatusDesc);
            return ApiDealResp.ok(orderApiQueryResp);
        } catch (Exception e) {
            return ApiDealResp.failed(e.getMessage());
        }
    }
}
