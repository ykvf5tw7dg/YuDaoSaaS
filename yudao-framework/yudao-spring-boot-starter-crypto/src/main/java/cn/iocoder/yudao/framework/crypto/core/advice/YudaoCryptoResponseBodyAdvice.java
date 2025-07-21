package cn.iocoder.yudao.framework.crypto.core.advice;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.crypto.AesUtils;
import cn.iocoder.yudao.framework.common.util.crypto.RsaUtils;
import cn.iocoder.yudao.framework.crypto.config.YudaoCryptoProperties;
import cn.iocoder.yudao.framework.crypto.core.annotation.ApiCrypto;
import cn.iocoder.yudao.framework.crypto.core.enums.Algorithm;
import com.alibaba.fastjson.JSON;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@Slf4j
@ControllerAdvice
public class YudaoCryptoResponseBodyAdvice<T> implements ResponseBodyAdvice<CommonResult<T>> {

  @Resource private YudaoCryptoProperties cryptoProperties;

  @Override
  @SuppressWarnings("ALL")
  public boolean supports(
      MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
    return returnType.hasMethodAnnotation(ApiCrypto.class);
  }

  @Override
  @SuppressWarnings("ALL")
  public CommonResult<T> beforeBodyWrite(
          CommonResult<T> body,
      MethodParameter returnType,
      MediaType selectedContentType,
      Class<? extends HttpMessageConverter<?>> selectedConverterType,
      ServerHttpRequest request,
      ServerHttpResponse response) {
    if (body == null) {
      return body;
    }

    ApiCrypto anno = returnType.getMethodAnnotation(ApiCrypto.class);
    if (!cryptoProperties.isEnabled() || (anno == null || !anno.encrypt())) {
      return body;
    }
    Object data = body.getData();
    if (data == null) {
      return body;
    }

    log.info("加密前返回数据：{}", data);
    String jsonData = JSON.toJSONString(data);
    String encryptData;
    try {
      Algorithm algorithm = anno.algorithm();
      switch (algorithm) {
        case RSA -> encryptData = RsaUtils.encrypt(jsonData, cryptoProperties.getPublicKey());
        case AES -> encryptData = AesUtils.encrypt(jsonData, cryptoProperties.getPublicKey(), cryptoProperties.getPrivateKey());
        default ->
            throw new IllegalArgumentException("Unsupported encryption algorithm: " + algorithm);
      }
    } catch (Exception e) {
      log.error("Encryption failed", e);
      body.setCode(500);
      body.setMsg("Encryption failed");
      body.setData(null);
      return body;
    }
    log.info("加密后返回数据：{}", encryptData);
    body.setData((T) encryptData);
    return body;
  }
}
