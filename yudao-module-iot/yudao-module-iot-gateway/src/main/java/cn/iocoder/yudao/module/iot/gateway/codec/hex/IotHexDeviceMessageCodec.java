package cn.iocoder.yudao.module.iot.gateway.codec.hex;

import cn.hutool.core.util.HexUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.gateway.codec.IotDeviceMessageCodec;

import cn.iocoder.yudao.module.iot.core.util.ModbusUtils;
import cn.iocoder.yudao.module.iot.core.util.ModbusTcpUtils;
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
            // 1. 判断数据包类型
            PacketType type = detectPacketType(bytes);

            switch (type) {
                case REGISTRATION:
                    return decodeRegistration(bytes);
                case HEARTBEAT:
                    return decodeHeartbeat(bytes);
                case MODBUS_RTU_RESPONSE:
                    return decodeModbusRtuResponse(bytes);
                case MODBUS_TCP_RESPONSE:
                    return decodeModbusTcpResponse(bytes);
                default:
                    log.warn("[decode][无法识别的数据包类型] length: {}", bytes.length);
                    return null;
            }

        } catch (Exception e) {
            log.error("[decode][HEX 解码失败] bytes.length: {}", bytes.length, e);
            return null;
        }
    }

    /**
     * 检测数据包类型
     */
    private PacketType detectPacketType(byte[] bytes) {
        int length = bytes.length;

        // 1. Modbus TCP: MBAP 头部检测（优先检测，因为更明确）
        //    - 最小长度 12 字节 (MBAP 7字节 + 功能码 1字节 + 数据 2字节 + CRC 2字节)
        //    - 协议ID (bytes[2-3]) = 0x0000
        if (length >= 12 && bytes[2] == 0x00 && bytes[3] == 0x00) {
            // 验证长度字段
            int declaredLength = ((bytes[4] & 0xFF) << 8) | (bytes[5] & 0xFF);
            int expectedLength = length - 6; // 总长度 - MBAP前6字节
            if (declaredLength == expectedLength || Math.abs(declaredLength - expectedLength) <= 2) {
                log.debug("[detectPacketType][检测到 Modbus TCP 响应] length: {}, declaredLength: {}", length, declaredLength);
                return PacketType.MODBUS_TCP_RESPONSE;
            }
        }

        // 2. Modbus RTU 响应: 
        //    - 最小长度 5 字节（地址 + 功能码 + 数据 + CRC）
        //    - 第1字节: 从站地址 (0x01-0xF7)
        //    - 第2字节: 功能码 (0x01-0x06, 0x0F, 0x10 等)
        if (length >= 5 && length < 10) {
            int slaveAddress = bytes[0] & 0xFF;
            int functionCode = bytes[1] & 0xFF;
            // 检查从站地址和功能码是否在合理范围内
            if (slaveAddress >= 0x01 && slaveAddress <= 0xF7 && 
                (functionCode >= 0x01 && functionCode <= 0x06 || 
                 functionCode == 0x0F || functionCode == 0x10 || functionCode == 0x17)) {
                return PacketType.MODBUS_RTU_RESPONSE;
            }
        }

        // 3. 首包(设备密码): 长度 > 40 字节
        // 注意: 需要排除心跳包,心跳包格式为 ProductKey:DeviceName,长度通常在 20-40 字节之间
        if (length > 40) {
            // 检查是否包含冒号,如果包含冒号且长度合理,可能是心跳包
            String str = new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
            if (str.contains(":") && length <= 100) {
                // 可能是心跳包,进一步检查
                return PacketType.HEARTBEAT;
            }
            return PacketType.REGISTRATION;
        }

        // 4. 心跳包: 
        //    - 旧格式(productKey): 长度 10-20 字节
        //    - 新格式(ProductKey:DeviceName): 长度 20-40 字节
        if (length >= 10 && length <= 40) {
            return PacketType.HEARTBEAT;
        }

        return PacketType.UNKNOWN;
    }

    /**
     * 解码注册包(首包认证)
     */
    private IotDeviceMessage decodeRegistration(byte[] bytes) {
        // 设备密码直接转为字符串,不进行 HEX 解码
        // 因为数据库中存储的是原始密码字符串
        String password = new String(bytes, java.nio.charset.StandardCharsets.UTF_8).trim();

        Map<String, Object> params = new HashMap<>();
        params.put("password", password);

        log.debug("[decodeRegistration][首包认证] password: {}", password);
        return IotDeviceMessage.requestOf("device.register", params);
    }

    /**
     * 解码心跳包
     * 格式: ProductKey:DeviceName (必须包含冒号)
     */
    private IotDeviceMessage decodeHeartbeat(byte[] bytes) {
        String data = parseTextData(bytes);

        Map<String, Object> params = new HashMap<>();
        
        // 检查是否包含冒号 (格式: ProductKey:DeviceName)
        if (!data.contains(":")) {
            log.warn("[decodeHeartbeat][心跳包格式错误,缺少冒号] data: {}", data);
            return null;
        }
        
        String[] parts = data.split(":", 2);
        if (parts.length != 2) {
            log.warn("[decodeHeartbeat][心跳包格式错误,分割失败] data: {}", data);
            return null;
        }
        
        String productKey = parts[0].trim();
        String deviceName = parts[1].trim();
        
        if (productKey.isEmpty() || deviceName.isEmpty()) {
            log.warn("[decodeHeartbeat][心跳包格式错误,ProductKey或DeviceName为空] data: {}", data);
            return null;
        }
        
        params.put("productKey", productKey);
        params.put("deviceName", deviceName);
        params.put("state", 1);
        
        log.debug("[decodeHeartbeat][心跳包] productKey: {}, deviceName: {}", productKey, deviceName);

        return IotDeviceMessage.requestOf("thing.state.update", params);
    }

    /**
     * 解码 Modbus RTU 响应
     */
    private IotDeviceMessage decodeModbusRtuResponse(byte[] bytes) {
        // 1. 将字节数组转换为 HEX 字符串（去除空格，转大写）
        String hexString = HexUtil.encodeHexStr(bytes).toUpperCase().replace(" ", "");

        // 2. 解析 HEX 响应（Modbus RTU 格式）
        Integer value = ModbusUtils.parseResponse(hexString);

        // 3. 构建属性上报消息
        Map<String, Object> params = new HashMap<>();
        params.put("hexData", hexString); // 原始 HEX 数据
        params.put("value", value); // 解析后的数值
        params.put("hexFormat", true); // 标记为 HEX 格式
        params.put("protocolType", "RTU"); // 协议类型

        // 4. 创建消息（使用特殊方法，由上层转换为属性上报）
        IotDeviceMessage message = IotDeviceMessage.requestOf("hex.response", params);

        log.debug("[decodeModbusRtuResponse][Modbus RTU 响应] hex: {}, value: {}", hexString, value);
        return message;
    }

    /**
     * 解码 Modbus TCP 响应
     */
    private IotDeviceMessage decodeModbusTcpResponse(byte[] bytes) {
        try {
            // 1. 提取 MBAP 头部
            int transactionId = ((bytes[0] & 0xFF) << 8) | (bytes[1] & 0xFF);
            int protocolId = ((bytes[2] & 0xFF) << 8) | (bytes[3] & 0xFF);
            int length = ((bytes[4] & 0xFF) << 8) | (bytes[5] & 0xFF);
            int unitId = bytes[6] & 0xFF;

            // 2. 提取 PDU (从第7字节开始)
            byte[] pdu = java.util.Arrays.copyOfRange(bytes, 7, bytes.length);
            String pduHex = HexUtil.encodeHexStr(pdu).toUpperCase();

            // 3. 将完整响应转为 HEX（用于解析）
            String fullHex = HexUtil.encodeHexStr(bytes).toUpperCase();

            // 4. 解析 PDU (使用 ModbusTcpUtils)
            Integer value = ModbusTcpUtils.parseTcpResponse(fullHex);

            // 5. 构建响应消息（包含事务ID，用于匹配）
            Map<String, Object> params = new HashMap<>();
            params.put("hexData", pduHex); // PDU 数据
            params.put("value", value); // 解析后的数值
            params.put("transactionId", transactionId); // ⭐ 关键：用于匹配 requestId
            params.put("unitId", unitId);
            params.put("protocolType", "TCP");
            params.put("hexFormat", true);

            IotDeviceMessage message = IotDeviceMessage.requestOf("hex.response", params);

            log.debug("[decodeModbusTcpResponse][Modbus TCP 响应] transactionId: {}, unitId: {}, value: {}",
                    transactionId, unitId, value);
            return message;
        } catch (Exception e) {
            log.error("[decodeModbusTcpResponse][解码失败] bytes.length: {}", bytes.length, e);
            return null;
        }
    }

    /**
     * 解析文本数据(HEX 或 ASCII)
     */
    private String parseTextData(byte[] bytes) {
        // 1. 尝试作为 ASCII 解析
        String str = new String(bytes, java.nio.charset.StandardCharsets.UTF_8).trim();

        // 2. 如果是 HEX 编码的 ASCII,先解码
        try {
            if (str.matches("[0-9A-Fa-f]+")) {
                byte[] decoded = HexUtil.decodeHex(str);
                return new String(decoded, java.nio.charset.StandardCharsets.UTF_8).trim();
            }
        } catch (Exception e) {
            // 忽略,直接返回原始字符串
        }

        return str;
    }

    /**
     * 数据包类型枚举
     */
    private enum PacketType {
        REGISTRATION,        // 注册包(首包)
        HEARTBEAT,           // 心跳包
        MODBUS_RTU_RESPONSE, // Modbus RTU 响应
        MODBUS_TCP_RESPONSE, // Modbus TCP 响应
        UNKNOWN              // 未知类型
    }

}

