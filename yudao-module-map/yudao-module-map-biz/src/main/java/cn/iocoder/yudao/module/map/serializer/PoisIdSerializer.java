package cn.iocoder.yudao.module.map.serializer;

import cn.iocoder.yudao.module.map.controller.admin.pois.vo.PoiTransSaveVO;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

public class PoisIdSerializer extends JsonSerializer<PoiTransSaveVO> {
    @Override
    public void serialize(PoiTransSaveVO PoiTransSaveVO, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeStartObject();
        jsonGenerator.writeStringField("id", PoiTransSaveVO.getPoiId());
        jsonGenerator.writeEndObject();
    }
}
