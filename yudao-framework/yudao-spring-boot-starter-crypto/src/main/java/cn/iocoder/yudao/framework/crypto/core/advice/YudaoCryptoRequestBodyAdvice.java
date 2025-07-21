package cn.iocoder.yudao.framework.crypto.core.advice;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.crypto.AesUtils;
import cn.iocoder.yudao.framework.common.util.crypto.RsaUtils;
import cn.iocoder.yudao.framework.crypto.config.YudaoCryptoProperties;
import cn.iocoder.yudao.framework.crypto.core.annotation.ApiCrypto;
import cn.iocoder.yudao.framework.crypto.core.enums.Algorithm;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdviceAdapter;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;

/**
 * 参数解密
 *
 * @author baoquan.yang
 */
@Slf4j
@ControllerAdvice
public class YudaoCryptoRequestBodyAdvice extends RequestBodyAdviceAdapter {

  @Resource private YudaoCryptoProperties cryptoProperties;

  @Override
  @SuppressWarnings("ALL")
  public boolean supports(
      MethodParameter methodParameter,
      Type targetType,
      Class<? extends HttpMessageConverter<?>> converterType) {
    return methodParameter.hasMethodAnnotation(ApiCrypto.class);
  }

  @Override
  @SuppressWarnings("ALL")
  public HttpInputMessage beforeBodyRead(
      HttpInputMessage inputMessage,
      MethodParameter parameter,
      Type targetType,
      Class<? extends HttpMessageConverter<?>> converterType)
      throws IOException {
    // 使用 StreamUtils 安全读取整个 body 内容
    byte[] body = StreamUtils.copyToByteArray(inputMessage.getBody());
    String encodeStr = new String(body, StandardCharsets.UTF_8);

    ApiCrypto annotation = parameter.getMethodAnnotation(ApiCrypto.class);
    String decrypt = "";
    byte[] inputMessageBytes = body;
    HttpHeaders headers = inputMessage.getHeaders();
    if (cryptoProperties.isEnabled()
            && StrUtil.isNotBlank(encodeStr)
            && (annotation != null && annotation.decrypt())) {
      log.info("解密前请求参数：{}", encodeStr);
      Algorithm algorithm = annotation.algorithm();
      decrypt =
          switch (algorithm) {
            case RSA -> RsaUtils.decrypt(encodeStr, cryptoProperties.getPrivateKey());
            case AES -> AesUtils.decrypt(encodeStr, cryptoProperties.getPrivateKey(), cryptoProperties.getPublicKey());
            default ->
                throw new IllegalArgumentException("Unsupported crypto algorithm: " + algorithm);
          };
      inputMessageBytes = decrypt.getBytes(StandardCharsets.UTF_8);
      log.info("解密后请求参数：{}", decrypt);
    }

    final ByteArrayInputStream inputStream = new ByteArrayInputStream(inputMessageBytes);
    return new HttpInputMessage() {
      @Override
      public InputStream getBody() throws IOException {
        return inputStream;
      }

      @Override
      public HttpHeaders getHeaders() {
        return headers;
      }
    };
  }
}
