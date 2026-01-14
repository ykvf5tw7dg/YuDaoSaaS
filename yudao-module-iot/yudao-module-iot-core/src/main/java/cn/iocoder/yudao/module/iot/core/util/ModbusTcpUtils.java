package cn.iocoder.yudao.module.iot.core.util;

import cn.hutool.core.util.HexUtil;
import lombok.Data;

/**
 * Modbus TCP 工具类
 * <p>
 * 用于生成 Modbus TCP 命令和解析响应数据
 * <p>
 * 与 ModbusUtils (RTU) 的区别：
 * - TCP 使用 MBAP 头部，RTU 使用 CRC 校验
 * - TCP 格式：MBAP(7字节) + PDU
 * - RTU 格式：从站ID + 功能码 + 数据 + CRC(2字节)
 *
 * @author 芋道源码
 */
public class ModbusTcpUtils {

    /**
     * 生成 Modbus TCP 读取命令
     * <p>
     * Modbus TCP 格式: MBAP头部(7字节) + PDU
     * MBAP: 事务ID(2) + 协议ID(2) + 长度(2) + 单元ID(1)
     * PDU: 功能码(1) + 寄存器地址(2) + 寄存器数量(2)
     *
     * @param transactionId   事务ID（用于匹配请求和响应，0-65535）
     * @param unitId          单元ID（相当于从站ID，1-247）
     * @param functionCode    功能码（0x01-读线圈, 0x02-读离散量输入, 0x03-读保持寄存器, 0x04-读输入寄存器）
     * @param registerAddress 寄存器地址
     * @param registerCount   寄存器数量 / 线圈数量
     * @return Modbus TCP 命令结果
     */
    public static ModbusUtils.ModbusCommand generateTcpReadCommand(int transactionId, byte unitId,
                                                                    int functionCode, int registerAddress, int registerCount) {
        // 验证参数
        validateTransactionId(transactionId);
        validateUnitId(unitId);
        validateFunctionCode(functionCode, true);
        validateRegisterAddress(registerAddress);
        validateRegisterCount(registerCount);

        // 构建 PDU（协议数据单元）：功能码 + 寄存器地址 + 寄存器数量
        byte[] pdu = new byte[5];
        pdu[0] = (byte) (functionCode & 0xFF);           // 功能码
        pdu[1] = (byte) ((registerAddress >> 8) & 0xFF); // 寄存器地址高位
        pdu[2] = (byte) (registerAddress & 0xFF);        // 寄存器地址低位
        pdu[3] = (byte) ((registerCount >> 8) & 0xFF);   // 寄存器数量高位
        pdu[4] = (byte) (registerCount & 0xFF);          // 寄存器数量低位

        // 构建 MBAP 头部（7字节）
        // 长度 = 单元ID(1) + PDU长度(5) = 6
        byte[] mbapHeader = buildMbapHeader(transactionId, 1 + pdu.length, unitId);

        // 组合完整帧：MBAP + PDU
        byte[] fullFrameBytes = new byte[mbapHeader.length + pdu.length];
        System.arraycopy(mbapHeader, 0, fullFrameBytes, 0, mbapHeader.length);
        System.arraycopy(pdu, 0, fullFrameBytes, mbapHeader.length, pdu.length);

        // 生成 HEX 字符串
        String fullFrame = bytesToHexString(fullFrameBytes);

        ModbusUtils.ModbusCommand command = new ModbusUtils.ModbusCommand();
        command.setFullFrame(fullFrame);
        command.setDataFrame(fullFrameBytes);
        command.setCrcHex(null); // TCP 不使用 CRC
        command.setCrcBytes(null);
        return command;
    }

