package cn.iocoder.yudao.module.system.dal.dataobject.device;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 系统设备 DO
 *
 * @author 管理员
 */
@TableName("system_device")
@KeySequence("system_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemDeviceDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 设备名
     */
    private String name;
    /**
     * 序列号
     */
    private String sn;
    /**
     * 品牌
     */
    private String brand;
    /**
     * 型号
     */
    private String model;
    /**
     * 授权
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Boolean allowed;
    /**
     * 状态
     *
     * 枚举 {@link TODO iot_device_status 对应的类}
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}