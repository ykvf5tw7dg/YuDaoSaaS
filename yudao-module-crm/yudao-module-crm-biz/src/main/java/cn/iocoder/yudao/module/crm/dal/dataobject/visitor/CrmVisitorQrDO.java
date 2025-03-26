package cn.iocoder.yudao.module.crm.dal.dataobject.visitor;

import lombok.*;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * CRM 访客码 DO
 *
 * @author 管理员
 */
@TableName("crm_visitor_qr")
@KeySequence("crm_visitor_qr_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrmVisitorQrDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 访客码
     */
    private String qrUrl;
    /**
     * 访客
     */
    private Long visitorId;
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