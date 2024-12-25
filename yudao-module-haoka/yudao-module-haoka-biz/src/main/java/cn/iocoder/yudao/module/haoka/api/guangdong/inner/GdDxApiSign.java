package cn.iocoder.yudao.module.haoka.api.guangdong.inner;


import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.api.guangdong.utils.MD5Utils;
import cn.iocoder.yudao.module.haoka.api.guangdong.utils.RSAUtils;
import com.alibaba.fastjson.JSON;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;

import java.util.Base64;
import java.util.Collections;


public class GdDxApiSign {



    public static String sign(String data, String publicKey) throws Exception {
        // 获得md5串
        String sign = MD5Utils.md5Digest(data);
        // 获得小写md5串
        sign = sign.toLowerCase();
        System.out.println(sign);
        // RSA加密
        byte[] encodedData = RSAUtils.encryptByPublicKey(sign, publicKey);
        sign = Base64.getEncoder().encodeToString(encodedData);
        System.out.println("签名："+sign);
        //去除换行
        sign = sign.replaceAll("[\\r\\n]", "");
        System.out.println("签名2  ："+sign);
        return  sign;
    }
}
