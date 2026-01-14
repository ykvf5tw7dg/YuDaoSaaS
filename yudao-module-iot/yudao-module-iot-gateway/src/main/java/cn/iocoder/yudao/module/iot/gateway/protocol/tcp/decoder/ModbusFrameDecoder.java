package cn.iocoder.yudao.module.iot.gateway.protocol.tcp.decoder;

import cn.iocoder.yudao.module.iot.core.util.ModbusUtils;
import io.vertx.core.buffer.Buffer;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * Modbus 帧解码器
 * <p>
 * 处理 TCP 粘包/拆包问题,支持三种帧格式:
 * 1. 换行符分隔的文本帧(首包认证、心跳包)
 * 2. Modbus-TCP 协议帧(基于 MBAP Header 的长度字段)
 * 3. 固定长度帧(兜底方案)
 *
 * @author 芋道源码
 */
@Slf4j
public class ModbusFrameDecoder {

    /**
     * 缓冲区,用于累积接收到的数据
     */
    private Buffer buffer = Buffer.buffer();

    /**
     * 最大帧长度,防止恶意数据占用过多内存
     */
    private static final int MAX_FRAME_LENGTH = 1024;

    /**
     * 解码数据,返回完整的帧列表
     *
     * @param data 接收到的数据
     * @return 完整帧列表
     */
    public List<Buffer> decode(Buffer data) {
        List<Buffer> frames = new ArrayList<>();
        buffer.appendBuffer(data);
        
        log.debug("[decode][接收数据] 新数据长度: {}, 缓冲区总长度: {}", data.length(), buffer.length());

        // 防止缓冲区无限增长
        if (buffer.length() > MAX_FRAME_LENGTH) {
            log.warn("[decode][缓冲区超过最大长度,清空缓冲区] length: {}", buffer.length());
            buffer = Buffer.buffer();
            return frames;
        }

        // 循环提取完整帧
        while (buffer.length() > 0) {
            Integer frameLength = detectFrameLength(buffer);
            
            log.debug("[decode][检测帧长度] 缓冲区长度: {}, 检测到帧长度: {}", buffer.length(), frameLength);

            if (frameLength == null || buffer.length() < frameLength) {
                // 数据不完整,等待更多数据
                log.debug("[decode][数据不完整,等待更多数据] 缓冲区长度: {}, 需要长度: {}", 
                         buffer.length(), frameLength);
                break;
            }

            // 提取完整帧
            Buffer frame = buffer.getBuffer(0, frameLength);
            frames.add(frame);
            
            log.debug("[decode][提取完整帧] 帧长度: {}, 剩余数据长度: {}", 
                     frameLength, buffer.length() - frameLength);

            // 移除已处理的数据
            buffer = buffer.getBuffer(frameLength, buffer.length());
        }
        
        log.debug("[decode][解码完成] 提取帧数: {}, 剩余缓冲区长度: {}", frames.size(), buffer.length());

        return frames;
    }

    /**
     * 检测帧长度
     *
     * @param buf 缓冲区
     * @return 帧长度,如果无法确定则返回 null
     */
    private Integer detectFrameLength(Buffer buf) {
        int length = buf.length();

        // 1. 检查是否以换行符结束(首包/心跳包)
        // 扫描前 100 字节,寻找换行符
        for (int i = 0; i < Math.min(length, 100); i++) {
            byte b = buf.getByte(i);
            if (b == '\n' || b == '\r') {
                // 找到换行符,返回包含换行符的长度
                return i + 1;
            }
        }

        // 2. Modbus-TCP 格式检测
        if (length >= 6) {
            // 检查 Protocol ID 是否为 0x0000 (Modbus-TCP 标识)
            if (buf.getByte(2) == 0x00 && buf.getByte(3) == 0x00) {
                // 读取长度字段(第 5-6 字节,大端序)
                int modbusLength = buf.getUnsignedShort(4);
                int totalLength = 6 + modbusLength; // MBAP Header(6 字节) + 数据长度

                // 验证长度合理性(Modbus-TCP 最大 260 字节)
                if (totalLength > 0 && totalLength <= 260) {
                    return totalLength;
                } else {
                    log.warn("[detectFrameLength][Modbus 长度字段异常] modbusLength: {}", modbusLength);
                    // 长度异常,可能不是 Modbus 帧,继续检查其他格式
                }
            }
        }

        // 3. Modbus RTU 格式检测 (基于 CRC 校验)
        if (length >= 5) {
            Integer modbusRtuLength = detectModbusRtuFrame(buf);
            if (modbusRtuLength != null) {
                return modbusRtuLength;
            }
        }

        // 4. 文本格式检测(首包/心跳包,无换行符)
        // 检查是否为纯文本(HEX 字符串)
        if (length >= 10) {
            try {
                String str = new String(buf.getBytes(), java.nio.charset.StandardCharsets.UTF_8);
                
                // 尝试分包: 检测是否为粘包
                Integer frameLength = detectTextFrameLength(str, length);
                if (frameLength != null) {
                    return frameLength;
                }
            } catch (Exception e) {
                // 不是有效的 UTF-8,继续其他检测
            }
        }

        // 5. 固定长度兜底(防止无限等待)
        // 如果累积数据超过 100 字节还无法识别,强制切分
        if (length >= 100) {
            log.warn("[detectFrameLength][使用固定长度兜底] length: {}", length);
            return 100;
        }

        // 数据不完整,返回 null
        return null;
    }

