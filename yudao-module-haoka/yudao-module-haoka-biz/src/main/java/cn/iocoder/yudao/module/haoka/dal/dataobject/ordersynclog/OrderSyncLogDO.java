package cn.iocoder.yudao.module.haoka.dal.dataobject.ordersynclog;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 抓单记录 DO
 *
 * @author 超级管理员
 */
@TableName("haoka_order_sync_log")
@KeySequence("haoka_order_sync_log_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderSyncLogDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    /**
     * 同步类型(电商渠道)
     *
     * 枚举 {@link TODO haoka_order_channel 对应的类}
     */
    private String syncType;
    /**
     * 同步店铺ID
     */
    private String syncShopId;
    /**
     * 同步结束时间
     */
    private Long syncEndTime;
    /**
     * 同步开始时间
     */
    private Long syncCreateTime;

}