package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp;

import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * IoT 消防 TCP 协议帧数据结构
 *
 * @author eli
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IotFireTcpFrame {

    /**
     * 主机标识（null 表示无主机标识，对应青鸟等"其它"主机）
     */
    private Byte hostId;
    /**
     * 主机类型
     */
    private IotFireHostTypeEnum hostType;
    /**
     * 设备动作（0x01认证/0x02事件/0x05心跳/0x03下发等）
     */
    private byte action;
    /**
     * body 内容
     */
    private byte[] body;

    /**
     * 获取 body 的十六进制大写字符串
     *
     * @return 十六进制大写字符串
     */
    public String getBodyHex() {
        if (body == null) {
            return "";
        }
        return HexUtil.encodeHexStr(body).toUpperCase();
    }

}