    /**
     * 检测文本帧长度,支持粘包分割
     * 
     * @param str 字符串
     * @param totalLength 总长度
     * @return 第一个完整帧的长度,如果无法确定则返回 null
     */
    private Integer detectTextFrameLength(String str, int totalLength) {
        // 检查是否包含冒号
        boolean hasColon = str.contains(":");
        
        if (hasColon) {
            // 检查是否是注册包+心跳包的粘包
            // 注册包: 64字节纯HEX,无冒号
            // 心跳包: ProductKey:DeviceName,有冒号
            int firstColon = str.indexOf(':');
            
            // 如果冒号在64字节位置附近,可能是注册包+心跳包粘包
            if (firstColon >= 64) {
                // 检查前64字节是否全是HEX字符
                String first64 = str.substring(0, Math.min(64, str.length()));
                if (isAllHexChars(first64)) {
                    log.info("[detectTextFrameLength][检测到注册包+心跳包粘包] 总长度: {}, 分割注册包: 64字节", totalLength);
                    return 64; // 先返回注册包
                }
            }
            
            // 带冒号的心跳包: ProductKey:DeviceName
            // 可能是粘包,需要分割
            
            // 查找第一个完整的心跳包
            // 格式: ProductKey:DeviceName (15-50 字节)
            // 策略: 查找第二个冒号的位置,第一个冒号到第二个冒号之间就是一个完整包
            
            if (firstColon > 0) {
                // 从第一个冒号后面开始查找第二个冒号
                int secondColon = str.indexOf(':', firstColon + 1);
                
                if (secondColon > 0) {
                    // 找到第二个冒号,说明有粘包
                    // 第一个包的长度 = 第二个冒号之前的非冒号字符位置
                    // 需要回溯找到 ProductKey 的起始位置
                    
                    // 简化策略: 假设每个心跳包长度相似
                    // 查找模式: ProductKey:DeviceName 重复出现
                    int estimatedLength = estimateHeartbeatLength(str);
                    if (estimatedLength > 0 && estimatedLength <= totalLength) {
                        log.debug("[detectTextFrameLength][检测到粘包,分割第一个包] length: {}", estimatedLength);
                        return estimatedLength;
                    }
                }
                
                // 没有第二个冒号,可能是单个包
                if (totalLength >= 15 && totalLength <= 50) {
                    return totalLength;
                }
            }
        } else {
            // 无冒号的包: 只支持注册包(64字节)
            if (totalLength == 64) {
                log.debug("[detectTextFrameLength][检测到注册包] length: 64");
                return 64;
            } else if (totalLength > 64) {
                // 可能是注册包+其他数据的粘包
                // 检查前64字节是否全是HEX字符
                String first64 = str.substring(0, 64);
                if (isAllHexChars(first64)) {
                    log.info("[detectTextFrameLength][检测到注册包粘包] 总长度: {}, 分割注册包: 64字节", totalLength);
                    return 64; // 先返回注册包,剩余数据下次处理
                } else {
                    log.warn("[detectTextFrameLength][无法识别的数据格式] length: {}", totalLength);
                    return null;
                }
            } else if (totalLength > 20 && totalLength < 64) {
                // 可能是不完整的注册包,等待更多数据
                log.debug("[detectTextFrameLength][等待更多数据] 当前: {}, 需要: 64", totalLength);
                return null;
            }
        }
        
        return null;
    }

