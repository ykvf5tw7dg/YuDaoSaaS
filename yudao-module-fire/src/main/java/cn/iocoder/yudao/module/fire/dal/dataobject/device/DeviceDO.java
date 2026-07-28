package cn.iocoder.yudao.module.fire.dal.dataobject.device;

import lombok.*;
import java.math.BigDecimal;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.type.LongSetTypeHandler;

/**
 * 消防设备 DO（映射 iot_device 表）
 *
 * @author eli
 */
@TableName(value = "iot_device", autoResultMap = true)
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDO extends BaseDO {

    /**
     * 设备 ID，主键，自增
     */
    @TableId
    private Long id;

    // ========== iot_device 原有字段 ==========

    /**
     * 设备名称，在产品内唯一，用于标识设备
     */
    private String deviceName;
    /**
     * 设备备注名称
     */
    private String nickname;
    /**
     * 设备序列号（对应消防设备SN）
     */
    @TableField("serial_number")
    private String deviceSn;
    /**
     * 设备图片
     */
    private String picUrl;
    /**
     * 设备分组编号集合
     */
    @TableField(value = "group_ids", typeHandler = LongSetTypeHandler.class)
    private Set<Long> groupIds;
    /**
     * 产品 ID
     */
    private Long productId;
    /**
     * 产品 Key
     */
    private String productKey;
    /**
     * IoT 设备类型（0=直连设备, 1=网关子设备, 2=网关设备）
     */
    @TableField("device_type")
    private Integer iotDeviceType;
    /**
     * 网关设备 ID
     */
    private Long gatewayId;
    /**
     * 设备状态（0=未激活, 1=在线, 2=离线）
     */
    private Integer state;
    /**
     * 最后上线时间
     */
    private LocalDateTime onlineTime;
    /**
     * 最后离线时间
     */
    private LocalDateTime offlineTime;
    /**
     * 设备激活时间
     */
    private LocalDateTime activeTime;
    /**
     * OTA 固件编号
     */
    private Long firmwareId;
    /**
     * 设备密钥
     */
    private String deviceSecret;
    /**
     * 设备位置的纬度
     */
    private BigDecimal latitude;
    /**
     * 设备位置的经度
     */
    private BigDecimal longitude;
    /**
     * 设备配置，JSON 格式
     */
    private String config;

    // ========== 消防扩展字段 ==========

    /**
     * 企业ID
     */
    private Long enterpriseId;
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
     * 消防设备类型（字典 fire_device_type）
     */
    @TableField("fire_device_type")
    private String deviceType;
    /**
     * 设备型号
     */
    private String deviceModel;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 接入协议
     */
    private String accessProtocol;
    /**
     * 网络接入方式
     */
    private String networkAccessType;
    /**
     * 消防设备状态（正常/故障，字典 fire_device_status）
     */
    @TableField("fire_device_status")
    private String deviceStatus;
    /**
     * 在线状态（字典 fire_online_status）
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
     * 位置信息
     */
    private String locationInfo;
    /**
     * 安装时间
     */
    private LocalDateTime installTime;
    /**
     * 自定义参数
     */
    private String customParams;
    /**
     * 安装人员
     */
    private String installer;
    /**
     * 设备安装地址
     */
    private String installAddress;
    /**
     * 设备安装图片
     */
    private String installImage;
    /**
     * 备注
     */
    private String remark;
    /**
     * 场所编码
     */
    private String tenantCode;

    /**
     * 设备型号名称（末级节点名称）
     */
    private String deviceTypeName;
    /**
     * 设备型号编码（末级节点code）
     */
    private String deviceTypeCode;
    /**
     * 设备大类名称（顶级分类名称）
     */
    private String devicePTypeName;

}
