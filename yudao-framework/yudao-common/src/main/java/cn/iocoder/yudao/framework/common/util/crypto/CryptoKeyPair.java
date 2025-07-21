package cn.iocoder.yudao.framework.common.util.crypto;

import lombok.Data;

@Data
public class CryptoKeyPair {

  /**  AES->key, RSA->publicKey */
  private String publicKey;

  /** AES->iv, RSA->privateKey */
  private String privateKey;
}
