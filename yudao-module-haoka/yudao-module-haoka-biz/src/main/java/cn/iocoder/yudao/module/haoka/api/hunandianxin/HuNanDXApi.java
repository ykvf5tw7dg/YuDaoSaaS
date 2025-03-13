package cn.iocoder.yudao.module.haoka.api.hunandianxin;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.util.EntityUtils;

import javax.net.ssl.SSLContext;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.TreeMap;

@Slf4j
public class HuNanDXApi {

    // 接口1、校验互联网卡下单资格_新(BPS)：chk.ordercheck.InternetCardQualifica
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.InternetCardQualificationResp>
    checkInternetCardQualification(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config,
                                   HaiNanDxInfo.InternetCardQualificationParam param) throws Exception {
        return doExecute(logVO, config, "chk.ordercheck.InternetCardQualifica", param, HaiNanDxInfo.InternetCardQualificationResp.class);
    }

    // 接口2、同步订单信息给BPS：syn.orderinfo.SynJdServiceOrder
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SyncOrderResp>
    syncOrder(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.SyncOrderParam param) throws Exception {
        return doExecute(logVO, config, "syn.orderinfo.SynJdServiceOrder", param, HaiNanDxInfo.SyncOrderResp.class);
    }

    // 接口3、查询BPS业务订单详情：qry.order.QryBpsOrderInfo
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryOrderResp>
    queryOrder(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.QueryOrderParam param) throws Exception {
        return doExecute(logVO, config, "qry.order.QryBpsOrderInfo", param, HaiNanDxInfo.QueryOrderResp.class);
    }

    // 接口5、短信渠道短信验证码发送：push.sms.sendsmsCode
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SendSmsCodeResp>
    sendSmsCode(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.SendSmsCodeParam param) throws Exception {
        return doExecute(logVO, config, "push.sms.sendsmsCode", param, HaiNanDxInfo.SendSmsCodeResp.class);
    }

    // 接口6、短信渠道下发短信验证码是否验证通过：push.sms.sendsmsCodeYz
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.VerifySmsCodeResp>
    verifySmsCode(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.VerifySmsCodeParam param) throws Exception {
        return doExecute(logVO, config, "push.sms.sendsmsCodeYz", param, HaiNanDxInfo.VerifySmsCodeResp.class);
    }

    // 接口7、号码查询：qry.nmall.phoneNumberlList
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryPhoneNumberResp>
    queryPhoneNumber(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config,
                     HaiNanDxInfo.NeedSignQueryParam<HaiNanDxInfo.QueryPhoneNumberParam> param) throws Exception {
        // 生成签名
        JSONObject jsonObject = (JSONObject) JSON.toJSON(param);
        // String sign = genSignFromMap(jsonObject, config.getSecret());
        // param.setSign(sign);
        param.setChannel(config.getChannel());
        // param.setTimestamp()
        return doExecute(logVO, config, "qry.nmall.phoneNumberlList", param, HaiNanDxInfo.QueryPhoneNumberResp.class);
    }

    public static void main(String[] args) throws Exception {
        HaiNanDxInfo.ConfigInfo configInfo =  new HaiNanDxInfo.ConfigInfo(
                "ZDNmMWQwZjMyMzUzZWE3OWNjYWE4NGZjMWMxY2M2OTA=","masqxmyyl","https://222.246.146.26:19443"
        );
        HaiNanDxInfo.NeedSignQueryParam<HaiNanDxInfo.QueryPhoneNumberParam> param = new HaiNanDxInfo.NeedSignQueryParam<>();
        HaiNanDxInfo.QueryPhoneNumberParam numberParam = new HaiNanDxInfo.QueryPhoneNumberParam();
        numberParam.setPageSize("10");
        numberParam.setCurrentPage("1");
        param.setData(numberParam);
        HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryPhoneNumberResp> query =
                HuNanDXApi.queryPhoneNumber(new SuperiorApiLogSaveReqVO(), configInfo, param);

        System.out.println(JSON.toJSONString(query));
    }

