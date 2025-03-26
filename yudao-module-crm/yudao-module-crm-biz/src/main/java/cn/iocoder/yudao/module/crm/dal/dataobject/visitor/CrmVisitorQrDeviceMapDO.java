package cn.iocoder.yudao.module.crm.dal.dataobject.visitor;

import lombok.*;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * CRM 访客码授权 DO
 *
 * @author 管理员
 */
@TableName("crm_visitor_qr_device_map")
@KeySequence("crm_visitor_qr_device_map_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrmVisitorQrDeviceMapDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 访客码
     */
    private Long qrId;
    /**
     * 设备
     */
    private Long deviceId;
    /**
     * 过期时间
     */
    private LocalDateTime expiredTime;
    /**
     * 状态
     *
     * 枚举 {@link TODO crm_visitor_qr_status 对应的类}
     */
    private Integer status;

}