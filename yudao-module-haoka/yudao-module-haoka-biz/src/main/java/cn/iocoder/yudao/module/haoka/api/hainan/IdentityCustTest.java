package cn.iocoder.yudao.module.haoka.api.hainan;


import cn.iocoder.yudao.module.haoka.api.hainan.bean.IdentityCustReqParam;
import cn.iocoder.yudao.module.haoka.api.hainan.bean.ReqHeadBean;
import cn.iocoder.yudao.module.haoka.api.hainan.bean.ReqObj;
import cn.iocoder.yudao.module.haoka.api.hainan.tools.SecurityTool;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import okhttp3.*;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.logging.SimpleFormatter;

/**
 * interface:客户资料校验和身份证认证
 * @author magic 2020/1/1.
 */
public class IdentityCustTest {

    //测试环境-配置参数
    private static final String URL = "http://demo.mall.10010.com:8104/zop/king/identity/cust/v1"; 
    private static final String APP_CODE = "管理员提供-测试编码";
    private static final String HMAC = "管理员提供-测试编码";
    private static final String AES = "管理员提供-测试编码";

    //生产环境-配置参数
    // private static final String URL = "http://123.125.96.156/zop/king/identity/cust/v1";
    // private static final String APP_CODE = "管理员提供-生产编码";
    // private static final String HMAC = "管理员提供-生产编码";
    // private static final String AES = "管理员提供-生产编码";

    @Test
    public void test1() throws Exception {
        JSONObject baseReq = new JSONObject();
        baseReq.put("appCode",APP_CODE);
        ReqObj obj = new ReqObj();
        ReqHeadBean head = new ReqHeadBean();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        String format = simpleDateFormat.format(new Date());
        head.setTimestamp(format);
        head.setUuid(String.valueOf(UUID.randomUUID()));
        head.setSign(makeSign(head,APP_CODE));
        obj.setHead(head);

        IdentityCustReqParam body = new IdentityCustReqParam();
        //身份证信息
        body.setCertName("王二");
        body.setCertNum("111111111111111111");
        //新选号码归属省市编码，见基础数据-号码省市编码（固定2位和3位编码，不要和收货地址省市区编码混淆）
        body.setProvince("11");
        body.setCity("110");
        obj.setBody(body);

        //reqObj节点需要加密时
        baseReq.put("reqObj", SecurityTool.encrypt(AES, JSON.toJSONString(obj)));

        System.out.println("请求报文："+ JSON.toJSONString(baseReq));
        MediaType json  = MediaType.parse("application/json; charset=utf-8");
        OkHttpClient client = new OkHttpClient.Builder()
                .readTimeout(10, TimeUnit.SECONDS)
                .build();
        RequestBody requestBody = RequestBody.create(json, JSON.toJSONString(baseReq));
        Request request = new Request.Builder()
                .url(URL)
                .post(requestBody)
                .build();
        Response response = client.newCall(request).execute();
        Map rspMap = JSON.parseObject(response.body().string());
        System.out.println("返回报文："+ JSON.toJSONString(rspMap));
    }

    public String makeSign (ReqHeadBean req,String appCode) throws Exception {
        StringBuffer sb = new StringBuffer();
        //appCode+head节点（除sign节点,字母升序）+hmac密钥
        sb.append("appCode").append(appCode)
                .append("timestamp").append(req.getTimestamp())
                .append("uuid").append(req.getUuid())
                .append(HMAC);
        return SecurityTool.


                sign(HMAC,sb.toString());
    }
}
