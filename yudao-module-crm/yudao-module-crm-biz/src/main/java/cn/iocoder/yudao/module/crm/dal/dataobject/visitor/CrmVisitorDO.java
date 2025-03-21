package cn.iocoder.yudao.module.crm.dal.dataobject.visitor;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * CRM 访客 DO
 *
 * @author 管理员
 */
@TableName("crm_visitor")
@KeySequence("crm_visitor_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrmVisitorDO extends BaseDO {

    /**
     * 编号，主键自增
     */
    @TableId
    private Long id;
    /**
     * 所属客户
     */
    private String customerName;
    /**
     * 访客姓名
     */
    private String visitorName;
    /**
     * 被访人
     */
    private Long visitorWho;
    /**
     * 手机
     */
    private String mobile;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 备注
     */
    private String remark;
    /**
     * 访问开始时间
     */
    private LocalDateTime visitorStartTime;
    /**
     * 访问结束时间
     */
    private LocalDateTime visitorEndTime;
    /**
     * 信息来源
     */
    private Integer source;
    /**
     * 状态
     */
    private Integer status;
    /**
     * 流程实例编号
     */
    private String processInstanceId;

}