package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec;

import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;

import java.util.Map;

/**
 * IoT 消防上报/下发内容编解码器
 *
 * 按主机类型差异化实现"上报内容"与"下发内容"的编解码。
 * 不含事件类型/设备地址等帧头字段，仅处理内容体。
 *
 * @author eli
 */
public interface IotFireContentCodec {

    /**
     * 解码上报内容
     *
     * @param content 上报内容字节
     * @param hostType 主机类型
     * @return 解码结果（含解析字段与 rawHex 兜底）
     */
    Map<String, Object> decodeUpstream(byte[] content, IotFireHostTypeEnum hostType);

    /**
     * 编码下发内容
     *
     * @param params 下发参数
     * @param hostType 主机类型
     * @return 下发内容字节
     */
    byte[] encodeDownstream(Map<String, Object> params, IotFireHostTypeEnum hostType);

}
