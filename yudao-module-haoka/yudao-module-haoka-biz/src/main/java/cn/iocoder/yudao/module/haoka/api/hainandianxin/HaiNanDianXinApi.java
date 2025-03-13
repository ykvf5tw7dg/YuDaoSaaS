package cn.iocoder.yudao.module.haoka.api.hainandianxin;

import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import lombok.Data;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;


/**
 * 海南电信互联网支撑平台号卡接口工具类
 */
public class HaiNanDianXinApi {


    @Data
    public static class HaiNanDianXinApiConfig {
        private String url = "https://openeop.dcoos.189.cn:8100/serviceAgent/rest/uop-web/executeEnhanced";
        private String appCode = "your_app_code"; // 合作商编码，由海南电信互联网支撑平台提供
        private String abilityCode = "your_ability_code"; // 能力编码，由海南电信互联网支撑平台提供
        private String md5Key = "your_md5_key"; // 平台分配的密钥
        private String publicKey = "your_rsa_public_key"; // RSA加密公钥
        private String privateKey = ""; // RSA 私钥
        private String xAppId = "";
        private String xAppKey = "";
        private String devStaffCode ="";
        private String devMobile ="";
    }

    // {"message":"JTEOP: Missing APP ID found in request","reason":"APPID not found","code":"10001","referenceError":"","status":401}
    @Data
    public static class HaiNanResponseInfo<T> {
        private T data;
        private String biz;
        private String code;
        private String errMsg;
        private String resTime;
        private String message;
        private String reason;
        private String referenceError;
        private String status;
    }

    /**
     * 生成 x-auth 请求头
     *
     * @param abilityCode 能力编码
     * @param requestBody 请求体（未加密的原始 JSON 字符串）
     * @return x-auth 请求头
     */
    private static String generateXAuthHeader(HaiNanDianXinApiConfig config, String abilityCode, String requestBody) {
        SimpleDateFormat dtf = new SimpleDateFormat("yyyyMMddHHmmss");
        String reqTime = dtf.format(new Date());
        String transactionId = config.appCode + abilityCode + reqTime + UUID.randomUUID().toString().replace("-", "");
        String sign = UopMD5Utils.encryptByMD5_utf8(config.appCode + abilityCode + transactionId + config.md5Key + requestBody).toLowerCase();
        return config.appCode + ";" + abilityCode + ";" + transactionId + ";" + sign + ";" + reqTime;
    }

    /**
     * 收货地址查询
     *
     * @param request 收货地址查询请求参数
     * @return 收货地址查询返回结果
     * @throws UnirestException 请求异常
     */
    public static HaiNanResponseInfo<QryReceiveAddrResponse> qryReceiveAddr(final SuperiorApiLogSaveReqVO logVO, HaiNanDianXinApiConfig config, QryReceiveAddrRequest request) throws UnirestException {
        return doPost(logVO, config, "qryReceiveAddr", request, QryReceiveAddrResponse.class);
    }

    /**
     * 收货地址查询请求参数类
     */
    @Data
    public static class QryReceiveAddrRequest {
        private String addrLevel; // 查询地址等级 （1：省；2：市；3：区县；4：镇/街道）
        private String parentName; // 上级地址名称（查省级地址时不传值）
        private String parentCode; // 上级地址编码（查省级地址时不传值）
    }

    /**
     * 收货地址查询返回结果类
     */
    @Data
    public static class QryReceiveAddrResponse {
        private String code; // 状态编码：0：成功；-1：失败
        private String errMsg; // 失败原因
        private List<AddrInfo> addrList; // 收货地址列表
        private String resTime; // 请求返回时间
    }

    /**
     * 收货地址信息类
     */
    @Data
    public static class AddrInfo {
        private String addrName; // 地址名称
        private String addrCode; // 地址编码
        private String addrLevel; // 地址等级
    }

    /**
     * 防诈校验接口查询
     *
     * @param request 防诈校验请求参数
     * @return 防诈校验返回结果
     * @throws UnirestException 请求异常
     */
    public static HaiNanResponseInfo<FraudCheckResponse> fraudCheck(final SuperiorApiLogSaveReqVO logVO, HaiNanDianXinApiConfig config, FraudCheckRequest request) throws UnirestException {
        return doPost(logVO, config, "fraudCheck", request, FraudCheckResponse.class);
    }

    /**
     * 号码查询列表
     *
     * @param request 号码查询列表请求参数
     * @return 号码查询列表返回结果
     * @throws UnirestException 请求异常
     */
    public static HaiNanResponseInfo<QryNbrListResponse> qryNbrList(final SuperiorApiLogSaveReqVO logVO, HaiNanDianXinApiConfig config, QryNbrListRequest request) throws UnirestException {
        return doPost(logVO, config, "qryNbrList", request, QryNbrListResponse.class);
    }

    /**
     * 订单信息查询
     *
     * @param request 订单信息查询请求参数
     * @return 订单信息查询返回结果
     * @throws UnirestException 请求异常
     */
    public static HaiNanResponseInfo<String> queryOrderInfo(final SuperiorApiLogSaveReqVO logVO, HaiNanDianXinApiConfig config, QueryOrderInfoRequest request) throws UnirestException {
        return doPost(logVO, config, "queryOrderInfo", request, String.class);
    }

