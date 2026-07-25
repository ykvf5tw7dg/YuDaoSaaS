package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec;

import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * 泰和安主机上报/下发内容编解码
 *
 * 上报内容（附录4）：二次码(4B) + 部件类型(1B)
 * 下发内容（附录6）：二次码(4B) + 部件类型(1B)
 *
 * @author eli
 */
@Slf4j
public class IotFireTaiheanContentCodec implements IotFireContentCodec {

    /** 二次码字节数 */
    private static final int SECONDARY_CODE_LEN = 4;
    /** 部件类型字节数 */
    private static final int PART_TYPE_LEN = 1;

    @Override
    public Map<String, Object> decodeUpstream(byte[] content, IotFireHostTypeEnum hostType) {
        Map<String, Object> result = new HashMap<>();
        // 原始内容 hex 兜底
        result.put("rawHex", encodeHex(content));
        if (content == null || content.length == 0) {
            return result;
        }
        // 二次码（4B），长度不足按实际解析
        int secLen = Math.min(SECONDARY_CODE_LEN, content.length);
        byte[] secBytes = new byte[secLen];
        System.arraycopy(content, 0, secBytes, 0, secLen);
        result.put("secondaryCode", HexUtil.encodeHexStr(secBytes).toUpperCase());
        // 部件类型（1B）
        int partOffset = SECONDARY_CODE_LEN;
        if (content.length > partOffset) {
            int partLen = Math.min(PART_TYPE_LEN, content.length - partOffset);
            byte[] partBytes = new byte[partLen];
            System.arraycopy(content, partOffset, partBytes, 0, partLen);
            result.put("partType", HexUtil.encodeHexStr(partBytes).toUpperCase());
        }
        return result;
    }

    @Override
    public byte[] encodeDownstream(Map<String, Object> params, IotFireHostTypeEnum hostType) {
        byte[] secBytes = hexToFixedBytes(toStr(params.get("secondaryCode")), SECONDARY_CODE_LEN);
        byte[] partBytes = hexToFixedBytes(toStr(params.get("partType")), PART_TYPE_LEN);
        byte[] result = new byte[SECONDARY_CODE_LEN + PART_TYPE_LEN];
        System.arraycopy(secBytes, 0, result, 0, SECONDARY_CODE_LEN);
        System.arraycopy(partBytes, 0, result, SECONDARY_CODE_LEN, PART_TYPE_LEN);
        return result;
    }

    private static String encodeHex(byte[] bytes) {
        return bytes == null ? "" : HexUtil.encodeHexStr(bytes).toUpperCase();
    }

    private static String toStr(Object obj) {
        return obj == null ? null : obj.toString();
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
