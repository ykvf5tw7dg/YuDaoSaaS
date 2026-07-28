package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec;

import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * 海湾H主机上报/下发内容编解码
 *
 * 上报内容（附录4）：回路(2B) + 点位(2B)
 * 下发内容（附录6）：二次码(3B) + 部件类型(1B) + 回路(2B) + 点位(2B)
 *
 * @author eli
 */
@Slf4j
public class IotFireHaiwanHContentCodec implements IotFireContentCodec {

    /** 二次码字节数 */
    private static final int SECONDARY_CODE_LEN = 3;
    /** 部件类型字节数 */
    private static final int PART_TYPE_LEN = 1;
    /** 回路字节数 */
    private static final int LOOP_LEN = 2;
    /** 点位字节数 */
    private static final int POINT_LEN = 2;

    @Override
    public Map<String, Object> decodeUpstream(byte[] content, IotFireHostTypeEnum hostType) {
        Map<String, Object> result = new HashMap<>();
        // 原始内容 hex 兜底
        result.put("rawHex", encodeHex(content));
        if (content == null || content.length == 0) {
            return result;
        }
        // 回路（2B，大端）
        if (content.length >= 2) {
            result.put("loop", readUint16(content, 0));
        }
        // 点位（2B，大端）
        if (content.length >= 4) {
            result.put("point", readUint16(content, 2));
        }
        return result;
    }

    @Override
    public byte[] encodeDownstream(Map<String, Object> params, IotFireHostTypeEnum hostType) {
        byte[] secBytes = hexToFixedBytes(toStr(params.get("secondaryCode")), SECONDARY_CODE_LEN);
        byte[] partBytes = hexToFixedBytes(toStr(params.get("partType")), PART_TYPE_LEN);
        int loop = toInt(params.get("loop"));
        int point = toInt(params.get("point"));
        int totalLen = SECONDARY_CODE_LEN + PART_TYPE_LEN + LOOP_LEN + POINT_LEN;
        byte[] result = new byte[totalLen];
        int offset = 0;
        System.arraycopy(secBytes, 0, result, offset, SECONDARY_CODE_LEN);
        offset += SECONDARY_CODE_LEN;
        System.arraycopy(partBytes, 0, result, offset, PART_TYPE_LEN);
        offset += PART_TYPE_LEN;
        writeUint16(result, offset, loop);
        offset += LOOP_LEN;
        writeUint16(result, offset, point);
        return result;
    }

    private static String encodeHex(byte[] bytes) {
        return bytes == null ? "" : HexUtil.encodeHexStr(bytes).toUpperCase();
    }

    private static String toStr(Object obj) {
        return obj == null ? null : obj.toString();
    }

    private static int toInt(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        try {
            return Integer.parseInt(obj.toString().trim());
        } catch (NumberFormatException e) {
            log.warn("[toInt][无法转换为 int: {}, 使用 0]", obj);
            return 0;
        }
    }

    private static int readUint16(byte[] b, int off) {
        return ((b[off] & 0xFF) << 8) | (b[off + 1] & 0xFF);
    }

    private static void writeUint16(byte[] b, int off, int val) {
        b[off] = (byte) ((val >> 8) & 0xFF);
        b[off + 1] = (byte) (val & 0xFF);
    }

    private static byte[] hexToFixedBytes(String hex, int len) {
        byte[] result = new byte[len];
        if (hex == null || hex.isEmpty()) {
            return result;
        }
        try {
            byte[] bytes = HexUtil.decodeHex(hex);
            if (bytes.length >= len) {
                System.arraycopy(bytes, bytes.length - len, result, 0, len);
            } else {
                System.arraycopy(bytes, 0, result, len - bytes.length, bytes.length);
            }
        } catch (Exception e) {
            log.warn("[hexToFixedBytes][hex 解析失败: {}, 使用 0 填充 len={}]", hex, len);
        }
        return result;
    }

}
