package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec;

import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;

import java.util.HashMap;
import java.util.Map;

/**
 * IoT 消防上报/下发内容编解码工厂
 *
 * 按主机类型返回对应的编解码实现，未匹配时回落到 OTHER。
 *
 * @author eli
 */
public class IotFireContentCodecFactory {

    private static final Map<IotFireHostTypeEnum, IotFireContentCodec> CACHE = new HashMap<>();

    static {
        CACHE.put(IotFireHostTypeEnum.TAIHEAN, new IotFireTaiheanContentCodec());
        CACHE.put(IotFireHostTypeEnum.HAIWAN, new IotFireHaiwanContentCodec());
        CACHE.put(IotFireHostTypeEnum.HAIWAN_H, new IotFireHaiwanHContentCodec());
        CACHE.put(IotFireHostTypeEnum.SHANYING, new IotFireShanyingContentCodec());
        CACHE.put(IotFireHostTypeEnum.OTHER, new IotFireOtherContentCodec());
    }

    /**
     * 根据主机类型获取编解码器
     *
     * @param hostType 主机类型
     * @return 编解码器（hostType 为 null 或未匹配时返回 OTHER 实现）
     */
    public static IotFireContentCodec get(IotFireHostTypeEnum hostType) {
        if (hostType == null) {
            return CACHE.get(IotFireHostTypeEnum.OTHER);
        }
        return CACHE.getOrDefault(hostType, CACHE.get(IotFireHostTypeEnum.OTHER));
    }

}
