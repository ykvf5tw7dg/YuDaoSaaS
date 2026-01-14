package cn.iocoder.yudao.module.iot.core.biz.dto;

import lombok.Data;

/**
 * IoT 设备信息查询 Request DTO
 *
 * @author 芋道源码
 */
@Data
public class IotDeviceGetReqDTO {

    /**
     * 设备编号
     */
    private Long id;

    /**
     * 产品标识
     */
    private String productKey;
    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备密码
     * <p>
     * 用于 Modbus 设备通过密码查询
     */
    private String devicePassword;

}