    /**
     * 物流轨迹查询
     *
     * @param request 物流轨迹查询请求参数
     * @return 物流轨迹查询返回结果
     * @throws UnirestException 请求异常
     */
    public static HaiNanResponseInfo<GetLogisticsTrajectoryResponse> getLogisticsTrajectory(final SuperiorApiLogSaveReqVO logVO,
                                                                                            HaiNanDianXinApiConfig config, GetLogisticsTrajectoryRequest request) throws UnirestException {
        return doPost(logVO, config, "getLogisticsTrajectory", request, GetLogisticsTrajectoryResponse.class);
    }

    /**
     * 号卡订单收敛
     *
     * @param request 号卡订单收敛请求参数
     * @return 号卡订单收敛返回结果
     * @throws UnirestException 请求异常
     */
    public static HaiNanResponseInfo<SynOrderInfoResponse> synOrderInfo(final SuperiorApiLogSaveReqVO logVO, HaiNanDianXinApiConfig config, SynOrderInfoRequest request) throws UnirestException {
        return doPost(logVO, config, "synOrderInfo", request, SynOrderInfoResponse.class);
    }

    /**
     * 通用 POST 请求方法
     *
     * @param method 接口方法名
     * @param param  请求参数
     * @param rClass 返回结果类型
     * @param <R>    返回结果泛型
     * @param <P>    请求参数泛型
     * @return 返回结果
     * @throws UnirestException 请求异常
     */
    private static <R, P> HaiNanResponseInfo<R> doPost(final SuperiorApiLogSaveReqVO logVO, HaiNanDianXinApiConfig config, String method, P param, Class<R> rClass) throws UnirestException {
        String jsonString = JSON.toJSONString(param);
        String encryptedBody = UopRSAUtils.encryptByPublicKey(jsonString, config.publicKey);
        logVO.setParam(encryptedBody);
        logVO.setUrl(config.url);
        String xAuthHeader = generateXAuthHeader(config, method, jsonString);
        HttpResponse<String> response = Unirest.post(config.url)
                .header("Content-Type", "application/json")
                .header("x-auth", xAuthHeader)
                .header("X-APP-ID", config.xAppId)
                .header("X-APP-KEY", config.xAppKey)
                .body(encryptedBody)
                .asString();
        logVO.setResponse(response.getBody());
        return dealResponse(config, response, rClass);
    }

    /**
     * 处理响应结果
     *
     * @param response HTTP 响应
     * @param tClass   返回结果类型
     * @param <T>      返回结果泛型
     * @return 返回结果
     */
    private static <T> HaiNanResponseInfo<T> dealResponse(HaiNanDianXinApiConfig config, HttpResponse<String> response, Class<T> tClass) {
//        int status = response.getStatus();
//        if (status != 200) {
//            return null;
//        }
        String body = response.getBody();

        HaiNanResponseInfo<T> haiNanResponseInfo = JSON.parseObject(body, new TypeReference<HaiNanResponseInfo<T>>() {
        });
        String biz = haiNanResponseInfo.getBiz();
        if (StringUtils.isNotEmpty(biz)) {
            String bizDecrypt = UopRSAUtils.decryptByPrivateKey(biz, config.getPrivateKey());
            // T t = JSON.parseObject(bizDecrypt, tClass);
            T t = JSON.parseObject(bizDecrypt, new TypeReference<T>() {
            });
            haiNanResponseInfo.setData(t);
        }


        return haiNanResponseInfo;
    }

    /**
     * 防诈校验请求参数类
     */
    @Data
    public static class FraudCheckRequest {
        private String custName; // 客户名称
        private String custCertNo; // 身份证号
        private String province; // 省份（如：海南省）
        private String city; // 市（如：海口市）
        private String county; // 区县（如：龙华区）
        private String street; // 街道（如：龙华街道）
        private String detailedAddr; // 详细地址
        private String consignee; // 收货人
        private String receiContact; // 收货联系手机号
        private String scenarioCode; // 场景编码
    }

    /**
     * 防诈校验返回结果类
     */
    @Data
    public static class FraudCheckResponse {
        private String code; // 状态编码：0：校验通过，可以下单；其他：校验不通过，不能下单
        private String errMsg; // 失败原因
        private String biz; // 成功返回报文
        private String resTime; // 请求返回时间
    }

    /**
     * 号码查询列表请求参数类
     */
    @Data
    public static class QryNbrListRequest {
        private String goodsId; // 商品编码
        private Long haokaSuperiorApiId;
    }

    /**
     * 号码查询列表返回结果类
     */
    @Data
    public static class QryNbrListResponse {
        private String code; // 结果编码 2000 成功 1400 无效的销售品 id 9996 其他异常
        private String errMsg; // 相关信息说明
        private String biz; // 成功返回报文
        private String resTime; // 请求返回时间
    }

