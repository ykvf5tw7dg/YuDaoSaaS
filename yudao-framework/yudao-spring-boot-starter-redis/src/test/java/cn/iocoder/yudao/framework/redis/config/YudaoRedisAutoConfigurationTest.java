package cn.iocoder.yudao.framework.redis.config;

import lombok.Data;
import lombok.experimental.Accessors;
import org.junit.jupiter.api.Test;
import org.springframework.data.redis.serializer.RedisSerializer;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class YudaoRedisAutoConfigurationTest {

    @Test
    void buildRedisSerializer_shouldKeepTypeInfoWhenDeserializeAsObject() {
        RedisSerializer<?> serializer = YudaoRedisAutoConfiguration.buildRedisSerializer();
        RedisRoundTripValue source = new RedisRoundTripValue()
                .setId(100L)
                .setName("boot4")
                .setCreateTime(LocalDateTime.of(2026, 5, 7, 11, 15, 0));

        byte[] bytes = serialize(serializer, source);
        Object result = serializer.deserialize(bytes);

        RedisRoundTripValue value = assertInstanceOf(RedisRoundTripValue.class, result);
        assertEquals(source, value);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static byte[] serialize(RedisSerializer serializer, Object value) {
        return serializer.serialize(value);
    }

    @Data
    @Accessors(chain = true)
    static class RedisRoundTripValue {

        private Long id;

        private String name;

        private LocalDateTime createTime;

    }

}
