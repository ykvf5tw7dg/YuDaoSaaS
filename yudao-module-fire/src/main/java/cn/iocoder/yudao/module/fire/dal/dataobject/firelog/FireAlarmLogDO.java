package cn.iocoder.yudao.module.fire.dal.dataobject.firelog;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 消防报警日志 DO
 *
 * 目前使用 TDengine 存储，不继承 BaseDO，不使用 @TableName / @TableId
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（dal/dataobject/alarmlog/AlarmlogDO），保留供未来时序库聚合统计场景参考
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FireAlarmLogDO implements Serializable {

    /**
     * 报警发生时间（毫秒时间戳，主键）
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
     * 例如说："报警"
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
     * 二次码
     */
    private String deviceCode;
    /**
     * 报警内容
     */
    private String alarmContent;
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
