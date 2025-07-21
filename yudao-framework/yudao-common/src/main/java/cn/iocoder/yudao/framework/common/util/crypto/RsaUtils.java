package cn.iocoder.yudao.framework.common.util.crypto;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

/**
 * RSA 加密工具类
 *
 * @author baoquan.yang
 */
public class RsaUtils {

  private RsaUtils() {}

  /**
   * 生成公钥和私钥
   *
   * @return 密钥对
   */
  public static CryptoKeyPair generateKeyPair() {
    KeyPair pair = SecureUtil.generateKeyPair("RSA");
    PrivateKey privateKey = pair.getPrivate();
    PublicKey publicKey = pair.getPublic();

    byte[] privateKeyEncoded = privateKey.getEncoded();
    byte[] publicKeyEncoded = publicKey.getEncoded();

    // 把公钥和私钥的编码转换为BASE64
    String privateKeyBase64 = Base64.getEncoder().encodeToString(privateKeyEncoded);
    String publicKeyBase64 = Base64.getEncoder().encodeToString(publicKeyEncoded);

    return new CryptoKeyPair().setPrivateKey(privateKeyBase64).setPublicKey(publicKeyBase64);
  }

  /**
   * 公钥加密
   *
   * @param content 待加密 内容
   * @param publicKey 公钥
   * @return 加密后的内容
   */
  public static String encrypt(String content, String publicKey) {
    RSA rsa = new RSA(null, publicKey);
    return rsa.encryptBase64(content, KeyType.PublicKey);
  }

  /**
   * 私钥解密
   *
   * @param content 待解密内容
   * @param privateKey 私钥
   * @return 解密后的内容
   */
  public static String decrypt(String content, String privateKey) {
    RSA rsa = new RSA(privateKey, null);
    return rsa.decryptStr(content, KeyType.PrivateKey);
  }
}
