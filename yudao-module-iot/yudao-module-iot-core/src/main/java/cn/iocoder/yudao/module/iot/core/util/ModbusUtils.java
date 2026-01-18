package cn.iocoder.yudao.module.iot.core.util;

import cn.hutool.core.util.HexUtil;
import lombok.Data;

/**
 * Modbus 工具类
 * <p>
 * 用于生成 Modbus RTU 命令和解析响应数据
 *
 * @author 芋道源码
 */
public class ModbusUtils {

    // CRC16-Modbus 查找表（高位）
    private static final byte[] CRC16_TAB_H = {
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40, (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41,
            (byte) 0x01, (byte) 0xC0, (byte) 0x80, (byte) 0x41, (byte) 0x00, (byte) 0xC1, (byte) 0x81, (byte) 0x40
    };

    // CRC16-Modbus 查找表（低位）
    private static final byte[] CRC16_TAB_L = {
            (byte) 0x00, (byte) 0xC0, (byte) 0xC1, (byte) 0x01, (byte) 0xC3, (byte) 0x03, (byte) 0x02, (byte) 0xC2,
            (byte) 0xC6, (byte) 0x06, (byte) 0x07, (byte) 0xC7, (byte) 0x05, (byte) 0xC5, (byte) 0xC4, (byte) 0x04,
            (byte) 0xCC, (byte) 0x0C, (byte) 0x0D, (byte) 0xCD, (byte) 0x0F, (byte) 0xCF, (byte) 0xCE, (byte) 0x0E,
            (byte) 0x0A, (byte) 0xCA, (byte) 0xCB, (byte) 0x0B, (byte) 0xC9, (byte) 0x09, (byte) 0x08, (byte) 0xC8,
            (byte) 0xD8, (byte) 0x18, (byte) 0x19, (byte) 0xD9, (byte) 0x1B, (byte) 0xDB, (byte) 0xDA, (byte) 0x1A,
            (byte) 0x1E, (byte) 0xDE, (byte) 0xDF, (byte) 0x1F, (byte) 0xDD, (byte) 0x1D, (byte) 0x1C, (byte) 0xDC,
            (byte) 0x14, (byte) 0xD4, (byte) 0xD5, (byte) 0x15, (byte) 0xD7, (byte) 0x17, (byte) 0x16, (byte) 0xD6,
            (byte) 0xD2, (byte) 0x12, (byte) 0x13, (byte) 0xD3, (byte) 0x11, (byte) 0xD1, (byte) 0xD0, (byte) 0x10,
            (byte) 0xF0, (byte) 0x30, (byte) 0x31, (byte) 0xF1, (byte) 0x33, (byte) 0xF3, (byte) 0xF2, (byte) 0x32,
            (byte) 0x36, (byte) 0xF6, (byte) 0xF7, (byte) 0x37, (byte) 0xF5, (byte) 0x35, (byte) 0x34, (byte) 0xF4,
            (byte) 0x3C, (byte) 0xFC, (byte) 0xFD, (byte) 0x3D, (byte) 0xFF, (byte) 0x3F, (byte) 0x3E, (byte) 0xFE,
            (byte) 0xFA, (byte) 0x3A, (byte) 0x3B, (byte) 0xFB, (byte) 0x39, (byte) 0xF9, (byte) 0xF8, (byte) 0x38,
            (byte) 0x28, (byte) 0xE8, (byte) 0xE9, (byte) 0x29, (byte) 0xEB, (byte) 0x2B, (byte) 0x2A, (byte) 0xEA,
            (byte) 0xEE, (byte) 0x2E, (byte) 0x2F, (byte) 0xEF, (byte) 0x2D, (byte) 0xED, (byte) 0xEC, (byte) 0x2C,
            (byte) 0xE4, (byte) 0x24, (byte) 0x25, (byte) 0xE5, (byte) 0x27, (byte) 0xE7, (byte) 0xE6, (byte) 0x26,
            (byte) 0x22, (byte) 0xE2, (byte) 0xE3, (byte) 0x23, (byte) 0xE1, (byte) 0x21, (byte) 0x20, (byte) 0xE0,
            (byte) 0xA0, (byte) 0x60, (byte) 0x61, (byte) 0xA1, (byte) 0x63, (byte) 0xA3, (byte) 0xA2, (byte) 0x62,
            (byte) 0x66, (byte) 0xA6, (byte) 0xA7, (byte) 0x67, (byte) 0xA5, (byte) 0x65, (byte) 0x64, (byte) 0xA4,
            (byte) 0x6C, (byte) 0xAC, (byte) 0xAD, (byte) 0x6D, (byte) 0xAF, (byte) 0x6F, (byte) 0x6E, (byte) 0xAE,
            (byte) 0xAA, (byte) 0x6A, (byte) 0x6B, (byte) 0xAB, (byte) 0x69, (byte) 0xA9, (byte) 0xA8, (byte) 0x68,
            (byte) 0x78, (byte) 0xB8, (byte) 0xB9, (byte) 0x79, (byte) 0xBB, (byte) 0x7B, (byte) 0x7A, (byte) 0xBA,
            (byte) 0xBE, (byte) 0x7E, (byte) 0x7F, (byte) 0xBF, (byte) 0x7D, (byte) 0xBD, (byte) 0xBC, (byte) 0x7C,
            (byte) 0xB4, (byte) 0x74, (byte) 0x75, (byte) 0xB5, (byte) 0x77, (byte) 0xB7, (byte) 0xB6, (byte) 0x76,
            (byte) 0x72, (byte) 0xB2, (byte) 0xB3, (byte) 0x73, (byte) 0xB1, (byte) 0x71, (byte) 0x70, (byte) 0xB0,
            (byte) 0x50, (byte) 0x90, (byte) 0x91, (byte) 0x51, (byte) 0x93, (byte) 0x53, (byte) 0x52, (byte) 0x92,
            (byte) 0x96, (byte) 0x56, (byte) 0x57, (byte) 0x97, (byte) 0x55, (byte) 0x95, (byte) 0x94, (byte) 0x54,
            (byte) 0x9C, (byte) 0x5C, (byte) 0x5D, (byte) 0x9D, (byte) 0x5F, (byte) 0x9F, (byte) 0x9E, (byte) 0x5E,
            (byte) 0x5A, (byte) 0x9A, (byte) 0x9B, (byte) 0x5B, (byte) 0x99, (byte) 0x59, (byte) 0x58, (byte) 0x98,
            (byte) 0x88, (byte) 0x48, (byte) 0x49, (byte) 0x89, (byte) 0x4B, (byte) 0x8B, (byte) 0x8A, (byte) 0x4A,
            (byte) 0x4E, (byte) 0x8E, (byte) 0x8F, (byte) 0x4F, (byte) 0x8D, (byte) 0x4D, (byte) 0x4C, (byte) 0x8C,
            (byte) 0x44, (byte) 0x84, (byte) 0x85, (byte) 0x45, (byte) 0x87, (byte) 0x47, (byte) 0x46, (byte) 0x86,
            (byte) 0x82, (byte) 0x42, (byte) 0x43, (byte) 0x83, (byte) 0x41, (byte) 0x81, (byte) 0x80, (byte) 0x40
    };

    /**
     * 生成 Modbus RTU 读取命令
     *
     * @param slaveId         从站ID
     * @param functionCode    功能码（0x01-读线圈, 0x02-读离散量输入, 0x03-读保持寄存器, 0x04-读输入寄存器）
     * @param registerAddress 寄存器地址
     * @param registerCount   寄存器数量 / 线圈数量
     * @param bigEndian       CRC 字节序（true=高位在前, false=低位在前/Modbus标准）
     * @return Modbus 命令结果，包含完整帧和 CRC 校验码
     */
    public static ModbusCommand generateReadCommand(byte slaveId, int functionCode, int registerAddress, int registerCount, boolean bigEndian) {
        // 验证参数
        validateModbusParams(slaveId, functionCode, registerAddress, registerCount);

        // 构建数据帧：从站ID + 功能码 + 寄存器地址 + 寄存器数量
        // 注意：Modbus 协议标准规定数据帧部分始终使用大端模式（高位在前）
        byte[] dataFrame = new byte[6];
        dataFrame[0] = slaveId;  // 从站ID
        dataFrame[1] = (byte) (functionCode & 0xFF);  // 功能码

        // 寄存器地址（始终使用大端模式，这是 Modbus 协议标准）
        dataFrame[2] = (byte) ((registerAddress >> 8) & 0xFF);  // 高位
        dataFrame[3] = (byte) (registerAddress & 0xFF);         // 低位

        // 寄存器数量（始终使用大端模式，这是 Modbus 协议标准）
        dataFrame[4] = (byte) ((registerCount >> 8) & 0xFF);    // 高位
        dataFrame[5] = (byte) (registerCount & 0xFF);           // 低位

        // 计算 CRC（CRC16-Modbus 算法返回 [低位, 高位]）
        byte[] crcBytes = calculateCRC(dataFrame);

        // 根据字节序调整 CRC 的字节顺序
        // Modbus RTU 标准：CRC 低位在前，高位在后 [0x0A, 0x84]
        // 部分设备要求：CRC 高位在前，低位在后 [0x84, 0x0A]
        if (bigEndian) {
            // 大端模式：交换 CRC 字节顺序，变为高位在前
            // 例如：CRC=0x840A，从 [0x0A, 0x84] 变为 [0x84, 0x0A]
            byte temp = crcBytes[0];
            crcBytes[0] = crcBytes[1];
            crcBytes[1] = temp;
        }
        // 小端模式（Modbus 标准）：保持 CRC 原始顺序（低位在前）
        // 例如：CRC=0x840A，保持 [0x0A, 0x84]

        // 生成完整帧（数据帧 + CRC）
        String fullFrame = bytesToHexString(dataFrame) + bytesToHexString(crcBytes);
        String crcHex = bytesToHexString(crcBytes);

        ModbusCommand command = new ModbusCommand();
        command.setFullFrame(fullFrame);
        command.setCrcHex(crcHex);
        command.setDataFrame(dataFrame);
        command.setCrcBytes(crcBytes);
        return command;
    }

    /**
     * 生成 Modbus RTU 写单个线圈/寄存器命令
     * <p>
     * 功能码5：写单个线圈（ON=0xFF00, OFF=0x0000）<br>
     * 功能码6：写单个保持寄存器（实际值）
     *
     * @param slaveId         从站ID
     * @param functionCode    功能码（0x05-写单个线圈, 0x06-写单个寄存器）
     * @param registerAddress 寄存器地址
     * @param value           写入值
     * @param bigEndian       CRC 字节序（true=高位在前, false=低位在前/Modbus标准）
     * @return Modbus 命令结果
     */
    public static ModbusCommand generateWriteSingleCommand(byte slaveId, int functionCode,
                                                           int registerAddress, int value, boolean bigEndian) {
        // 验证参数
        validateWriteParams(slaveId, functionCode, registerAddress);

        // 构建数据帧：从站ID + 功能码 + 寄存器地址 + 写入值
        // 注意：Modbus 协议标准规定数据帧部分始终使用大端模式（高位在前）
        byte[] dataFrame = new byte[6];
        dataFrame[0] = slaveId;  // 从站ID
        dataFrame[1] = (byte) (functionCode & 0xFF);  // 功能码

        // 寄存器地址（始终使用大端模式，这是 Modbus 协议标准）
        dataFrame[2] = (byte) ((registerAddress >> 8) & 0xFF);  // 高位
        dataFrame[3] = (byte) (registerAddress & 0xFF);         // 低位

        // 写入值（始终使用大端模式，这是 Modbus 协议标准）
        dataFrame[4] = (byte) ((value >> 8) & 0xFF);            // 高位
        dataFrame[5] = (byte) (value & 0xFF);                   // 低位

        // 计算 CRC（CRC16-Modbus 算法返回 [低位, 高位]）
        byte[] crcBytes = calculateCRC(dataFrame);

        // 根据字节序调整 CRC 的字节顺序
        // Modbus RTU 标准：CRC 低位在前，高位在后 [0x0A, 0x84]
        // 部分设备要求：CRC 高位在前，低位在后 [0x84, 0x0A]
        if (bigEndian) {
            // 大端模式：交换 CRC 字节顺序，变为高位在前
            // 例如：CRC=0x840A，从 [0x0A, 0x84] 变为 [0x84, 0x0A]
            byte temp = crcBytes[0];
            crcBytes[0] = crcBytes[1];
            crcBytes[1] = temp;
        }
        // 小端模式（Modbus 标准）：保持 CRC 原始顺序（低位在前）
        // 例如：CRC=0x840A，保持 [0x0A, 0x84]

        // 生成完整帧
        String fullFrame = bytesToHexString(dataFrame) + bytesToHexString(crcBytes);
        String crcHex = bytesToHexString(crcBytes);

        ModbusCommand command = new ModbusCommand();
        command.setFullFrame(fullFrame);
        command.setCrcHex(crcHex);
        command.setDataFrame(dataFrame);
        command.setCrcBytes(crcBytes);
        return command;
    }

    /**
     * 生成 Modbus RTU 写多个线圈/寄存器命令
     * <p>
     * 功能砄15：写多个线圈<br>
     * 功能砄16：写多个保持寄存器
     *
     * @param slaveId         从站ID
     * @param functionCode    功能砄15或16
     * @param registerAddress 寄存器起始地址
     * @param count           寄存器数量
     * @param data            要写入的数据字节
     * @return Modbus 命令结果
     */
    public static ModbusCommand generateWriteMultipleCommand(byte slaveId, int functionCode,
                                                             int registerAddress, int count, byte[] data) {
        int byteCount = data.length;

        // 构建数据帧
        byte[] dataFrame = new byte[7 + byteCount];
        dataFrame[0] = slaveId;                                // 从站ID
        dataFrame[1] = (byte) (functionCode & 0xFF);           // 功能码（15 或 16）
        dataFrame[2] = (byte) ((registerAddress >> 8) & 0xFF); // 寄存器地址高位
        dataFrame[3] = (byte) (registerAddress & 0xFF);        // 寄存器地址低位
        dataFrame[4] = (byte) ((count >> 8) & 0xFF);           // 寄存器数量高位
        dataFrame[5] = (byte) (count & 0xFF);                  // 寄存器数量低位
        dataFrame[6] = (byte) byteCount;                       // 字节数
        System.arraycopy(data, 0, dataFrame, 7, byteCount);   // 数据

        // 计算 CRC
        byte[] crcBytes = calculateCRC(dataFrame);

        // 生成完整帧
        String fullFrame = bytesToHexString(dataFrame) + bytesToHexString(crcBytes);
        String crcHex = bytesToHexString(crcBytes);

        ModbusCommand command = new ModbusCommand();
        command.setFullFrame(fullFrame);
        command.setCrcHex(crcHex);
        command.setDataFrame(dataFrame);
        command.setCrcBytes(crcBytes);
        return command;
    }

    /**
     * 验证 Modbus 响应是否与请求命令匹配（用于写命令的回显验证）
     * <p>
     * 对于写命令，设备成功执行后会返回相同的命令（回显）
     *
     * @param requestCommand  请求命令（十六进制字符串）
     * @param responseCommand 响应命令（十六进制字符串）
     * @return true=匹配（命令执行成功），false=不匹配
     */
    public static boolean validateWriteResponse(String requestCommand, String responseCommand) {
        if (requestCommand == null || responseCommand == null) {
            return false;
        }

        // 去除空格，转大写
        String request = requestCommand.replace(" ", "").toUpperCase();
        String response = responseCommand.replace(" ", "").toUpperCase();

        // 对于功能砄05/06（写单个），响应应与请求完全相同
        return request.equals(response);
    }

    /**
     * 从写命令响应中解析执行结果
     *
     * @param hexResponse 响应数据
     * @return true=成功，false=失败或异常
     */
    public static boolean parseWriteResponse(String hexResponse) {
        try {
            if (hexResponse == null || hexResponse.length() < 12) {
                return false;
            }

            hexResponse = hexResponse.replace(" ", "").toUpperCase();

            // 检查是否为异常响应（功能码0x85, 0x86, 0x8F, 0x90）
            String functionCodeHex = hexResponse.substring(2, 4);
            int functionCode = Integer.parseInt(functionCodeHex, 16);

            // 异常响应的功能码最高位为1（即原功能码 + 0x80）
            return (functionCode & 0x80) == 0;

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 从 Modbus 请求命令中解析寄存器地址
     * <p>
     * 注意：这是从请求命令（发送给设备的命令）中解析，不是从响应中解析
     *
     * @param hexCommand HEX 格式的请求命令，例如："0103000100015984CA"
     * @return 寄存器地址（十进制）
     */
    public static Integer parseRegisterAddressFromRequest(String hexCommand) {
        try {
            if (hexCommand == null || hexCommand.length() < 12) {
                return null;
            }

            // 去除空格，转大写
            hexCommand = hexCommand.replace(" ", "").toUpperCase();

            // 请求格式：从站ID(1字节) + 功能码(1字节) + 寄存器地址(2字节) + 寄存器数量(2字节) + CRC(2字节)
            // 例如："01 03 00 01 00 01 84 CA"
            //        从站 功能 地址高 地址低 数量高 数量低  CRC

            // 提取寄存器地址（第5-6位和第7-8位，即索引4-7）
            String addressHex = hexCommand.substring(4, 8);

            // 大端模式：高位在前
            int highByte = Integer.parseInt(addressHex.substring(0, 2), 16);
            int lowByte = Integer.parseInt(addressHex.substring(2, 4), 16);
            return (highByte << 8) | lowByte;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 解析 Modbus RTU 响应数据（HEX格式）
     * <p>
     * 支持功能码：
     * - 01/02: 读线圈/离散量输入（位数据）
     * - 03/04: 读保持寄存器/输入寄存器（16位数据）
     *
     * @param hexResponse HEX 格式的响应数据，例如："01030200640079" 或 "40020100B5B4"
     * @return 解析出的寄存器值（十进制），对于位数据返回 0 或 1
     */
    public static Integer parseResponse(String hexResponse) {
        try {
            if (hexResponse == null || hexResponse.length() < 10) {
                throw new IllegalArgumentException("响应数据长度不足");
            }

            // 去除空格，转大写
            hexResponse = hexResponse.replace(" ", "").toUpperCase();

            // 验证是否为有效的十六进制字符串
            if (!hexResponse.matches("[0-9A-F]+")) {
                throw new IllegalArgumentException("响应数据包含非法字符");
            }

            // 解析功能码
            int functionCode = Integer.parseInt(hexResponse.substring(2, 4), 16);

            // 根据功能码选择解析方式
            if (functionCode == 0x01 || functionCode == 0x02) {
                // 功能码 01/02：读线圈/离散量输入（位数据）
                return parseCoilResponse(hexResponse);
            } else if (functionCode == 0x03 || functionCode == 0x04) {
                // 功能码 03/04：读保持寄存器/输入寄存器（16位数据）
                return parseRegisterResponse(hexResponse);
            } else {
                throw new IllegalArgumentException("不支持的功能码: 0x" + Integer.toHexString(functionCode));
            }

        } catch (Exception e) {
            throw new RuntimeException("解析 Modbus 响应失败：" + e.getMessage(), e);
        }
    }

    /**
     * 解析线圈/离散量输入响应（功能码 01/02）
     * <p>
     * 响应格式：从站ID(1字节) + 功能码(1字节) + 字节数(1字节) + 数据(N字节) + CRC(2字节)
     * 例如："40 02 01 00 B5 B4"
     *       从站 功能 字节 数据  CRC
     *
     * @param hexResponse 响应数据
     * @return 第一个线圈/输入的状态（0 或 1）
     */
    private static Integer parseCoilResponse(String hexResponse) {
        // 字节数位置
        byte byteCount = (byte) Integer.parseInt(hexResponse.substring(4, 6), 16);

        // 数据从第6位开始
        int dataStartIndex = 6;
        int dataEndIndex = dataStartIndex + byteCount * 2;

        if (hexResponse.length() < dataEndIndex + 4) { // 数据 + CRC(4个字符)
            throw new IllegalArgumentException("响应数据长度不足");
        }

        String dataHex = hexResponse.substring(dataStartIndex, dataEndIndex);

        // 对于单个线圈/输入，返回第一个字节的最低位
        // 例如："00" -> 0（断开），"01" -> 1（闭合）
        int dataByte = Integer.parseInt(dataHex.substring(0, 2), 16);
        return dataByte & 0x01; // 取最低位
    }

    /**
     * 解析保持寄存器/输入寄存器响应（功能码 03/04）
     * <p>
     * 响应格式：从站ID(1字节) + 功能码(1字节) + 字节数(1字节) + 数据(N字节) + CRC(2字节)
     * 例如："01 03 02 00 64 00 79"
     *       从站 功能 字节  高位 低位  CRC
     *
     * @param hexResponse 响应数据
     * @return 寄存器值（16位无符号整数）
     */
    private static Integer parseRegisterResponse(String hexResponse) {
        byte byteCount = (byte) Integer.parseInt(hexResponse.substring(4, 6), 16);

        // 数据从第6位开始，长度为 byteCount * 2（每个字节2个十六进制字符）
        int dataStartIndex = 6;
        int dataEndIndex = dataStartIndex + byteCount * 2;

        if (hexResponse.length() < dataEndIndex + 4) { // 数据 + CRC(4个字符)
            throw new IllegalArgumentException("响应数据长度不足");
        }

        String dataHex = hexResponse.substring(dataStartIndex, dataEndIndex);

        // 假设返回的是 16 位无符号整数（大端模式）
        // 例如："0064" -> 100
        if (dataHex.length() == 4) {
            int highByte = Integer.parseInt(dataHex.substring(0, 2), 16);
            int lowByte = Integer.parseInt(dataHex.substring(2, 4), 16);
            return (highByte << 8) | lowByte;
        } else {
            throw new IllegalArgumentException("数据长度异常：" + dataHex);
        }
    }

    /**
     * 计算 CRC16 Modbus 校验码（查表法，高性能）
     *
     * @param data 待计算的数据
     * @return CRC 字节数组（低位在前，高位在后）
     */
    public static byte[] calculateCRC(byte[] data) {
        int ucCRCHi = 0xFF;  // CRC 高位初始化
        int ucCRCLo = 0xFF;  // CRC 低位初始化
        int iIndex;

        for (byte b : data) {
            iIndex = (ucCRCLo ^ (b & 0xFF)) & 0xFF;
            ucCRCLo = ucCRCHi ^ (CRC16_TAB_H[iIndex] & 0xFF);
            ucCRCHi = CRC16_TAB_L[iIndex] & 0xFF;
        }

        // 注意：经过循环后，ucCRCLo 实际存储的是高位，ucCRCHi 实际存储的是低位
        // 所以返回时需要交换顺序，确保返回 [低位, 高位]
        return new byte[]{(byte) ucCRCHi, (byte) ucCRCLo};
    }

    /**
     * 字节数组转十六进制字符串
     *
     * @param bytes 字节数组
     * @return 十六进制字符串（大写，无空格）
     */
    public static String bytesToHexString(byte[] bytes) {
        // 使用 Hutool 的 HexUtil 提升性能
        return HexUtil.encodeHexStr(bytes, false).toUpperCase();
    }

    /**
     * 十六进制字符串转字节数组
     *
     * @param hexString 十六进制字符串
     * @return 字节数组
     */
    public static byte[] hexStringToBytes(String hexString) {
        hexString = hexString.replace(" ", "").toUpperCase();
        int len = hexString.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hexString.charAt(i), 16) << 4)
                    + Character.digit(hexString.charAt(i + 1), 16));
        }
        return data;
    }

    /**
     * 验证 Modbus 读取命令参数
     *
     * @param slaveId         从站ID
     * @param functionCode    功能码
     * @param registerAddress 寄存器地址
     * @param registerCount   寄存器数量
     */
    private static void validateModbusParams(byte slaveId, int functionCode,
                                             int registerAddress, int registerCount) {
        // 验证从站 ID (1-247)
        int slaveIdInt = slaveId & 0xFF;
        if (slaveIdInt < 1 || slaveIdInt > 247) {
            throw new IllegalArgumentException(
                    String.format("从站ID必须在1-247范围内，当前值: %d", slaveIdInt));
        }

        // 验证功能码（读取功能码：01, 02, 03, 04）
        if (!isValidReadFunctionCode(functionCode)) {
            throw new IllegalArgumentException(
                    String.format("不支持的读取功能码: 0x%02X，支持的功能码: 0x01, 0x02, 0x03, 0x04", functionCode));
        }

        // 验证寄存器地址 (0-65535)
        if (registerAddress < 0 || registerAddress > 0xFFFF) {
            throw new IllegalArgumentException(
                    String.format("寄存器地址必须在0-65535范围内，当前值: %d", registerAddress));
        }

        // 验证寄存器数量 (1-125)
        if (registerCount < 1 || registerCount > 125) {
            throw new IllegalArgumentException(
                    String.format("寄存器数量必须在1-125范围内，当前值: %d", registerCount));
        }
    }

    /**
     * 验证 Modbus 写入命令参数
     *
     * @param slaveId         从站ID
     * @param functionCode    功能码
     * @param registerAddress 寄存器地址
     */
    private static void validateWriteParams(byte slaveId, int functionCode, int registerAddress) {
        // 验证从站 ID (1-247)
        int slaveIdInt = slaveId & 0xFF;
        if (slaveIdInt < 1 || slaveIdInt > 247) {
            throw new IllegalArgumentException(
                    String.format("从站ID必须在1-247范围内，当前值: %d", slaveIdInt));
        }

        // 验证功能码（写入功能码：05, 06, 15, 16）
        if (!isValidWriteFunctionCode(functionCode)) {
            throw new IllegalArgumentException(
                    String.format("不支持的写入功能码: 0x%02X，支持的功能码: 0x05, 0x06, 0x0F, 0x10", functionCode));
        }

        // 验证寄存器地址 (0-65535)
        if (registerAddress < 0 || registerAddress > 0xFFFF) {
            throw new IllegalArgumentException(
                    String.format("寄存器地址必须在0-65535范围内，当前值: %d", registerAddress));
        }
    }

    /**
     * 判断是否为有效的读取功能码
     *
     * @param code 功能码
     * @return true=有效，false=无效
     */
    private static boolean isValidReadFunctionCode(int code) {
        return code == 0x01 || code == 0x02 || code == 0x03 || code == 0x04;
    }

    /**
     * 判断是否为有效的写入功能码
     *
     * @param code 功能码
     * @return true=有效，false=无效
     */
    private static boolean isValidWriteFunctionCode(int code) {
        return code == 0x05 || code == 0x06 || code == 0x0F || code == 0x10;
    }

    /**
     * Modbus 命令结果
     */
    @Data
    public static class ModbusCommand {
        /**
         * 完整的数据帧（十六进制字符串）
         */
        private String fullFrame;

        /**
         * CRC 校验码（十六进制字符串）
         */
        private String crcHex;

        /**
         * 数据帧字节数组
         */
        private byte[] dataFrame;

        /**
         * CRC 字节数组
         */
        private byte[] crcBytes;
    }

}

