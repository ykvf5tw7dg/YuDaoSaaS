package cn.iocoder.yudao.module.fire.dal.dataobject.firelog;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 消防故障日志 DO
 *
 * 目前使用 TDengine 存储，不继承 BaseDO，不使用 @TableName / @TableId
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（dal/dataobject/hitchlog/HitchlogDO），保留供未来时序库聚合统计场景参考
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FireFaultLogDO implements Serializable {

    /**
     * 故障发生时间（毫秒时间戳，主键）
     */
    private Long ts;
    /**
     * 消息唯一 ID
     */
    private String eventId;
    /**
     * 事件类型 hex
     *
     * 例如说："0000"
     */
    private String eventType;
    /**
     * 事件名称
     *
     * 例如说："故障"
     */
    private String eventLabel;
    /**
     * 设备地址 hex（2B 原始）
     */
    private String deviceAddress;
    /**
     * 控制器号（从地址解析）
     */
    private Integer deviceAddr;
    /**
     * 回路号
     */
    private Integer loopAddr;
    /**
     * 点位号
     */
    private Integer pointAddr;
    /**
     * 控制编号（多线盘/总线盘专属）
     */
    private Integer ctrlNo;
    /**
     * 二次码
     */
    private String deviceCode;
    /**
     * 故障内容
     */
    private String faultContent;
    /**
     * 设备名称（冗余）
     */
    private String deviceName;
    /**
     * 设备 SN（冗余）
     */
    private String deviceSn;
    /**
     * 设备型号（冗余）
     */
    private String deviceTypeName;
    /**
     * 企业名称（冗余）
     */
    private String companyName;
    /**
     * 场所名称（冗余）
     */
    private String placeName;
    /**
     * 原始报文 hex
     */
    private String rawHex;

    // ========== TAG 字段 ==========

    /**
     * 设备编号
     */
    private Long deviceId;
    /**
     * 租户编号
     */
    private Long tenantId;

}
