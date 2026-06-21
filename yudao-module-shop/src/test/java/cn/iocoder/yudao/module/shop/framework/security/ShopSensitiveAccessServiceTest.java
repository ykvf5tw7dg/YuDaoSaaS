package cn.iocoder.yudao.module.shop.framework.security;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShopSensitiveAccessServiceTest {

    private ShopSensitiveAccessService sensitiveAccessService;

    @BeforeEach
    void setUp() {
        sensitiveAccessService = new ShopSensitiveAccessService();
        ReflectionTestUtils.setField(sensitiveAccessService, "sensitivePassword", "2026");
    }

    @Test
    void validate_passesWhenPasswordMatches() {
        assertDoesNotThrow(() -> sensitiveAccessService.validate("2026"));
    }

    @Test
    void validate_rejectsWhenPasswordMissingOrWrong() {
        assertThrows(ServiceException.class, () -> sensitiveAccessService.validate(null));
        assertThrows(ServiceException.class, () -> sensitiveAccessService.validate("wrong"));
    }

    @Test
    void token_passesAfterIssuedByPassword() {
        String token = sensitiveAccessService.issueToken("2026");

        assertDoesNotThrow(() -> sensitiveAccessService.validateToken(token));
        assertThrows(ServiceException.class, () -> sensitiveAccessService.validateToken("bad-token"));
    }

    @Test
    void token_rejectsMalformedSignedPayloadAsAccessDenied() {
        String payload = "not-a-time:token-id";
        String signature = ReflectionTestUtils.invokeMethod(sensitiveAccessService, "sign", payload);
        String token = ReflectionTestUtils.invokeMethod(sensitiveAccessService, "base64Url", payload) + "." + signature;

        assertThrows(ServiceException.class, () -> sensitiveAccessService.validateToken(token));
    }

}
