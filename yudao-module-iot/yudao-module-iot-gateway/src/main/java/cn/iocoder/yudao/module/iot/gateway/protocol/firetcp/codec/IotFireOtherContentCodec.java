package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec;

import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;
import lombok.extern.slf4j.Slf4j;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 其它主机上报/下发内容编解码
 *
 * 上报内容（附录4）：ASCII 文本，按字符 'P' 分割为回路号+点位号（如 "01P0001" = 回路01 + 点位0001）
 * 下发内容（附录6）：回路(2B) + 点位(2B)
 *
 * @author eli
 */
@Slf4j
public class IotFireOtherContentCodec implements IotFireContentCodec {

    /** 回路/点位分隔字符 */
    private static final char SEPARATOR = 'P';

    @Override
    public Map<String, Object> decodeUpstream(byte[] content, IotFireHostTypeEnum hostType) {
        Map<String, Object> result = new HashMap<>();
        // 原始内容 hex 兜底
        result.put("rawHex", encodeHex(content));
        if (content == null || content.length == 0) {
            result.put("rawText", "");
            result.put("loop", "");
            return result;
        }
        // 整个 content 当 ASCII 文本
        String text = new String(content, StandardCharsets.US_ASCII);
        result.put("rawText", text);
        // 按字符 'P' 分割
        int pIdx = text.indexOf(SEPARATOR);
        if (pIdx < 0) {
            // 无 'P'：loop=整串，point=null
            result.put("loop", text);
        } else {
            result.put("loop", text.substring(0, pIdx));
            result.put("point", text.substring(pIdx + 1));
        }
        return result;
    }

    @Override
    public byte[] encodeDownstream(Map<String, Object> params, IotFireHostTypeEnum hostType) {
        int loop = toInt(params.get("loop"));
        int point = toInt(params.get("point"));
        byte[] result = new byte[4];
        writeUint16(result, 0, loop);
        writeUint16(result, 2, point);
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

    private static void writeUint16(byte[] b, int off, int val) {
        b[off] = (byte) ((val >> 8) & 0xFF);
        b[off + 1] = (byte) (val & 0xFF);
    }

}
