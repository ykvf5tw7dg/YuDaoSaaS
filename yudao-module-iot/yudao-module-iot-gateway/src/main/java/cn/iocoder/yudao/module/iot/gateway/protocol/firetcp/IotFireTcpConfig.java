package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * IoT 消防 TCP 协议配置
 *
 * @author eli
 */
@Data
public class IotFireTcpConfig {

    /**
     * 最大连接数
     */
    @NotNull(message = "最大连接数不能为空")
    @Min(value = 1, message = "最大连接数必须大于 0")
    private Integer maxConnections = 1000;

    /**
     * 空闲超时（毫秒），略大于 90s 心跳
     */
    @NotNull(message = "空闲超时时间不能为空")
    @Min(value = 1000, message = "空闲超时时间必须大于 1000 毫秒")
    private Long keepAliveTimeoutMs = 120000L;

    /**
     * 消防网关产品 productKey（用于 MAC→设备查找）
     */
    @NotEmpty(message = "消防网关产品 productKey 不能为空")
    private String productKey;

    /**
     * 默认主机号（认证应答时返回）
     */
    private Integer defaultHostNo = 1;

    /**
     * 是否开启原始协议消息记录（开启后，上行/下行原始报文将写入独立日志文件，
     * 同时在无真实设备连接时 mock 掉异常环节，使消息链路可以走通）
     */
    private Boolean messageLogEnabled = false;

}
