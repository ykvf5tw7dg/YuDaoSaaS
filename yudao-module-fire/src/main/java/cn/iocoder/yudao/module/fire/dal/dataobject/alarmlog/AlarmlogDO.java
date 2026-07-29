package cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 报警日志 DO
 *
 * @author albert
 */
@TableName("fire_alarmlog")
@KeySequence("fire_alarmlog_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmlogDO extends BaseDO {

    /**
     * 报警日志主键
     */
    @TableId
    private Long id;
    /**
     * 关联设备ID
     */
    private Long deviceId;
    /**
     * 设备名称冗余
     */
    private String deviceName;
    /**
     * 设备SN冗余
     */
    private String deviceSn;
    /**
     * 设备型号
     */
    private String deviceTypeName;
    /**
     * 场所编码
     */
    private String tenantCode;
    /**
     * 所属企业ID
     */
    private Long companyId;
    /**
     * 企业名称冗余
     */
    private String companyName;
    /**
     * 场所ID
     */
    private Long placeId;
    /**
     * 场所名称冗余
     */
    private String placeName;
    /**
     * 报警类型编码（关联字典fire_alarm_type）
     */
    private String alarmTypeCode;
    /**
     * 报警类型名称冗余
     *
     * 枚举 {@link TODO fire_alarm_type 对应的类}
     */
    private String alarmTypeName;
    /**
     * 1火警 2故障报警 3预警
     */
    private Integer alarmBigType;
    /**
     * 控制器号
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
     * 点位二次码
     */
    private String deviceCode;
    /**
     * 报警详细内容
     */
    private String alarmContent;
    /**
     * 报警发生时间
     */
    private LocalDateTime alarmTime;
    /**
     * 消警状态 0未消警 1已消警，关联字典fire_alarm_status
     *
     * 枚举 {@link TODO fire_alarm_status 对应的类}
     */
    private Integer alarmStatus;
    /**
     * 处置确认状态 0未确认 1已确认 2核实中 9主机复位，关联fire_alarm_confirm_status
     *
     * 枚举 {@link TODO fire_alarm_confirm_status 对应的类}
     */
    private Integer confirmStatus;
    /**
     * 处置结果 2误报 4测试等
     */
    private Integer confirmResult;
    /**
     * 消警/处理完成时间
     */
    private LocalDateTime handTime;
    /**
     * 确认人账号/手机号
     */
    private String confirmPerson;
    /**
     * 报警位置纬度
     */
    private String latitude;
    /**
     * 报警位置经度
     */
    private String longitude;
    /**
     * 报警详细地址
     */
    private String address;
    /**
     * 处理备注
     */
    private String remark;


}