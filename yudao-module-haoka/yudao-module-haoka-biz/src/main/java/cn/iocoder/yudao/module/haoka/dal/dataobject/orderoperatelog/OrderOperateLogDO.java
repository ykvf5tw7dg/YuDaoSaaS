package cn.iocoder.yudao.module.haoka.dal.dataobject.orderoperatelog;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 订单操作日志 DO
 *
 * @author 超级管理员
 */
@TableName("haoka_order_operate_log")
@KeySequence("haoka_order_operate_log_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderOperateLogDO extends BaseDO {

    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    /**
     * 订单id
     */
    private Long orderId;
    /**
     * 操作记录
     */
    private String msg;
    /**
     * 操作记录来源0系统1api
     */
    private String msgSource;
    /**
     * 0成功 1失败
     */
    private String msgType;
    /**
     * 备注
     */
    private String remark;
    /**
     * 部门ID
     */
    private Long deptId;

}