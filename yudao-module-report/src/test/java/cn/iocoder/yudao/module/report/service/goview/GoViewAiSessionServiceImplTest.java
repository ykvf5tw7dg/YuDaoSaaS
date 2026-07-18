package cn.iocoder.yudao.module.report.service.goview;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GoViewAiSessionServiceImplTest {

    @Test
    void shouldNotLetGlobalTokenLimitTruncateScreenGeneration() {
        assertEquals(8000, GoViewAiSessionServiceImpl.resolveMaxTokens(2048, 8000));
        assertEquals(12000, GoViewAiSessionServiceImpl.resolveMaxTokens(12000, 8000));
    }

    @Test
    void shouldExposeSafeJsonTruncationMessage() {
        assertEquals("模型返回的 JSON 不完整，请重试或选择支持更长输出的模型",
                GoViewAiSessionServiceImpl.friendlyAiError(
                        new IllegalStateException("Unexpected end-of-input in field name")));
    }
}