    /**
     * 检查字符串是否全部为HEX字符
     * 
     * @param str 字符串
     * @return true=全部为HEX字符, false=包含非HEX字符
     */
    private boolean isAllHexChars(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        
        for (char c : str.toCharArray()) {
            if (!((c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F'))) {
                return false;
            }
        }
        
        return true;
    }

    /**
     * 估算心跳包长度(用于粘包分割)
     * 
     * @param str 字符串
     * @return 估算的单个心跳包长度
     */
    private int estimateHeartbeatLength(String str) {
        // 查找重复模式
        // 格式: ProductKey:DeviceName
        // 例如: DXqbqDSBJDNXYGuQ:ceshi1DXqbqDSBJDNXYGuQ:ceshi1
        
        // 1. 提取第一个 ProductKey
        int firstColon = str.indexOf(':');
        if (firstColon <= 0) {
            log.warn("[estimateHeartbeatLength][未找到第一个冒号]");
            return 0;
        }
        
        String productKey = str.substring(0, firstColon);
        log.debug("[estimateHeartbeatLength][ProductKey: {}]", productKey);
        
        // 2. 从第一个冒号后查找下一个相同的 ProductKey
        // 这个位置就是第二个包的起始位置,也就是第一个包的结束位置
        int nextPacketStart = str.indexOf(productKey, firstColon + 1);
        
        if (nextPacketStart > 0) {
            log.debug("[estimateHeartbeatLength][找到下一个包起始位置: {}]", nextPacketStart);
            return nextPacketStart;
        }
        
        // 3. 如果没找到下一个 ProductKey,可能只有一个包
        // 返回 0 表示无法确定
        log.debug("[estimateHeartbeatLength][未找到下一个包,可能只有一个包]");
        return 0;
    }

    /**
     * 判断是否为有效的文本帧
     * 
     * @param str 字符串
     * @param length 长度
     * @return 是否为有效文本帧
     */
    private boolean isValidTextFrame(String str, int length) {
        // 1. 长度合理性检查
        if (length > 100) {
            return false;
        }

        // 2. 检查是否为可打印字符(HEX 字符串: 0-9, a-f, A-F, :)
        boolean hasColon = false;
        for (char c : str.toCharArray()) {
            if (c == ':') {
                hasColon = true;
            } else if (!((c >= '0' && c <= '9') || 
                         (c >= 'a' && c <= 'f') || 
                         (c >= 'A' && c <= 'F'))) {
                return false;
            }
        }

        // 3. 根据特征判断:
        //    - 注册包(设备密码): 64 字节,纯 HEX,无冒号
        //    - 心跳包(ProductKey:DeviceName): 带冒号,15-50 字节
        
        if (hasColon) {
            // 带冒号的心跳包: ProductKey:DeviceName (新格式,必须)
            return length >= 15 && length <= 50;
        } else {
            // 无冒号的包: 只支持注册包
            if (length == 64) {
                // 注册包(设备密码),立即处理
                return true;
            } else if (length > 20 && length < 64) {
                // 可能是不完整的注册包,等待更多数据
                return false;
            } else if (length > 64) {
                // 可能是粘包,强制处理
                return true;
            } else {
                // 长度 <= 20 的无冒号包: 不支持,可能是旧格式或错误数据
                log.warn("[isValidTextFrame][不支持的数据格式,长度: {}, 无冒号]", length);
                return false;
            }
        }
    }

    /**
     * 检测 Modbus RTU 帧长度
     * <p>
     * 策略：根据功能码和数据长度字段精确计算帧长度，避免误匹配粘包
     * <p>
     * Modbus RTU 响应格式:
     * - 读保持寄存器(0x03): [地址(1)][功能码(1)][数据长度(1)][数据(N)][CRC(2)]
     * - 写单个寄存器(0x06): [地址(1)][功能码(1)][寄存器地址(2)][寄存器值(2)][CRC(2)]
     * - 写多个寄存器(0x10): [地址(1)][功能码(1)][起始地址(2)][寄存器数量(2)][CRC(2)]
     * 
     * @param buf 缓冲区
     * @return Modbus RTU 帧长度，如果不是有效帧则返回 null
     */
    private Integer detectModbusRtuFrame(Buffer buf) {
        int length = buf.length();
        
        // 最小Modbus RTU帧: 地址(1) + 功能码(1) + 数据(至少1) + CRC(2) = 5字节
        if (length < 5) {
            return null;
        }

        try {
            // 读取功能码(第2个字节,索引1)
            byte functionCode = buf.getByte(1);
            int frameLength = -1;

            // 根据功能码计算帧长度
            switch (functionCode) {
                case 0x03: // 读保持寄存器响应
                case 0x04: // 读输入寄存器响应
                    // 格式: [地址(1)][功能码(1)][数据长度(1)][数据(N)][CRC(2)]
                    if (length >= 3) {
                        int dataLength = buf.getUnsignedByte(2);
                        frameLength = 3 + dataLength + 2; // 地址 + 功能码 + 数据长度字节 + 数据 + CRC
                        
                        log.debug("[detectModbusRtuFrame][读寄存器响应] 功能码: 0x{}, 数据长度: {}, 计算帧长度: {}",
                                String.format("%02X", functionCode), dataLength, frameLength);
                    }
                    break;

                case 0x06: // 写单个寄存器响应
                    // 格式: [地址(1)][功能码(1)][寄存器地址(2)][寄存器值(2)][CRC(2)]
                    frameLength = 8;
                    log.debug("[detectModbusRtuFrame][写单个寄存器响应] 功能码: 0x06, 帧长度: 8");
                    break;

                case 0x10: // 写多个寄存器响应
                    // 格式: [地址(1)][功能码(1)][起始地址(2)][寄存器数量(2)][CRC(2)]
                    frameLength = 8;
                    log.debug("[detectModbusRtuFrame][写多个寄存器响应] 功能码: 0x10, 帧长度: 8");
                    break;

                default:
                    // 不支持的功能码,返回null
                    log.debug("[detectModbusRtuFrame][不支持的功能码] 功能码: 0x{}", 
                            String.format("%02X", functionCode));
                    return null;
            }

            // 验证计算出的帧长度
            if (frameLength <= 0 || frameLength > 256) {
                log.warn("[detectModbusRtuFrame][帧长度异常] frameLength: {}", frameLength);
                return null;
            }

            // 检查缓冲区是否有足够的数据
            if (length < frameLength) {
                log.debug("[detectModbusRtuFrame][数据不完整] 需要: {}, 当前: {}", frameLength, length);
                return null; // 数据不完整,等待更多数据
            }

            // 验证CRC
            if (isValidModbusRtuFrame(buf, frameLength)) {
                log.info("[detectModbusRtuFrame][检测到有效 Modbus RTU 帧] 功能码: 0x{}, 帧长度: {}",
                        String.format("%02X", functionCode), frameLength);
                return frameLength;
            } else {
                log.debug("[detectModbusRtuFrame][CRC 校验失败] 功能码: 0x{}, 帧长度: {}",
                        String.format("%02X", functionCode), frameLength);
                return null;
            }

        } catch (Exception e) {
            log.debug("[detectModbusRtuFrame][检测异常]", e);
            return null;
        }
    }

    /**
     * 验证 Modbus RTU 帧（CRC16 校验）
     * <p>
     * 注意：由于在帧解码阶段无法获取设备的字节序配置，
     * 这里会同时尝试大端（高位在前）和小端（低位在前）两种字节序，
     * 只要有一种校验通过就认为是有效的 Modbus RTU 帧。
     * 
     * @param buf 缓冲区
     * @param frameLength 帧长度
     * @return true=有效帧，false=无效帧
     */
    private boolean isValidModbusRtuFrame(Buffer buf, int frameLength) {
        if (frameLength < 5) {
            return false;
        }

        try {
            // 提取数据部分（不包含 CRC）
            byte[] data = buf.getBytes(0, frameLength - 2);

            // 提取 CRC（最后 2 字节）
            byte crcByte1 = buf.getByte(frameLength - 2);
            byte crcByte2 = buf.getByte(frameLength - 1);

            // 使用 ModbusUtils 计算 CRC（返回 [低位, 高位]）
            byte[] calculatedCrc = ModbusUtils.calculateCRC(data);

            // 尝试两种字节序：
            // 1. 小端模式（低位在前）：Modbus RTU 标准
            boolean littleEndianValid = (calculatedCrc[0] == crcByte1 && calculatedCrc[1] == crcByte2);
            
            // 2. 大端模式（高位在前）：部分设备使用
            boolean bigEndianValid = (calculatedCrc[1] == crcByte1 && calculatedCrc[0] == crcByte2);

            boolean isValid = littleEndianValid || bigEndianValid;

            if (isValid) {
                String byteOrder = littleEndianValid ? "小端(低位在前)" : "大端(高位在前)";
                log.debug("[isValidModbusRtuFrame][CRC 校验通过] length: {}, 字节序: {}, CRC: [{}, {}]",
                         frameLength, byteOrder, 
                         String.format("%02X", crcByte1 & 0xFF), 
                         String.format("%02X", crcByte2 & 0xFF));
            }

            return isValid;

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 重置缓冲区
     * <p>
     * 在连接关闭或异常时调用,清空未处理的数据
     */
    public void reset() {
        buffer = Buffer.buffer();
        log.debug("[reset][缓冲区已重置]");
    }

    /**
     * 获取当前缓冲区大小
     *
     * @return 缓冲区字节数
     */
    public int getBufferSize() {
        return buffer.length();
    }
}
