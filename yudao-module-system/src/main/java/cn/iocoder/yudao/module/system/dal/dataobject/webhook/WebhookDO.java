package cn.iocoder.yudao.module.system.dal.dataobject.webhook;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * webhook DO
 *
 * @author 润扬精密
 */
@TableName("system_webhook")
@KeySequence("system_webhook_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WebhookDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 群名称
     */
    private String bizName;
    /**
     * 通证
     */
    private String accessToken;
    /**
     * 加签密钥
     */
    private String secret;
    /**
     * 类型（0:钉钉,1:企微,2:飞书）
     *
     * 枚举 {@link TODO webhook_type 对应的类}
     */
    private Integer type;
    /**
     * 状态（0正常 1关闭）
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Integer status;


}