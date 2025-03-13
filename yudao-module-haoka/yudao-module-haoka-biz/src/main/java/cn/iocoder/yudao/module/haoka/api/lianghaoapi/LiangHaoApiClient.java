package cn.iocoder.yudao.module.haoka.api.lianghaoapi;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 接口调用工具类
 */
public class LiangHaoApiClient {



//    //
//    生产环境接口地址 http://ddkb.hfswcz.com/api/openapi/
//
//    平台名称   	美美靓号
//    代理商标识	meimeilianghao
//    秘钥		0fb47e1ab69a7fc236456ee32c53b773

    /**
     * 配置类（需根据实际信息填充）
     */
    @Data
    public static class Config {
        private String secretKey = "0fb47e1ab69a7fc236456ee32c53b773"; // 需联系管理员获取
        private String selectUrl = "https://ddkb.hfswcz.com/api/openapi/select";
        private String submitUrl = "https://ddkb.hfswcz.com/api/openapi/submit";
        private String queryUrl = "https://ddkb.hfswcz.com/api/openapi/query";
        private String agentMark = "meimeilianghao";
        private String platformName = "美美靓号";
    }

    /**
     * 请求参数基类（包含公共字段）
     */
    @Data
    public static abstract class BaseRequest {
        protected String sign;
        protected String timeStamp;
    }

    /**
     * 选号接口请求参数
     */
    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class SelectNumberRequest extends BaseRequest {
        private String agentMark;
        private String productCode;
        private String searchKey;
    }

    /**
     * 选号接口响应数据
     */
    @Data
    public static class SelectNumberResponse {
        private Integer code;
        private String msg;
        private List<PhoneNumberData> data;

        @Data
        public static class PhoneNumberData {
            private String serialNumber;
            private Integer monthFee;
            private Integer protocolTime;
            private String location;
        }
    }

    /**
     * 下单接口请求参数
     */
    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class SubmitOrderRequest extends BaseRequest {
        private String contactNumber;
        private String userName;
        private String idNumber;
        private String agentMark;
        private String productCode;
        private String serialNumber;
        private String province;
        private String city;
        private String area;
        private String address;
        private String apiNumber;
    }

    /**
     * 下单接口响应数据
     */
    @Data
    public static class SubmitOrderResponse {
        private Integer code;
        private String msg;
        private String sysOrderNo;
    }

    /**
     * 查询订单接口请求参数
     */
    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class QueryOrderRequest extends BaseRequest {
        private String sysOrderNo;
        private String agentMark;
        private String apiNumber;
    }

    /**
     * 查询订单接口响应数据
     */
    @Data
    public static class QueryOrderResponse {
        private Integer code;
        private String msg;
        private Integer orderStatus;
        private String reason;
        private String sysOrderNo;
        private String serialNumber;
        private String apiNumber;
        private String creatTime;
    }

    /**
     * 签名工具类
     */
    private static class SignUtil {
        /**
         * 生成签名
         */
        public static String generateSign(Object req, String secretKey) throws Exception {
            JSONObject params = JSON.parseObject(JSON.toJSONString(req));
            // 按字段名排序
            List<String> sortedKeys = new ArrayList<>(params.keySet());
            sortedKeys.sort(String::compareTo);

            // 拼接值
            StringBuilder sb = new StringBuilder();
            for (String key : sortedKeys) sb.append(params.get(key));
            sb.append(secretKey);

            // MD5加密
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(sb.toString().getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : digest) {
                hexString.append(String.format("%02X", b));
            }
            return hexString.toString();
        }

        /**
         * 生成时间戳
         */
        public static String generateTimestamp() {
            return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        }
    }

    /**
     * HTTP工具类
     */
    private static class HttpClientUtil {
        private static final ObjectMapper mapper = new ObjectMapper();

        public static <T> T post(String url, Object request, Class<T> responseType) throws IOException {
            HttpClient client = HttpClients.createDefault();
            HttpPost post = new HttpPost(url);
            post.setHeader("Content-Type", "application/json;charset=utf-8");
            String json = mapper.writeValueAsString(request);
            post.setEntity(new StringEntity(json, StandardCharsets.UTF_8));

            HttpResponse response = client.execute(post);
            String result = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
            return mapper.readValue(result, responseType);
        }
    }

    // -------------------- 接口调用方法 --------------------

    /**
     * 选号接口
     */
    public static SelectNumberResponse selectNumber(LiangHaoApiClient.Config config, SelectNumberRequest request) throws Exception {
        request.setTimeStamp(SignUtil.generateTimestamp());
        request.setSign(SignUtil.generateSign(JSON.parseObject(JSON.toJSONString(request)), config.getSecretKey()));
        request.setAgentMark(config.getAgentMark());
        return HttpClientUtil.post(config.getSelectUrl(), request, SelectNumberResponse.class);
    }

    /**
     * 下单接口
     */
    public static SubmitOrderResponse submitOrder(LiangHaoApiClient.Config config,SubmitOrderRequest request) throws Exception {
        request.setTimeStamp(SignUtil.generateTimestamp());
        request.setSign(SignUtil.generateSign(request, config.getSecretKey()));
        request.setAgentMark(config.getAgentMark());
        return HttpClientUtil.post(config.getSubmitUrl(), request, SubmitOrderResponse.class);
    }

    /**
     * 查询订单接口
     */
    public static QueryOrderResponse queryOrder(LiangHaoApiClient.Config config,QueryOrderRequest request) throws Exception {
        request.setTimeStamp(SignUtil.generateTimestamp());
        request.setSign(SignUtil.generateSign(request, config.getSecretKey()));
        request.setAgentMark(config.getAgentMark());
        return HttpClientUtil.post(config.getQueryUrl(), request, QueryOrderResponse.class);
    }

    // -------------------- 示例调用 --------------------
    public static void main(String[] args) throws Exception {
        LiangHaoApiClient.Config config = new LiangHaoApiClient.Config();
        // 示例：选号接口调用
        SelectNumberRequest selectReq = new SelectNumberRequest();
        selectReq.setAgentMark("meimeilianghao");
        selectReq.setProductCode("8C9909E8F1CE3D95");
        selectReq.setSearchKey("1221");
        SelectNumberResponse selectRes = selectNumber(config,selectReq);
        System.out.println("选号结果：" + selectRes);

        // 示例：下单接口调用
        SubmitOrderRequest submitReq = new SubmitOrderRequest();
        submitReq.setContactNumber("12345678910");
        submitReq.setUserName("周海彬");
        submitReq.setIdNumber("450821xxxxxxxxxxxx");
        submitReq.setAgentMark("meimeilianghao");
        submitReq.setProductCode("838D90200D0B0");
        submitReq.setSerialNumber("13026537852");
        submitReq.setProvince("广东");
        submitReq.setCity("广州市");
        submitReq.setArea("天河区");
        submitReq.setAddress("天河路228号");
        submitReq.setApiNumber("sd11221221");
        SubmitOrderResponse submitRes = submitOrder(config,submitReq);
        System.out.println("下单结果：" + submitRes);

        // 示例：查询订单接口调用
        QueryOrderRequest queryReq = new QueryOrderRequest();
        queryReq.setSysOrderNo("D202111021402373923341");
        queryReq.setAgentMark("meimeilianghao");
        QueryOrderResponse queryRes = queryOrder(config,queryReq);
        System.out.println("查询结果：" + queryRes);
    }
}
