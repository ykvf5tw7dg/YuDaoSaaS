package cn.iocoder.yudao.module.haoka.dal.dataobject.smstask;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 短信任务 DO
 *
 * @author 超级管理员
 */
@TableName("haoka_sms_task")
@KeySequence("haoka_sms_task_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SmsTaskDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 任务名称
     */
    private String name;
    /**
     * 订单状态
     *
     * 枚举 {@link TODO haoka_order_status 对应的类}
     */
    private Long orderStatus;
    /**
     * 订单来源
     */
    private String orderSourceList;
    /**
     * 商品名称
     */
    private String orderOnSaleProductList;
    /**
     * 是否外呼
     */
    private Integer callStatus;
    /**
     * 发送时间段
     */
    private Integer sendTime;
    /**
     * 短信渠道
     */
    private Long smsChannelId;
    /**
     * 短信类型
     */
    private Integer smsType;
    /**
     * 短信内容
     */
    private String smsTemplateCode;
    /**
     * 测试手机
     */
    private String testPhone;
    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 是否启用
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Boolean active;
    /**
     * 退款状态
     *
     * 枚举 {@link TODO haoka_order_refund_status 对应的类}
     */
    private String refundStatus;

}
