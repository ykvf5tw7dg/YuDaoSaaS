package cn.iocoder.yudao.framework.common.util.notice.dd;

import cn.iocoder.yudao.framework.common.util.notice.builder.DDLinkMessageBuilder;
import cn.iocoder.yudao.framework.common.util.notice.builder.DDMarkdownMessageBuilder;
import cn.iocoder.yudao.framework.common.util.notice.builder.DDTextMessageBuilder;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * 钉钉机器人工具类，支持发送 text、markdown、link 等类型消息，并支持 @ 指定成员或所有人
 */
@Slf4j
public class DDRobotUtils {

    private static final String DD_ROBOT_URL = "https://oapi.dingtalk.com/robot/send?access_token=";
    private static final String CONTENT_TYPE_JSON = "application/json";
    /**
     * 发送文本消息（支持 @）
     */
    public static boolean sendTextMessage(String accessToken,
                                          String secret,
                                          DDTextMessageBuilder builder) {

        return sendMessage(accessToken, secret, builder.build());
    }

    /**
     * 发送链接消息
     */
    public static boolean sendLinkMessage(String accessToken, String secret, DDLinkMessageBuilder builder) {

        return sendMessage(accessToken, secret, builder.build());
    }

    /**
     * 发送Markdown消息（支持 @）
     */
    public static boolean sendMarkdownMessage(String accessToken, String secret,
                                              DDMarkdownMessageBuilder builder) {
        return sendMessage(accessToken, secret, builder.build());
    }

    /**
     * 实际发送消息的方法
     */
    private static boolean sendMessage(String accessToken, String secret, Map<String, Object> message) {
        String jsonInputString = "";
        try {
            URL url = getSignUrl(accessToken, secret);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setConnectTimeout(5000); // 连接超时时间
            conn.setReadTimeout(5000);    // 读取超时时间
            conn.setRequestProperty("Content-Type", CONTENT_TYPE_JSON);
            jsonInputString = JSON.toJSONString(message);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
            int code = conn.getResponseCode();
            String responseBody = getResponseMessage(conn);
            log.info("钉钉机器人发送消息返回状态码: {}, 返回内容: {}", code, responseBody);
            return code == 200;
        } catch (Exception e) {
            log.error("钉钉机器人发送消息失败，access_token={}, message={}", accessToken, jsonInputString, e);
            return false;
        }
    }
    private static String getResponseMessage(HttpURLConnection conn) throws IOException {
        try (InputStream is = conn.getInputStream();
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            return response.toString();
        }
    }
    /**
     * 获取带签名的请求地址
     */
    private static URL getSignUrl(String accessToken, String secret) throws Exception {
        Long timestamp = System.currentTimeMillis();
        String stringToSign = timestamp + "\n" + secret;
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        byte[] signData = mac.doFinal(stringToSign.getBytes(StandardCharsets.UTF_8));
        String sign = URLEncoder.encode(new String(Base64.encodeBase64(signData)), StandardCharsets.UTF_8);
        return new URL(DD_ROBOT_URL + accessToken + "&timestamp=" + timestamp + "&sign=" + sign);
    }
}
