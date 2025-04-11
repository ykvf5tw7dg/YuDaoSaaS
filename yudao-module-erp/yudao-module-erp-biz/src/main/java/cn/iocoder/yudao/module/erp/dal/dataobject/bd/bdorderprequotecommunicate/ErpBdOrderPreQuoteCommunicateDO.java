package cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequotecommunicate;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * erp商务预报价沟通 DO
 *
 * @author 管理员
 */
@TableName("erp_bd_order_pre_quote_communicate")
@KeySequence("erp_bd_order_pre_quote_communicate_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpBdOrderPreQuoteCommunicateDO extends BaseDO {

    /**
     * 报价单ID
     */
    @TableId(type = IdType.INPUT)
    private String orderId;
    /**
     * 类型
     *
     * 枚举 {@link TODO erp_order_pre_quote_communicate_type 对应的类}
     */
    private Integer typeId;
    /**
     * 评论者id
     */
    private Long speakerId;
    /**
     * 被回复者id
     */
    private Long toId;
    /**
     * 内容
     */
    private String content;
    /**
     * 流程实例编号
     */
    private String processInstanceId;

}