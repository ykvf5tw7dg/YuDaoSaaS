package cn.iocoder.yudao.module.haoka.api.hainandianxin;

import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/**
 * @author LAIYONGMIN@FFCS.CN
 * @ClassName: UOPMD5Utils
 * @Description: MD5工具类
 * @date 2017年9月4日 上午9:57:15
 */
public class UopMD5Utils {

    /**
     * MD5 加密
     *
     * @param src
     * @return
     */
    public static String encryptByMD5(String src) {
        if (src == null) {
            return null;
        }
        try {
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            md5.update(src.getBytes());
            return byte2hex(md5.digest());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 二进制转十六进制
     *
     * @param b
     * @return
     */
    private static String byte2hex(byte[] b) {
        String hs = "";
        String stmp = "";
        for (int n = 0; n < b.length; n++) {
            stmp = (Integer.toHexString(b[n] & 0XFF));
            if (stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }
        }
        return hs.toUpperCase();
    }

    public static void main(String[] args) {
        String appCode = "nblh";
        String abilityCode = "checkWaistOrder";
        SimpleDateFormat dtf = new SimpleDateFormat("yyyyMMddHHmmss");
        String transactionId = appCode + abilityCode + dtf.format(new Date()) + UUID.randomUUID();
        String md5Key = "密钥";
        String uri = "/agent/openapi/waist/check";
        String body = "{\"cityCode\": \"002034001\",\"contactNumber\": \"15858333480\",\"countyCode\": \"002034001005\",\"custCertNo\": \"113405196802181122\",\"custName\": \"华云\",\"detailAddr\": \"广州塔大厦llq04s6d\",\"provinceCode\": \"002034\",\"saleNo\": \"1043\",\"supplierCode\": \"nxdx\"}";
        String origin = appCode + abilityCode + transactionId + md5Key + uri + body;
        System.out.println(origin);
        String sign1 = UopMD5Utils.encryptByMD5_utf8(origin).toLowerCase(Locale.ROOT);
        System.out.println(sign1);
    }


    /**
     * MD5 加密
     *
     * @param src
     * @return
     */
    public static String encryptByMD5_utf8(String src) {
        if (src == null) {
            return null;
        }
        try {
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            md5.update(src.getBytes("UTF-8"));
            return byte2hex(md5.digest());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 小程序支付生成MD5工具
     */
    private static class MD5Util {
        private static String byteArrayToHexString(byte b[]) {
            StringBuffer resultSb = new StringBuffer();
            for (int i = 0; i < b.length; i++) {
                resultSb.append(byteToHexString(b[i]));
            }
            return resultSb.toString();
        }

        private static String byteToHexString(byte b) {
            int n = b;
            if (n < 0) {
                n += 256;
            }
            int d1 = n / 16;
            int d2 = n % 16;
            return hexDigits[d1] + hexDigits[d2];
        }

        public static String MD5Encode(String origin, String charsetname) {
            String resultString = null;
            try {
                resultString = new String(origin);
                MessageDigest md = MessageDigest.getInstance("MD5");
                if (charsetname == null || "".equals(charsetname)) {
                    resultString = byteArrayToHexString(md.digest(resultString
                            .getBytes()));
                } else {
                    resultString = byteArrayToHexString(md.digest(resultString
                            .getBytes(charsetname)));
                }
            } catch (Exception exception) {
            }
            return resultString;
        }

        private static final String hexDigits[] = {"0", "1", "2", "3", "4", "5",
                "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};

    }

    public static String MD5min(String str) {
        String result = "";
        try {
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            md5.update((str).getBytes("UTF-8"));
            byte b[] = md5.digest();

            int i;
            StringBuffer buf = new StringBuffer("");

            for (int offset = 0; offset < b.length; offset++) {
                i = b[offset];
                if (i < 0) {
                    i += 256;
                }
                if (i < 16) {
                    buf.append("0");
                }
                buf.append(Integer.toHexString(i));
            }
            result = buf.toString();
            return result;
        } catch (Exception e) {
            return null;
        }

    }

}
