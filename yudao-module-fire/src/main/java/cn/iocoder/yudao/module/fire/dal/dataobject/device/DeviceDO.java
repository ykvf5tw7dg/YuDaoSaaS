package cn.iocoder.yudao.module.fire.dal.dataobject.device;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 消防设备 DO
 *
 * @author eli
 */
@TableName("fire_device")
@KeySequence("fire_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 企业名称
     */
    private String enterpriseName;
    /**
     * 场所
     */
    private String place;
    /**
     * 类型编号
     */
    private String typeNo;
    /**
     * 设备类型
     */
    private String deviceType;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 设备SN
     */
    private String deviceSn;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 网络接入方式
     */
    private String networkAccessType;
    /**
     * 设备状态
     */
    private String deviceStatus;
    /**
     * 在线状态
     */
    private String onlineStatus;
    /**
     * 离线短信推送
     */
    private Boolean offlineSmsPush;
    /**
     * 是否检测
     */
    private Boolean isDetect;
    /**
     * 备注
     */
    private String remark;


}