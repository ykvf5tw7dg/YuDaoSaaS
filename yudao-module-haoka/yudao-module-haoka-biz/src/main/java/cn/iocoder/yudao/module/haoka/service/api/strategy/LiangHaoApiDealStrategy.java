package cn.iocoder.yudao.module.haoka.service.api.strategy;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.api.LiangHaoApiClientService;
import cn.iocoder.yudao.module.haoka.api.lianghaoapi.LiangHaoApiClient;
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
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component(ApiFrom.LiangHaoApiDealStrategy)
public class LiangHaoApiDealStrategy implements ApiDealStrategy {

    @Resource
    private LiangHaoApiClientService liangHaoApiClientService;

    @Resource
    private OnSaleProductService onSaleProductService;

    @Resource
    private SuperiorApiService superiorApiService;

    @Resource
    private SuperiorProductConfigService superiorProductConfigService;

    @Resource
    private HaoKaAddressService haoKaAddressService;

    @Override
    public ApiDealResp<OrderApiCreateResp> createOrder(SuperiorApiLogSaveReqVO logVO, OrderApiCreateParam param) {
        try {
            // 1. 校验商品及配置
            OnSaleProductPreOrderRespVO preProduct = onSaleProductService.getOnSaleProductPreOrder(param.getOnSaleProductId());
            if (preProduct == null) {
                return ApiDealResp.failed("商品下架或不存在");
            }
            SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(param.getSuperiorApiId());
            SuperiorProductConfigDO skuConfig = superiorProductConfigService.getById(param.getSuperiorProductConfigId());
            if (skuConfig == null) {
                return ApiDealResp.failed("商品上游配置不存在");
            }

            // 2. 构建靓号API请求参数
            LiangHaoApiClient.SubmitOrderRequest submitReq = new LiangHaoApiClient.SubmitOrderRequest();
            submitReq.setContactNumber(param.getAddressMobile());
            submitReq.setUserName(param.getIdCardName());
            submitReq.setIdNumber(param.getIdCardNum());
            // submitReq.setAgentMark(superiorApi.getAgentMark()); // 从配置获取代理标识
            submitReq.setProductCode(skuConfig.getSuperiorCode()); // 上游商品编码
            submitReq.setSerialNumber(param.getPlanMobile()); // 预占号码
            submitReq.setApiNumber(param.getId().toString()); // 使用订单ID作为API流水号

            AddressVo addressDistrict = haoKaAddressService.getAddress(param.getAddressDistrictCode());
            submitReq.setArea(addressDistrict.getName());

            AddressVo addressProvince = haoKaAddressService.getAddress(addressDistrict.getProvinceCode());
            submitReq.setProvince(addressProvince.getName());

            AddressVo addressCity = haoKaAddressService.getAddress(addressDistrict.getCityCode());
            submitReq.setCity(addressCity.getName());

            submitReq.setAddress(param.getAddress());

            // 3. 调用下单接口
            logVO.setParam(JSON.toJSONString(submitReq));
            LiangHaoApiClient.SubmitOrderResponse response = liangHaoApiClientService.liangHaoSubmitOrder(
                    superiorApi.getId(), submitReq);
            logVO.setResponse(JSON.toJSONString(response));

            // 4. 处理响应
            OrderApiCreateResp resp = new OrderApiCreateResp();
            if (response.getCode() != 0) { // 假设0为成功状态码
                resp.setOrderStatusCode("0");
                resp.setSupplierOrderStatusDesc(response.getMsg());
                return ApiDealResp.ok(resp);
            }

            resp.setSupplierOrderId(response.getSysOrderNo());
            resp.setOrderStatusCode("470"); // 订单创建成功状态码
            resp.setPlanMobileProduced(param.getPlanMobile());
            return ApiDealResp.ok(resp);

        } catch (Exception e) {
            log.error("靓号API创建订单异常: {}", e.getMessage());
            return ApiDealResp.failed("系统异常: " + e.getMessage());
        }
    }

    @Override
    public ApiDealResp<OrderApiQueryResp> queryOrder(SuperiorApiLogSaveReqVO logVO, OrderApiQueryParam param) {
        try {
            // 1. 校验必要参数
            if (param.getSupplierOrderId() == null) {
                return ApiDealResp.failed("订单号不能为空");
            }

            // 2. 构建查询请求
            LiangHaoApiClient.QueryOrderRequest queryReq = new LiangHaoApiClient.QueryOrderRequest();
            queryReq.setSysOrderNo(param.getSupplierOrderId());
            // queryReq.setAgentMark(param.getAgentMark()); // 从参数或配置获取

            // 3. 调用查询接口
            logVO.setParam(JSON.toJSONString(queryReq));
            LiangHaoApiClient.QueryOrderResponse response = liangHaoApiClientService.liangHaoQueryOrder(
                    param.getSuperiorApiId(), queryReq);
            logVO.setResponse(JSON.toJSONString(response));

            // 4. 处理响应
            OrderApiQueryResp resp = new OrderApiQueryResp();
            if (response.getCode() != 0) {
                resp.setSupplierOrderStatusDesc(response.getMsg());
                return ApiDealResp.ok(resp);
            }

            // resp.setSupplierOrderStatus(response.getOrderStatus().toString());
            resp.setSupplierOrderStatusDesc(response.getReason());
            resp.setTrackingNumber(response.getSerialNumber()); // 物流单号映射
            return ApiDealResp.ok(resp);

        } catch (Exception e) {
            log.error("靓号API查询订单异常: {}", e.getMessage());
            return ApiDealResp.failed("查询失败: " + e.getMessage());
        }
    }
}