    /**
     * 生成 Modbus TCP 写单个线圈/寄存器命令
     * <p>
     * 功能码5：写单个线圈（ON=0xFF00, OFF=0x0000）<br>
     * 功能码6：写单个保持寄存器（实际值）
     *
     * @param transactionId   事务ID
     * @param unitId          单元ID
     * @param functionCode    功能码（0x05-写单个线圈, 0x06-写单个寄存器）
     * @param registerAddress 寄存器地址
     * @param value           写入值
     * @return Modbus TCP 命令结果
     */
    public static ModbusUtils.ModbusCommand generateTcpWriteSingleCommand(int transactionId, byte unitId,
                                                                           int functionCode, int registerAddress, int value) {
        // 验证参数
        validateTransactionId(transactionId);
        validateUnitId(unitId);
        validateFunctionCode(functionCode, false);
        validateRegisterAddress(registerAddress);

        // 构建 PDU：功能码 + 寄存器地址 + 写入值
        byte[] pdu = new byte[5];
        pdu[0] = (byte) (functionCode & 0xFF);           // 功能码
        pdu[1] = (byte) ((registerAddress >> 8) & 0xFF); // 寄存器地址高位
        pdu[2] = (byte) (registerAddress & 0xFF);        // 寄存器地址低位
        pdu[3] = (byte) ((value >> 8) & 0xFF);           // 写入值高位
        pdu[4] = (byte) (value & 0xFF);                  // 写入值低位

        // 构建 MBAP 头部
        byte[] mbapHeader = buildMbapHeader(transactionId, 1 + pdu.length, unitId);

        // 组合完整帧
        byte[] fullFrameBytes = new byte[mbapHeader.length + pdu.length];
        System.arraycopy(mbapHeader, 0, fullFrameBytes, 0, mbapHeader.length);
        System.arraycopy(pdu, 0, fullFrameBytes, mbapHeader.length, pdu.length);

        String fullFrame = bytesToHexString(fullFrameBytes);

        ModbusUtils.ModbusCommand command = new ModbusUtils.ModbusCommand();
        command.setFullFrame(fullFrame);
        command.setDataFrame(fullFrameBytes);
        command.setCrcHex(null);
        command.setCrcBytes(null);
        return command;
    }

    /**
     * 生成 Modbus TCP 写多个线圈/寄存器命令
     * <p>
     * 功能码15：写多个线圈<br>
     * 功能码16：写多个保持寄存器
     *
     * @param transactionId   事务ID
     * @param unitId          单元ID
     * @param functionCode    功能码15或16
     * @param registerAddress 寄存器起始地址
     * @param count           寄存器数量
     * @param data            要写入的数据字节
     * @return Modbus TCP 命令结果
     */
    public static ModbusUtils.ModbusCommand generateTcpWriteMultipleCommand(int transactionId, byte unitId,
                                                                             int functionCode, int registerAddress,
                                                                             int count, byte[] data) {
        validateTransactionId(transactionId);
        validateUnitId(unitId);
        int byteCount = data.length;

        // 构建 PDU
        byte[] pdu = new byte[6 + byteCount];
        pdu[0] = (byte) (functionCode & 0xFF);           // 功能码（15 或 16）
        pdu[1] = (byte) ((registerAddress >> 8) & 0xFF); // 寄存器地址高位
        pdu[2] = (byte) (registerAddress & 0xFF);        // 寄存器地址低位
        pdu[3] = (byte) ((count >> 8) & 0xFF);           // 寄存器数量高位
        pdu[4] = (byte) (count & 0xFF);                  // 寄存器数量低位
        pdu[5] = (byte) byteCount;                       // 字节数
        System.arraycopy(data, 0, pdu, 6, byteCount);    // 数据

        // 构建 MBAP 头部
        byte[] mbapHeader = buildMbapHeader(transactionId, 1 + pdu.length, unitId);

        // 组合完整帧
        byte[] fullFrameBytes = new byte[mbapHeader.length + pdu.length];
        System.arraycopy(mbapHeader, 0, fullFrameBytes, 0, mbapHeader.length);
        System.arraycopy(pdu, 0, fullFrameBytes, mbapHeader.length, pdu.length);

        String fullFrame = bytesToHexString(fullFrameBytes);

        ModbusUtils.ModbusCommand command = new ModbusUtils.ModbusCommand();
        command.setFullFrame(fullFrame);
        command.setDataFrame(fullFrameBytes);
        command.setCrcHex(null);
        command.setCrcBytes(null);
        return command;
    }

