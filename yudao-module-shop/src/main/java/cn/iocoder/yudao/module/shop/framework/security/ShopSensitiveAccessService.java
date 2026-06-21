package cn.iocoder.yudao.module.shop.framework.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.Base64;
import java.util.UUID;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_SENSITIVE_ACCESS_DENIED;

@Service
public class ShopSensitiveAccessService {

    @Value("${shop.security.sensitive-password}")
    private String sensitivePassword;

    private static final Duration TOKEN_TTL = Duration.ofMinutes(30);

    public void validate(String password) {
        if (!StringUtils.hasText(password) || !password.equals(sensitivePassword)) {
            throw exception(SHOP_SENSITIVE_ACCESS_DENIED);
        }
    }

    public String issueToken(String password) {
        validate(password);
        long expiresAt = System.currentTimeMillis() + TOKEN_TTL.toMillis();
        String payload = expiresAt + ":" + UUID.randomUUID();
        return base64Url(payload) + "." + sign(payload);
    }

    public void validateAccess(String password, String token) {
        if (StringUtils.hasText(token)) {
            validateToken(token);
            return;
        }
        validate(password);
    }

    public void validateToken(String token) {
        if (!StringUtils.hasText(token) || !token.contains(".")) {
            throw exception(SHOP_SENSITIVE_ACCESS_DENIED);
        }
        String[] parts = token.split("\\.", 2);
        String payload = fromBase64Url(parts[0]);
        if (!MessageDigest.isEqual(sign(payload).getBytes(StandardCharsets.UTF_8),
                parts[1].getBytes(StandardCharsets.UTF_8))) {
            throw exception(SHOP_SENSITIVE_ACCESS_DENIED);
        }
        String[] payloadParts = payload.split(":", 2);
        long expiresAt;
        try {
            expiresAt = payloadParts.length == 2 ? Long.parseLong(payloadParts[0]) : 0L;
        } catch (NumberFormatException ex) {
            throw exception(SHOP_SENSITIVE_ACCESS_DENIED);
        }
        if (payloadParts.length != 2 || expiresAt < System.currentTimeMillis()) {
            throw exception(SHOP_SENSITIVE_ACCESS_DENIED);
        }
    }

    private String sign(String payload) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(sensitivePassword.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return Base64.getUrlEncoder().withoutPadding()
                    .encodeToString(mac.doFinal(payload.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception ex) {
            throw new IllegalStateException("sign sensitive token failed", ex);
        }
    }

    private String base64Url(String payload) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(payload.getBytes(StandardCharsets.UTF_8));
    }

    private String fromBase64Url(String payload) {
        try {
            return new String(Base64.getUrlDecoder().decode(payload), StandardCharsets.UTF_8);
        } catch (Exception ex) {
            throw exception(SHOP_SENSITIVE_ACCESS_DENIED);
        }
    }

}
