package cn.iocoder.yudao.module.haoka.api.guangdong.inner;

import com.alibaba.fastjson.JSON;
import lombok.Data;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Data
public class GdOrderQueryRequestParam {
    private String route = "赋能平台订单查询";
    private String agentAccount = "v-hzs";
    private String userIDNumber = "440000000000000000";
    private String userName = "黄A先生A";
    private String orderCode = "211012093958di4pw44t";

    public String toBeforeSignStr() {
       Map<String, String> map = new HashMap<>(5);
        map.put("route", route);
        map.put("代理商账号", agentAccount);
        map.put("使用人证件号", userIDNumber);
        map.put("使用人姓名", userName);
        map.put("订单编码", orderCode);
        String jsonString = JSON.toJSONString(map);
        return "data=" +URLEncoder.encode( jsonString, StandardCharsets.UTF_8);
    }

    public String getSign(String publicKey) throws Exception {
        String beforeSignStr = this.toBeforeSignStr();
        return GdDxApiSign.sign(beforeSignStr, publicKey);
    }
}