    /**
     * 构建 MBAP 头部（Modbus Application Protocol Header）
     * <p>
     * MBAP 头部格式（7字节）：<br>
     * - 事务ID (2字节): 用于匹配请求和响应<br>
     * - 协议ID (2字节): 固定为 0x0000 (Modbus 协议)<br>
     * - 长度 (2字节): 后续字节数（单元ID + PDU）<br>
     * - 单元ID (1字节): 相当于从站ID
     *
     * @param transactionId 事务ID (0-65535)
     * @param length        后续字节数（单元ID + PDU长度）
     * @param unitId        单元ID
     * @return MBAP 头部字节数组（7字节）
     */
    private static byte[] buildMbapHeader(int transactionId, int length, byte unitId) {
        byte[] mbap = new byte[7];

        // 事务ID（2字节，大端模式）
        mbap[0] = (byte) ((transactionId >> 8) & 0xFF);
        mbap[1] = (byte) (transactionId & 0xFF);

        // 协议ID（2字节，固定为 0x0000）
        mbap[2] = 0x00;
        mbap[3] = 0x00;

        // 长度（2字节，大端模式）
        mbap[4] = (byte) ((length >> 8) & 0xFF);
        mbap[5] = (byte) (length & 0xFF);

        // 单元ID（1字节）
        mbap[6] = unitId;

        return mbap;
    }

    /**
     * 解析 Modbus TCP 响应数据（HEX格式）
     * <p>
     * 响应格式：MBAP头部(7字节) + PDU<br>
     * PDU格式：功能码(1) + 字节数(1) + 数据(N)
     *
     * @param hexResponse HEX 格式的响应数据，例如：\"000100000005010302091B\"
     * @return 解析出的寄存器值（十进制），对于位数据返回 0 或 1
     */
    public static Integer parseTcpResponse(String hexResponse) {
        try {
            if (hexResponse == null || hexResponse.length() < 18) { // MBAP(14) + 功能码(2) + 字节数(2) = 18
                throw new IllegalArgumentException("响应数据长度不足");
            }

            // 去除空格，转大写
            hexResponse = hexResponse.replace(" ", "").toUpperCase();

            // 验证是否为有效的十六进制字符串
            if (!hexResponse.matches("[0-9A-F]+")) {
                throw new IllegalArgumentException("响应数据包含非法字符");
            }

            // 跳过 MBAP 头部（14个十六进制字符 = 7字节）
            // 提取 PDU 部分（从第15个字符开始）
            String pdu = hexResponse.substring(14);

            // 解析功能码
            int functionCode = Integer.parseInt(pdu.substring(0, 2), 16);

            // 根据功能码选择解析方式
            if (functionCode == 0x01 || functionCode == 0x02) {
                // 功能码 01/02：读线圈/离散量输入（位数据）
                return parseCoilResponsePdu(pdu);
            } else if (functionCode == 0x03 || functionCode == 0x04) {
                // 功能码 03/04：读保持寄存器/输入寄存器（16位数据）
                return parseRegisterResponsePdu(pdu);
            } else {
                throw new IllegalArgumentException("不支持的功能码: 0x" + Integer.toHexString(functionCode));
            }

        } catch (Exception e) {
            throw new RuntimeException("解析 Modbus TCP 响应失败：" + e.getMessage(), e);
        }
    }

    /**
     * 解析线圈/离散量输入响应 PDU（功能码 01/02）
     * <p>
     * PDU格式：功能码(1字节) + 字节数(1字节) + 数据(N字节)
     *
     * @param pdu PDU 十六进制字符串
     * @return 第一个线圈/输入的状态（0 或 1）
     */
    private static Integer parseCoilResponsePdu(String pdu) {
        // 字节数位置
        byte byteCount = (byte) Integer.parseInt(pdu.substring(2, 4), 16);

        // 数据从第4位开始
        int dataStartIndex = 4;
        int dataEndIndex = dataStartIndex + byteCount * 2;

        if (pdu.length() < dataEndIndex) {
            throw new IllegalArgumentException("响应数据长度不足");
        }

        String dataHex = pdu.substring(dataStartIndex, dataEndIndex);

        // 对于单个线圈/输入，返回第一个字节的最低位
        int dataByte = Integer.parseInt(dataHex.substring(0, 2), 16);
        return dataByte & 0x01; // 取最低位
    }

