package cn.iocoder.yudao.module.fire.dal.dataobject.iotcard;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 物联网卡 DO
 *
 * @author eli
 */
@TableName("fire_iot_card")
@KeySequence("fire_iot_card_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IotCardDO extends BaseDO {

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
     * 设备SN
     */
    private String deviceSn;
    /**
     * 运营商
     *
     * 枚举 {@link TODO fire_iot_card_operator 对应的类}
     */
    private String operator;
    /**
     * ICCID
     */
    private String iccid;
    /**
     * IMSI
     */
    private String imsi;
    /**
     * MSISDN
     */
    private String msisdn;
    /**
     * 卡类型
     *
     * 枚举 {@link TODO fire_iot_card_type 对应的类}
     */
    private String cardType;
    /**
     * 卡状态
     *
     * 枚举 {@link TODO fire_iot_card_status 对应的类}
     */
    private String cardStatus;
    /**
     * 逾期状态
     *
     * 枚举 {@link TODO fire_iot_card_overdue_status 对应的类}
     */
    private String overdueStatus;
    /**
     * 逾期时间
     */
    private LocalDateTime overdueTime;
    /**
     * 备注
     */
    private String remark;


}