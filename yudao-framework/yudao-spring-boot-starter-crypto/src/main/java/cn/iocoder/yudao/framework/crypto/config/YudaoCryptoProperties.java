package cn.iocoder.yudao.framework.crypto.config;

import cn.iocoder.yudao.framework.crypto.core.enums.Algorithm;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "yudao.crypto")
public class YudaoCryptoProperties {

  /** 是否启用 */
  private boolean enabled;

  /** 加密算法：RSA，AES */
  private Algorithm algorithm;

  /** RSA 私钥，AES 密钥*/
  private String privateKey;

  /** RSA 公钥，AES iv向量 */
  private String publicKey;
}
