package cn.iocoder.yudao.module.haoka.qetesh;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;

import static org.apache.commons.lang3.ObjectUtils.isNotEmpty;

/**
 * 允许进行特定是序列化和反序列化
 */
public class CustomizeDatabind {

    public static class EscapedOrListToString extends JsonDeserializer<List<String>> {

        @Override
        public List<String> deserialize(JsonParser p, DeserializationContext ctxt)
            throws IOException, JsonProcessingException {
            if (p.currentToken().isStructStart()) {
                //list
                return p.readValueAs(new TypeReference<List<String>>() {
                });
            } else {
                //string
                String valueAsString = p.getValueAsString();
                return JacksonHolder.objectMapper.readValue(valueAsString,
                    new TypeReference<List<String>>() {
                    });
            }
        }
    }

    public static class EpochMilliToLocalDateTime extends JsonSerializer<Long> {
        @Override
        public void serialize(Long value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            LocalDateTime localDateTime = Instant.ofEpochMilli(value).atZone(ZoneId.systemDefault()).toLocalDateTime();
            gen.writeString(localDateTime.toString());
        }
    }


    public static class StrToLongDeserializer extends JsonDeserializer<Long> {
        @Override
        public Long deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
            return Long.valueOf(p.getValueAsString());
        }
    }

    public static class LongToStrSerializer extends JsonSerializer<Long> {
        @Override
        public void serialize(Long value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            gen.writeString(String.valueOf(value));
        }
    }

    public static class TsStrDeserializer extends JsonDeserializer<Timestamp> {
        @Override
        public Timestamp deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
            if (isNotEmpty(p.getLongValue())) {
                return new Timestamp(p.getLongValue());
            }
            return null;
        }
    }


    public static class InstantToLongSerializer extends JsonSerializer<Instant> {
        @Override
        public void serialize(Instant value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            gen.writeNumber(value.toEpochMilli());
        }
    }

    public static class LongToInstantDeserializer extends JsonDeserializer<Instant> {
        @Override
        public Instant deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
            return Instant.ofEpochMilli(p.getLongValue());
        }
    }

    public static class LocalTimeToString extends JsonSerializer<LocalTime> {
        @Override
        public void serialize(LocalTime value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            if (value.equals(LocalTime.MAX)) {
                gen.writeString("24:00");
            } else {
                gen.writeString(value.toString());
            }
        }
    }

    public static class StringToLocalTime extends JsonDeserializer<LocalTime> {

        @Override
        public LocalTime deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
            if (p.getValueAsString().startsWith("24:")) {
                return LocalTime.MAX;
            } else {
                return LocalTime.parse(p.getValueAsString());
            }
        }
    }

}
