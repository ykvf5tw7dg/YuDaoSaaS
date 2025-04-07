package cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * erp商务预报价 DO
 *
 * @author Panda Shen
 */
@TableName("erp_bd_order_pre_quote")
@KeySequence("erp_bd_order_pre_quote_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BdOrderPreQuoteDO extends BaseDO {

    /**
     * 报价单ID
     */
    @TableId(type = IdType.INPUT)
    private String orderId;
    /**
     * 供应商id
     */
    private Long supplierId;
    /**
     * 工单状态
     *
     * 枚举 {@link TODO erp_order_pre_status 对应的类}
     */
    private Long orderStatusId;
    /**
     * 分配时间
     */
    private LocalDateTime fpTime;
    /**
     * 接单时间
     */
    private LocalDateTime pickOrderTime;
    /**
     * 开始报价时间
     */
    private LocalDateTime startPriceTime;
    /**
     * 最晚报价时间
     */
    private LocalDateTime needEndTime;
    /**
     * 结束报价时间
     */
    private LocalDateTime endPriceTime;
    /**
     * 关单时间
     */
    private LocalDateTime closeOrderTime;
    /**
     * 取消工单原因
     */
    private String cancelRemark;
    /**
     * 报价者备注
     */
    private String priceUserRemark;
    /**
     * 派单者id
     */
    private Long dispUserId;
    /**
     * 接单者id
     */
    private Long pickUserId;
    /**
     * 报价者id
     */
    private Long priceUserId;
    /**
     * 地址
     */
    private String address;
    /**
     * 加急
     */
    private Boolean expedited;

    /**
     * 中标状态
     */
    private Boolean ifWin;

    /**
     * 流程实例id
     */
    private String processInstanceId;


}