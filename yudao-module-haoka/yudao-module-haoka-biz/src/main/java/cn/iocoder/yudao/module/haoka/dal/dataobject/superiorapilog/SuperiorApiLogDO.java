package cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapilog;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 订单接口记录 DO
 *
 * @author 芋道源码
 */
@TableName("haoka_superior_api_log")
@KeySequence("haoka_superior_api_log_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SuperiorApiLogDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 上游接口ID
     */
    private Long haokaSuperiorApiId;
    /**
     * 订单ID
     */
    private Long haokaOrderId;
    /**
     * 产品ID
     */
    private Long haokaProductId;
    /**
     * 请求时间
     */
    private LocalDateTime time;
    /**
     * 接口类型:提单/查单/回调
     */
    private Integer apiType;
    /**
     * URl
     */
    private String url;
    /**
     * 参数
     */
    private String param;
    /**
     * 响应
     */
    private String response;
    /**
     * 成功
     */
    private Boolean success;
    /**
     * 备注
     */
    private String innerNote;
    /**
     * 错误
     */
    private String errorInfo;
    /**
     * 部门ID
     */
    private Long deptId;

}
