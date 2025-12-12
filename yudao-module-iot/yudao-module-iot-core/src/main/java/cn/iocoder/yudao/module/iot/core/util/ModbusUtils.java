package cn.iocoder.yudao.module.iot.core.util;

import lombok.Data;

/**
 * Modbus 工具类
 * <p>
 * 用于生成 Modbus RTU 命令和解析响应数据
 *
 * @author 芋道源码
 */
public class ModbusUtils {

    private static final int POLYNOMIAL = 0xA001;
    private static final int INITIAL_VALUE = 0xFFFF;

    /**
     * 生成 Modbus RTU 读取命令（默认功能码为 0x03）
     *
     * @param slaveId         从站ID
     * @param registerAddress 寄存器地址（低位字节）
     * @return Modbus 命令结果，包含完整帧和 CRC 校验码
     */
    public static ModbusCommand generateReadCommand(byte slaveId, int registerAddress) {
        return generateReadCommand(slaveId, 0x03, registerAddress, 1);
    }

    /**
     * 生成 Modbus RTU 读取命令
     *
     * @param slaveId         从站ID
     * @param functionCode    功能码（如 0x03-读保持寄存器, 0x04-读输入寄存器等）
     * @param registerAddress 寄存器地址（低位字节）
     * @return Modbus 命令结果，包含完整帧和 CRC 校验码
     */
    public static ModbusCommand generateReadCommand(byte slaveId, int functionCode, int registerAddress) {
        return generateReadCommand(slaveId, functionCode, registerAddress, 1);
    }

    /**
     * 生成 Modbus RTU 读取命令（完整版）
     *
     * @param slaveId         从站ID
     * @param functionCode    功能码（如 0x03-读保持寄存器, 0x04-读输入寄存器, 0x01-读线圈等）
     * @param registerAddress 寄存器地址（低位字节）
     * @param registerCount   寄存器数量 / 线圈数量（默认1）
     * @return Modbus 命令结果，包含完整帧和 CRC 校验码
     */
    public static ModbusCommand generateReadCommand(byte slaveId, int functionCode, int registerAddress, int registerCount) {
        // 构建数据帧：从站ID + 功能码 + 寄存器地址高位 + 寄存器地址低位 + 寄存器数量高位 + 寄存器数量低位
        byte[] dataFrame = new byte[]{
                slaveId,                                // 从站ID
                (byte) (functionCode & 0xFF),           // 功能码（用户指定）
                (byte) ((registerAddress >> 8) & 0xFF), // 寄存器地址高位
                (byte) (registerAddress & 0xFF),        // 寄存器地址低位
                (byte) ((registerCount >> 8) & 0xFF),   // 寄存器数量高位
                (byte) (registerCount & 0xFF)           // 寄存器数量低位
        };

        // 计算 CRC
        byte[] crcBytes = calculateCRC(dataFrame);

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
     * @param functionCode    功能码5或6
     * @param registerAddress 寄存器地址
     * @param value           写入值（功能码5：0xFF00或 0x0000；功能码6：实际值）
     * @return Modbus 命令结果
     */
    public static ModbusCommand generateWriteSingleCommand(byte slaveId, int functionCode, 
                                                            int registerAddress, int value) {
        // 构建数据帧：从站ID + 功能码 + 寄存器地址 + 写入值
        byte[] dataFrame = new byte[]{
                slaveId,                                // 从站ID
                (byte) (functionCode & 0xFF),           // 功能码（5 或 6）
                (byte) ((registerAddress >> 8) & 0xFF), // 寄存器地址高位
                (byte) (registerAddress & 0xFF),        // 寄存器地址低位
                (byte) ((value >> 8) & 0xFF),           // 写入值高位
                (byte) (value & 0xFF)                   // 写入值低位
        };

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
     * 计算 CRC16 Modbus 校验码
     *
     * @param data 待计算的数据
     * @return CRC 字节数组（低位在前，高位在后）
     */
    public static byte[] calculateCRC(byte[] data) {
        int crc = INITIAL_VALUE;

        for (byte b : data) {
            crc ^= (b & 0xFF);
            for (int i = 0; i < 8; i++) {
                if ((crc & 0x0001) != 0) {
                    crc >>= 1;
                    crc ^= POLYNOMIAL;
                } else {
                    crc >>= 1;
                }
            }
        }

        // 返回低位在前，高位在后
        return new byte[]{(byte) crc, (byte) (crc >> 8)};
    }

    /**
     * 字节数组转十六进制字符串
     *
     * @param bytes 字节数组
     * @return 十六进制字符串（大写，无空格）
     */
    public static String bytesToHexString(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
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

