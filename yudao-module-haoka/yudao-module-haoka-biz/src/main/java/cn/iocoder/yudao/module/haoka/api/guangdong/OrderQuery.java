package cn.iocoder.yudao.module.haoka.api.guangdong;

import java.net.URLEncoder;
import java.util.Base64;

import com.mashape.unirest.http.Unirest;


public class OrderQuery {
 
	public static int idSn = 0;

	public static void main(String[] args) throws Exception {
		
        String publicKey = 
                "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAok8DnvM2OBwtzNoJb4nA" +
                "jn4lgCkSxLyRw5lLiUfsi+40h00CGAC1arvbinTTbtrSnm4YDYlaJwveiOeDKdk0" +
                "f2Yglb/8loEbNTqb1OqNxUeM1wYLRBXvAkkZ5fZllajWzFMkoNU/JQ4+T8sMATxm" +
                "1d1XRcgM6zlgVwX6siDoLZ5Dm23CTS7SXhyMLtS9cgLefHcOckPQyXoB/IJqb0K1" +
                "P0Sk0PE1OSRzpsI9JVzhsSW164fwYpxEbygj9O9JAmAszixwItt2j5zLJ6zRnK3R" +
                "OrcAVMN/vpXTN2dCLGZXQrsTK9sAWASzIWTiQRzmnwxsQY7y4u2h+k41n8Z5tw03" +
                "wwIDAQAB";
        
		
		String data = "{\"route\":\"赋能平台订单查询\",\"代理商账号\":\"v-hzs\",\"使用人证件号\":\"440000000000000000\",\"使用人姓名\":\"黄先生\",\"订单编码\":\"211012093958di4pw44t\"}";
		
		String eurl_data = URLEncoder.encode(data, "UTF-8");
		System.out.println(eurl_data);
		String url_data = "data="+eurl_data;
        // 获得md5串
        String sign = MD5Utils.md5Digest(url_data);
        // 获得小写md5串
        sign = sign.toLowerCase();
        System.out.println(sign);
        // RSA加密
        byte[] encodedData = RSAUtils.encryptByPublicKey(sign, publicKey);
        sign = Base64.getEncoder().encodeToString(encodedData);
        System.out.println("签名："+sign);
        //去除换行
        sign = sign.replaceAll("\\r|\\n", "");
        System.out.println("签名2  ："+sign);
		try {
			com.mashape.unirest.http.HttpResponse<String> response = Unirest.get(" https://applet.mini189.cn/pgprod/query/query-order-info?"+url_data)
					  .header("Content-Type", "application/json")
					  .header("X-Sign", sign)
					  .asString();
			System.out.println("调用下单接口[https://applet.mini189.cn/dev/query/query-order-info]入参："+data);
			System.out.println(" 返回："+response.getStatus()+response.getBody());
		} catch (Exception e) {
			System.out.println("调用下单接口异常"+e.getMessage());
		}
	}
}
