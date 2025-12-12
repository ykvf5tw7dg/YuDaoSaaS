package cn.iocoder.yudao.module.iot.gateway.codec.hex;

import cn.hutool.core.util.HexUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.gateway.codec.IotDeviceMessageCodec;

import cn.iocoder.yudao.module.iot.core.util.ModbusUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * HEX 格式 {@link IotDeviceMessage} 编解码器
 * <p>
 * 编码（下行）：如果是 modbus.poll 方法，直接返回 HEX 字节数组
 * 解码（上行）：解析 HEX 响应，转换为属性上报消息
 *
 * @author 芋道源码
 */
@Slf4j
@Component
public class IotHexDeviceMessageCodec implements IotDeviceMessageCodec {

    public static final String TYPE = "HEX";

    @Override
    public String type() {
        return TYPE;
    }

    @Override
    public byte[] encode(IotDeviceMessage message) {
        // 1. 如果是 modbus.poll 方法，提取 HEX 命令
        if ("modbus.poll".equals(message.getMethod())) {
            return encodeModbusPoll(message);
        }

        // 2. 其他方法，如果有 hexCommand 参数，直接返回 HEX 字节数组
        if (message.getParams() instanceof Map) {
            Map<String, Object> params = (Map<String, Object>) message.getParams();
            Object hexCommand = params.get("hexCommand");
            if (hexCommand instanceof String) {
                String hexStr = ((String) hexCommand).replace(" ", "").toUpperCase();
                return HexUtil.decodeHex(hexStr);
            }
        }

        // 3. 默认：返回空数组
        log.warn("[encode][HEX 编码失败，消息方法: {}]", message.getMethod());
        return new byte[0];
    }

    /**
     * 编码 Modbus 轮询命令
     */
    private byte[] encodeModbusPoll(IotDeviceMessage message) {
        if (message.getParams() instanceof Map) {
            Map<String, Object> params = (Map<String, Object>) message.getParams();
            Object hexCommand = params.get("hexCommand");
            if (hexCommand instanceof String) {
                // 提取 HEX 命令字符串，去除空格并转大写
                String hexStr = ((String) hexCommand).replace(" ", "").toUpperCase();
                // 转换为字节数组
                return HexUtil.decodeHex(hexStr);
            }
        }
        log.warn("[encodeModbusPoll][HEX 命令不存在] message: {}", message);
        return new byte[0];
    }

    @Override
    public IotDeviceMessage decode(byte[] bytes) {
        try {
            // 1. 将字节数组转换为 HEX 字符串（去除空格，转大写）
            String hexString = HexUtil.encodeHexStr(bytes).toUpperCase().replace(" ", "");

            // 2. 解析 HEX 响应（Modbus 格式）
            // 例如：01030200640079 -> 100
            // 例如：01030208D8BFDE -> 解析为对应的数值
            Integer value = ModbusUtils.parseResponse(hexString);

            // 3. 构建属性上报消息
            // 注意：属性标识符需要在上层（如 IotMqttUpstreamHandler）根据上下文确定
            // 这里先返回一个包含 HEX 数据和解析值的消息，由上层处理属性标识符
            Map<String, Object> params = new HashMap<>();
            params.put("hexData", hexString); // 原始 HEX 数据
            params.put("value", value); // 解析后的数值
            params.put("hexFormat", true); // 标记为 HEX 格式

            // 4. 创建消息（使用特殊方法，由上层转换为属性上报）
            IotDeviceMessage message = IotDeviceMessage.requestOf("hex.response", params);

            log.debug("[decode][HEX 解码成功] hex: {}, value: {}", hexString, value);
            return message;

        } catch (Exception e) {
            log.error("[decode][HEX 解码失败] bytes.length: {}", bytes.length, e);
            // 解码失败时，返回一个包含原始 HEX 数据的消息
            Map<String, Object> params = new HashMap<>();
            params.put("hexData", HexUtil.encodeHexStr(bytes).replace(" ", "").toUpperCase());
            params.put("hexFormat", true);
            return IotDeviceMessage.requestOf("hex.data", params);
        }
    }

}

