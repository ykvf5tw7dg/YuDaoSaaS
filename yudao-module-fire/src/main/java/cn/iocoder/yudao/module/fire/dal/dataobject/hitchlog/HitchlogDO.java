package cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 主机点位故障日志 DO
 *
 * @author eli
 */
@Deprecated
@TableName("fire_hitchlog")
@KeySequence("fire_hitchlog_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HitchlogDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;

    /**
     * 设备ID
     */
    private Long deviceId;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备SN
     */
    private String deviceSn;

    /**
     * 设备型号名称
     */
    private String deviceTypeName;

    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 场所ID
     */
    private Long placeId;

    /**
     * 场所名称
     */
    private String placeName;

    /**
     * 主机编号
     */
    private Integer deviceAddr;

    /**
     * 回路编号
     */
    private Integer loopAddr;

    /**
     * 探点地址
     */
    private Integer pointAddr;

    /**
     * 控制编号
     */
    private Integer ctrlNo;

    /**
     * 二次码
     */
    private String deviceCode;

    /**
     * 故障内容
     */
    private String hitchContent;

    /**
     * 故障状态（0未处理 1已处理 9主机复位）
     * 枚举 {@link cn.iocoder.yudao.module.fire.enums.DictTypeConstants#FIRE_HITCH_STATUS}
     */
    private Integer hitchStatus;

    /**
     * 备注
     */
    private String remark;

    /**
     * 处理时间
     */
    private LocalDateTime handTime;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 故障地址
     */
    private String address;

}