    // 接口8、占用号码：qry.nmall.possessPhoneNumber
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.PossessPhoneNumberResp>
    possessPhoneNumber(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config,
                       HaiNanDxInfo.NeedSignQueryParam<HaiNanDxInfo.PossessPhoneNumberParam> param) throws Exception {
        // 生成签名
//        JSONObject jsonObject = (JSONObject) JSON.toJSON(param);
//        String sign = genSignFromMap(jsonObject, config.getSecret());
//        param.setSign(sign);
        return doExecute(logVO, config, "qry.nmall.possessPhoneNumber", param, HaiNanDxInfo.PossessPhoneNumberResp.class);
    }

    // 接口9、联系电话黑名单接口：getBlackDataByPhone
    public static HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.BlackListCheckResp>
    checkBlackList(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config, HaiNanDxInfo.BlackListCheckParam param) throws Exception {
        return doExecute(logVO, config, "getBlackDataByPhone", param, HaiNanDxInfo.BlackListCheckResp.class);
    }

    // 通用 API 调用方法
    private static <T, R> HaiNanDxInfo.ResponseInfo<R>
    doExecute(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config, String method, T data, Class<R> rClass) throws Exception {
        JSONObject jsonObject = (JSONObject) JSON.toJSON(data);
        String calledApi = callApi(logVO, config, method, jsonObject);
        HaiNanDxInfo.ResponseInfo responseInfo = JSON.parseObject(calledApi, HaiNanDxInfo.ResponseInfo.class);

        JSONObject result = responseInfo.getResult();
        HaiNanDxInfo.ResponseInfo<R> objectResponseInfo = new HaiNanDxInfo.ResponseInfo<>();
        BeanUtils.copyProperties(responseInfo,objectResponseInfo);
        if (result != null) {
            R dataInfo = result.toJavaObject(rClass);
            objectResponseInfo.setData(dataInfo);
        }
        return objectResponseInfo;
    }

    private static CloseableHttpClient createHttpClientIgnoreSSL() throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
        // 创建信任所有证书的TrustStrategy
        TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;

        // 创建SSLContext，并使用信任所有证书的TrustManager
        SSLContext sslContext = SSLContextBuilder.create()
                .loadTrustMaterial(null, acceptingTrustStrategy)
                .build();

        // 创建SSLConnectionSocketFactory，忽略主机名验证
        SSLConnectionSocketFactory sslSocketFactory = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);

        // 创建HttpClient
        return HttpClients.custom()
                .setSSLSocketFactory(sslSocketFactory)
                .build();
    }

    // 通用 API 调用方法
    private static String callApi(final SuperiorApiLogSaveReqVO logVO, HaiNanDxInfo.ConfigInfo config, String method, JSONObject data) throws Exception {
        // 构建请求体
        Map<String, Object> requestBody = new TreeMap<>();
        requestBody.put("access_token", config.getAccessToken());
        requestBody.put("method", method);
        requestBody.put("version", "1.0");
        requestBody.put("content", data);

        // 发送 HTTP 请求
        try (CloseableHttpClient httpClient = createHttpClientIgnoreSSL()) {
            String baseUrl = config.getBaseUrl();
            logVO.setUrl(baseUrl);
            String jsonString = JSON.toJSONString(requestBody);
            logVO.setParam(jsonString);
            HttpPost httpPost = new HttpPost(baseUrl);
            httpPost.setHeader("Content-Type", "application/json; charset=UTF-8");
            httpPost.setEntity(new StringEntity(jsonString,"utf-8"));

            CloseableHttpResponse response = httpClient.execute(httpPost);
            String string = EntityUtils.toString(response.getEntity(),"utf-8");
            logVO.setResponse(JSON.toJSONString(string));
            httpClient.close();
            return string;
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
