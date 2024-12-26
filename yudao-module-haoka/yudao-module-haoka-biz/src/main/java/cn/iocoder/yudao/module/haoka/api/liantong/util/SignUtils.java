package cn.iocoder.yudao.module.haoka.api.liantong.util;

import cn.iocoder.yudao.module.haoka.api.liantong.model.common.ReqHeadBean;

import java.security.SecureRandom;

/**
 * 签名生成工具类
 *
 * @author yandq
 * @since 2022-03-28
 */
public class SignUtils {

    public static String makeSign(ReqHeadBean req, String appCode, String hmac) throws Exception {
        StringBuilder str = new StringBuilder();
        str.append("appCode").append(appCode)
                .append("timestamp").append(req.getTimestamp())
                .append("uuid").append(req.getUuid())
                .append(hmac);
        return SecurityUtils.sign(hmac, str.toString());
    }

    private static String getRandomNum() {
        SecureRandom secureRandom = new SecureRandom();
        long longNo = secureRandom.nextLong();
        int orderNoLength = 11;
        String strNo = String.format("%0" + orderNoLength + "d", Math.abs(longNo));
        if (strNo.length() > orderNoLength) {
            strNo = strNo.substring(0, orderNoLength);
        }
        return strNo;
    }
}
