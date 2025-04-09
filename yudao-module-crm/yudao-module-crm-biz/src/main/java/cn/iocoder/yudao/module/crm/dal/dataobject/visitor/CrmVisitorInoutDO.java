package cn.iocoder.yudao.module.crm.dal.dataobject.visitor;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * CRM 访客出入记录 DO
 *
 * @author 管理员
 */
@TableName("crm_visitor_inout")
@KeySequence("crm_visitor_inout_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrmVisitorInoutDO extends BaseDO {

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
     * 访客
     */
    private Long visitorId;
    /**
     * 门禁
     */
    private Long deviceId;
    /**
     * 状态
     */
    private String status;

}