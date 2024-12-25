package cn.iocoder.yudao.module.haoka.api.guangdong.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5Utils {

    /**
     * 生成 MD5 哈希值
     *
     * @param data 输入的字符串
     * @return 32 位的 MD5 哈希值（小写）
     */
    public static String md5Digest(String data) {
        try {
            // 获取 MD5 实例
            MessageDigest md = MessageDigest.getInstance("MD5");
            // 将输入字符串转换为字节数组
            byte[] inputBytes = data.getBytes();
            // 计算 MD5 哈希值
            byte[] hashBytes = md.digest(inputBytes);
            // 将字节数组转换为十六进制字符串
            return bytesToHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }

    /**
     * 将字节数组转换为十六进制字符串
     *
     * @param bytes 字节数组
     * @return 十六进制字符串
     */
    private static String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    // 测试方法
    public static void main(String[] args) {
        String data = "Hello, World!";
        String sign = MD5Utils.md5Digest(data);
        System.out.println("MD5: " + sign);
    }
}
