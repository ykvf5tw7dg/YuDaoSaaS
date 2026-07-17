package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec;

import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * 山鹰主机上报/下发内容编解码
 *
 * 上报内容（附录4）：回路板号(2B) + 回路(2B) + 点位(2B)
 * 下发内容（附录6）：回路板号(2B) + 回路(2B) + 点位(2B)
 *
 * @author eli
 */
@Slf4j
public class IotFireShanyingContentCodec implements IotFireContentCodec {

    @Override
    public Map<String, Object> decodeUpstream(byte[] content, IotFireHostTypeEnum hostType) {
        Map<String, Object> result = new HashMap<>();
        // 原始内容 hex 兜底
        result.put("rawHex", encodeHex(content));
        if (content == null || content.length == 0) {
            return result;
        }
        // 回路板号（2B，大端）
        if (content.length >= 2) {
            result.put("boardNo", readUint16(content, 0));
        }
        // 回路（2B，大端）
        if (content.length >= 4) {
            result.put("loop", readUint16(content, 2));
        }
        // 点位（2B，大端）
        if (content.length >= 6) {
            result.put("point", readUint16(content, 4));
        }
        return result;
    }

    @Override
    public byte[] encodeDownstream(Map<String, Object> params, IotFireHostTypeEnum hostType) {
        int boardNo = toInt(params.get("boardNo"));
        int loop = toInt(params.get("loop"));
        int point = toInt(params.get("point"));
        byte[] result = new byte[6];
        writeUint16(result, 0, boardNo);
        writeUint16(result, 2, loop);
        writeUint16(result, 4, point);
        return result;
    }

    private static String encodeHex(byte[] bytes) {
        return bytes == null ? "" : HexUtil.encodeHexStr(bytes).toUpperCase();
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

}