    /**
     * 订单信息查询请求参数类
     */
    @Data
    public static class QueryOrderInfoRequest {
        private String queryType; // 查询类型（1：电渠业务订单号；2：接入方信息）
        private String orderCode; // 电渠业务订单号
        private String openNo; // 第三方流水号（查询类型为2时必填）
        private String devStaffCode; // 发展工号（查询类型为2时必填）
        private String devMobile; // 发展手机号（查询类型为2时必填）
    }

    /**
     * 订单信息查询返回结果类
     */
    @Data
    public static class QueryOrderInfoResponse {
        private String code; // 状态编码：0：成功；-1：失败
        private String errMsg; // 失败原因
        private String biz; // 成功返回报文
        private String resTime; // 请求返回时间
    }

    /**
     * 物流轨迹查询请求参数类
     */
    @Data
    public static class GetLogisticsTrajectoryRequest {
        private String orderCode; // 订单编码
        private String logisticNbr; // 物流单号
    }

    /**
     * 物流轨迹查询返回结果类
     */
    @Data
    public static class GetLogisticsTrajectoryResponse {
        private String code; // 状态编码：0：成功，返回0既是代表有物流轨迹返回，否则无
        private String errMsg; // 失败原因
        private String biz; // 成功返回报文
        private String resTime; // 请求返回时间
    }

    /**
     * 产品信息类
     */
    @Data
    public static class OrderProdInst {
        public String prodNo; // 产品编码
        public String prodName; // 产品名称
        public String prodInstAct; // 产品动作：ADD/DEL/EDIT
    }

    /**
     * 物流信息类
     */
    @Data
    public static class OrderLogisticInfo {
        public String receiverName; // 收货人
        public String receiverAddr; // 收获地址（寄送地址）
        public String receiverPhone; // 收获人电话（联系电话）
        public String receiverType; // 收货方式(10:物流寄送；11：面对面；12：送货上门；13：京东到家；14：京东配送；不传默认为10)
        public String provinceAddr; // 省级地址（收货方式为13、14时必填）
        public String cityAddr; // 市级地址（收货方式为13、14时必填）
        public String areaAddr; // 区县地址（收货方式为13、14时必填）
        public String streetAddr; // 城镇/街道地址
    }

    /**
     * 客户信息类
     */
    @Data
    public static class OrderBusiInfo {
        public String custName; // 入网姓名
        public String custCertType; // 入网证件类型：默认10 身份证号码
        public String custCertNo; // 入网证件号码
        public String custAddr; // 入网证件地址
        public String accNbr; // 入网号码（要送当前办理的业务号码），宽带新装无需该节点
        public String regionAddr; // 所在省 / 市 / 县
        public String detailAddr; // 详细地址（装机地址）
        public String jthtNo; // 集团活体流水，接入方有能力接入集团情况，才需要提供
        public String openId; // 微信openId
        public String addrId; // 地址Id（宽带新装实时单需传值，调用5.15、5.16接口获取）
        public String exchId; // 支局Id（宽带新装实时单需传值，调用5.15、5.16接口获取）
        public String measureId; // 测量室Id（宽带新装实时单需传值，调用5.15、5.16接口获取）
        public String townFlag; // 城乡标识（宽带新装实时单需传值，调用5.15、5.16接口获取）
    }

    /**
     * 支付信息类
     */
    @Data
    public static class OrderPayInfo {
        public String ordPayType; // 支付类型 10、微信 11、支付宝 12、翼支付 13、银行卡 14、打入话费
        public String ordPayMethod; // 支付方法（宽带新装传11） 10、在线支付 11、先装后付 12、话费抵扣
        public String ordPayMoney; // 支付金额
        public String ordPayStatus; // 支付状态（1000：待支付 1100：已支付）
    }

    /**
     * 号卡订单收敛请求参数类
     */
    @Data
    public static class SynOrderInfoRequest {
        private String orderType; // 订单类型，28:新装天翼（实时），26:宽带新装(甩单)
        private String orderAmount; // 订购金额(分)
        private String openNo; // 第三方流水
        private String statusCd; // 流程环节(宽带新装预约单传1500，宽带新装实时单传3100)
        private String orderDate; // 受理时间yyyy-mm-dd HH:mm:ss
        private String orderArea; // 订单区域, 海南目前默认只有一个本地网460
        private OrderProdInst orderProdInst; // 订购的产品信息
        private OrderLogisticInfo orderLogisticInfo; // 物流信息
        private OrderBusiInfo orderBusiInfo; // 客户信息
        private OrderPayInfo orderPayInfo; // 支付信息
        private String busiScenarioCode; // 场景编码
        private String devStaffCode; // 发展工号
        private String devMobile; // 发展手机号
        private String remark; // 订单备注
    }

    /**
     * 号卡订单收敛返回结果类
     */
    @Data
    public static class SynOrderInfoResponse {
        private String resultCode; // 1000:成功 其他值：失败
        private String codeMessage; // 原因（失败时返回）
        private String orderCode; // 订单编码（成功时返回）
        private String orderSerialNo; // 外系统单号（代理商不需要）
        private String preOrderNo; // 外系统单号（代理商不需要）
    }
}
