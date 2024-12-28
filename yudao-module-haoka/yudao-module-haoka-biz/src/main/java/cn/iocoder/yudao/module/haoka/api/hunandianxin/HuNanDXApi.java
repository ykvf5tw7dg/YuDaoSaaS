package cn.iocoder.yudao.module.haoka.api.hunandianxin;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.util.Map;
import java.util.TreeMap;

public class HuNanDXApi {


    // 接口1、校验互联网卡下单资格_新(BPS)：chk.ordercheck.InternetCardQualifica
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.InternetCardQualificationResp>
    checkInternetCardQualification(HaiNanDxInfo.ConfigInfo config,
                                   HaiNanDxInfo.InternetCardQualificationParam param) throws Exception {
        return doExecute(config, "chk.ordercheck.InternetCardQualifica", null, param, HaiNanDxInfo.InternetCardQualificationResp.class);
    }

    // 接口2、同步订单信息给BPS：syn.orderinfo.SynJdServiceOrder
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SyncOrderResp>
    syncOrder(HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.SyncOrderParam param) throws Exception {
        return doExecute(config, "syn.orderinfo.SynJdServiceOrder", null, param, HaiNanDxInfo.SyncOrderResp.class);
    }

    // 接口3、查询BPS业务订单详情：qry.order.QryBpsOrderInfo
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryOrderResp>
    queryOrder(HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.QueryOrderParam param) throws Exception {
        return doExecute(config, "qry.order.QryBpsOrderInfo", null, param, HaiNanDxInfo.QueryOrderResp.class);
    }

    // 接口5、短信渠道短信验证码发送：push.sms.sendsmsCode
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SendSmsCodeResp>
    sendSmsCode(HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.SendSmsCodeParam param) throws Exception {
        return doExecute(config, "push.sms.sendsmsCode", null, param, HaiNanDxInfo.SendSmsCodeResp.class);
    }

    // 接口6、短信渠道下发短信验证码是否验证通过：push.sms.sendsmsCodeYz
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.VerifySmsCodeResp>
    verifySmsCode(HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.VerifySmsCodeParam param) throws Exception {
        return doExecute(config, "push.sms.sendsmsCodeYz", null, param, HaiNanDxInfo.VerifySmsCodeResp.class);
    }

    // 接口7、号码查询：qry.nmall.phoneNumberlList
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryPhoneNumberResp>
    queryPhoneNumber(HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.QueryPhoneNumberParam param) throws Exception {
        return doExecute(config, "qry.nmall.phoneNumberlList", "num.query.normalList", param, HaiNanDxInfo.QueryPhoneNumberResp.class);
    }

    // 接口8、占用号码：qry.nmall.possessPhoneNumber
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.PossessPhoneNumberResp>
    possessPhoneNumber(HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.PossessPhoneNumberParam param) throws Exception {
        return doExecute(config, "qry.nmall.possessPhoneNumber", param.getApiName(), param, HaiNanDxInfo.PossessPhoneNumberResp.class);
    }

    // 接口9、联系电话黑名单接口：getBlackDataByPhone
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.BlackListCheckResp>
    checkBlackList(HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.BlackListCheckParam param) throws Exception {
        return doExecute(config, "getBlackDataByPhone", null, param, HaiNanDxInfo.BlackListCheckResp.class);
    }

    // 通用 API 调用方法
    private static <T, R> HaiNanDxInfo.ResponseInfo<R>
    doExecute(HaiNanDxInfo.ConfigInfo config, String method, String apiName, T data, Class<R> rClass) throws Exception {
        JSONObject jsonObject = (JSONObject) JSON.toJSON(data);
        String calledApi = callApi(config, method, apiName, jsonObject);
        HaiNanDxInfo.ResponseInfo responseInfo = JSON.parseObject(calledApi, HaiNanDxInfo.ResponseInfo.class);

        JSONObject result = responseInfo.getResult();
        HaiNanDxInfo.ResponseInfo<R> objectResponseInfo = new HaiNanDxInfo.ResponseInfo<>();

        if (result != null) {
            R dataInfo = result.toJavaObject(rClass);
            objectResponseInfo.setData(dataInfo);
        }
        return objectResponseInfo;
    }

    // 通用 API 调用方法
    private static String callApi(HaiNanDxInfo.ConfigInfo config, String method, String apiName, JSONObject data) throws Exception {
        // 生成签名
        String sign = genSignFromMap(data, config.getSecret());

        // 构建请求体
        Map<String, Object> requestBody = new TreeMap<>();
        requestBody.put("access_token", config.getAccessToken());
        requestBody.put("method", method);
        requestBody.put("version", "1.0");
        requestBody.put("content", data);
        requestBody.put("sign", sign);
        if (apiName != null) {
            requestBody.put("apiName", apiName);
        }

        // 发送 HTTP 请求
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost httpPost = new HttpPost(config.getBaseUrl());
            httpPost.setHeader("Content-Type", "application/json; charset=UTF-8");
            httpPost.setEntity(new StringEntity(new ObjectMapper().writeValueAsString(requestBody)));
            return EntityUtils.toString(httpClient.execute(httpPost).getEntity());
        }
    }

    // 生成签名
    private static String genSignFromMap(JSONObject data, String seckey) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> mapBody = mapper.readValue(data.toString(), Map.class);
        Map<String, String> params = (Map<String, String>) mapBody.get("data");

        Map<String, String> map = new TreeMap<String, String>();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (entry.getValue() == null || entry.getValue().isEmpty()) {
                continue;
            }
            if (!entry.getKey().equals("sign")) {
                map.put(entry.getKey(), entry.getValue());
            }
        }

        StringBuffer sb = new StringBuffer();
        int index = 0;
        for (String _key : map.keySet()) {
            if (index != 0) {
                sb.append("&");
            }
            sb.append(_key);
            sb.append("=");
            sb.append(map.get(_key));
            index++;
        }

        sb.append("&key=").append(seckey);
        return MD5Utils.md5Digest(sb.toString()).toLowerCase();
    }
}
