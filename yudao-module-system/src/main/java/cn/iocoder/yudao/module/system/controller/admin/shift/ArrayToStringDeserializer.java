package cn.iocoder.yudao.module.system.controller.admin.shift;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ArrayToStringDeserializer extends StdDeserializer<String> {
    public ArrayToStringDeserializer() {
        super(String.class);
    }

    @Override
    public String deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JacksonException {
        // 如果当前 token 是数组开始
        if (p.isExpectedStartArrayToken()) {
            List<String> list = new ArrayList<>();
            // 遍历数组元素
            while (p.nextToken() != null && !p.currentToken().isStructEnd()) {
                list.add(p.getValueAsString());
            }
            // 将数组元素用逗号拼接成字符串
            return String.join(",", list);
        } else {
            // 如果不是数组，直接返回字符串值
            return p.getValueAsString();
        }
    }
}