    /**
     * 解析保持寄存器/输入寄存器响应 PDU（功能码 03/04）
     * <p>
     * PDU格式：功能码(1字节) + 字节数(1字节) + 数据(N字节)
     *
     * @param pdu PDU 十六进制字符串
     * @return 寄存器值（16位无符号整数）
     */
    private static Integer parseRegisterResponsePdu(String pdu) {
        byte byteCount = (byte) Integer.parseInt(pdu.substring(2, 4), 16);

        // 数据从第4位开始
        int dataStartIndex = 4;
        int dataEndIndex = dataStartIndex + byteCount * 2;

        if (pdu.length() < dataEndIndex) {
            throw new IllegalArgumentException("响应数据长度不足");
        }

        String dataHex = pdu.substring(dataStartIndex, dataEndIndex);

        // 假设返回的是 16 位无符号整数（大端模式）
        if (dataHex.length() == 4) {
            int highByte = Integer.parseInt(dataHex.substring(0, 2), 16);
            int lowByte = Integer.parseInt(dataHex.substring(2, 4), 16);
            return (highByte << 8) | lowByte;
        } else {
            throw new IllegalArgumentException("数据长度异常：" + dataHex);
        }
    }

    /**
     * 字节数组转十六进制字符串
     *
     * @param bytes 字节数组
     * @return 十六进制字符串（大写，无空格）
     */
    private static String bytesToHexString(byte[] bytes) {
        return HexUtil.encodeHexStr(bytes, false).toUpperCase();
    }

    /**
     * 验证事务ID范围
     *
     * @param transactionId 事务ID
     */
    private static void validateTransactionId(int transactionId) {
        if (transactionId < 0 || transactionId > 0xFFFF) {
            throw new IllegalArgumentException(
                    String.format("事务ID必须在0-65535范围内，当前值: %d", transactionId));
        }
    }

    /**
     * 验证单元ID范围
     *
     * @param unitId 单元ID
     */
    private static void validateUnitId(byte unitId) {
        int unitIdInt = unitId & 0xFF;
        if (unitIdInt < 1 || unitIdInt > 247) {
            throw new IllegalArgumentException(
                    String.format("单元ID必须在1-247范围内，当前值: %d", unitIdInt));
        }
    }

    /**
     * 验证功能码
     *
     * @param functionCode 功能码
     * @param isRead       是否为读取操作
     */
    private static void validateFunctionCode(int functionCode, boolean isRead) {
        if (isRead) {
            if (functionCode != 0x01 && functionCode != 0x02 && functionCode != 0x03 && functionCode != 0x04) {
                throw new IllegalArgumentException(
                        String.format("不支持的读取功能码: 0x%02X，支持的功能码: 0x01, 0x02, 0x03, 0x04", functionCode));
            }
        } else {
            if (functionCode != 0x05 && functionCode != 0x06 && functionCode != 0x0F && functionCode != 0x10) {
                throw new IllegalArgumentException(
                        String.format("不支持的写入功能码: 0x%02X，支持的功能码: 0x05, 0x06, 0x0F, 0x10", functionCode));
            }
        }
    }

    /**
     * 验证寄存器地址
     *
     * @param registerAddress 寄存器地址
     */
    private static void validateRegisterAddress(int registerAddress) {
        if (registerAddress < 0 || registerAddress > 0xFFFF) {
            throw new IllegalArgumentException(
                    String.format("寄存器地址必须在0-65535范围内，当前值: %d", registerAddress));
        }
    }

    /**
     * 验证寄存器数量
     *
     * @param registerCount 寄存器数量
     */
    private static void validateRegisterCount(int registerCount) {
        if (registerCount < 1 || registerCount > 125) {
            throw new IllegalArgumentException(
                    String.format("寄存器数量必须在1-125范围内，当前值: %d", registerCount));
        }
    }

}
