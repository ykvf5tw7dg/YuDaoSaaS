package cn.iocoder.yudao.module.haoka.api.liantong;

import cn.iocoder.yudao.module.haoka.api.liantong.client.ZopClient;
import cn.iocoder.yudao.module.haoka.api.liantong.client.ZopHttpClient;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingNumSelectRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingNumSelectResponse;
import com.alibaba.fastjson.JSONObject;

public class LianTongApiUtil {
    public static final String KEY_appCode = "appCode";
    public static final String KEY_hmac = "hmac";
    public static final String KEY_aes = "aes";

    public static final String KEY_reqUrl = "reqUrl";

    public static final String KEY_msgChannel = "msgChannel";

    public static final String KEY_channel = "channel";

    public static ZopClient getClient( String reqUrl,String appCode ,String hmac,String aes){
//        String appCode = "1A2715D230724895AFB318FE8919244A";
//        String hmac = "wi/iBAuOWhfn63nEw8/yi2g1kypvdc1X7qt901z1G+uZN2JzdW0SwsxBwYDGYBDW+etr2i4V/rLpXp5yQb9BBg==";
//        String aes = "uH6eH0iGoFsgsfOHOF/kUw==";

       return new ZopHttpClient(reqUrl,appCode, hmac, aes);
    }
    public static void main(String[] args) {

        //  ZOP权限信息
        // 测试APPCODE: 36F4FB0764884970939A8962AAAED993
        // 测试HMACMD5: RIgp8DurFh1hIUOmqHTCcuK7G7GuoUQc0SP1WhasUh5ZwNHFGBPpc7ZvinlSzNAqeqMOc1Nf+FrVh2hMJEszeQ==
        // 测试AES: M5E1i/s1u4BWsocqG7zC3Q==

        // String appCode = "36F4FB0764884970939A8962AAAED993";
        // String hmac = "RIgp8DurFh1hIUOmqHTCcuK7G7GuoUQc0SP1WhasUh5ZwNHFGBPpc7ZvinlSzNAqeqMOc1Nf+FrVh2hMJEszeQ==";
        // String aes = "M5E1i/s1u4BWsocqG7zC3Q==";

        // 生产APPCODE: 1A2715D230724895AFB318FE8919244A
        // 生产HMACMD5: wi/iBAuOWhfn63nEw8/yi2g1kypvdc1X7qt901z1G+uZN2JzdW0SwsxBwYDGYBDW+etr2i4V/rLpXp5yQb9BBg==
        // 生产AES: uH6eH0iGoFsgsfOHOF/kUw==
        // 消息获取接口msgChannel: mass


        String appCode = "1A2715D230724895AFB318FE8919244A";
        String hmac = "wi/iBAuOWhfn63nEw8/yi2g1kypvdc1X7qt901z1G+uZN2JzdW0SwsxBwYDGYBDW+etr2i4V/rLpXp5yQb9BBg==";
        String aes = "uH6eH0iGoFsgsfOHOF/kUw==";
String reqUrl = "http://cd.10010.com/zop/";
//        ZopClient zopClient = new ZopHttpClient(appCode, hmac, aes);
        ZopClient zopClient = LianTongApiUtil.getClient(reqUrl, appCode, hmac, aes);

        KingNumSelectRequest request = new KingNumSelectRequest();

        request.setProvinceCode("36");
        request.setCityCode("470");
        request.setQryType("02");
        request.setSearchCategory("1");
        request.setGoodsId("363212082744");
        request.setAmounts("10");
        KingNumSelectResponse response = zopClient.execute(request);
        System.out.println("response=" + JSONObject.toJSONString(response));
    }
}
