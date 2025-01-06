package cn.iocoder.yudao.module.haoka.dal.dataobject.blacklist;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 黑名单 DO
 *
 * @author 超级管理员
 */
@TableName("haoka_black_list")
@KeySequence("haoka_black_list_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlackListDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 运营商
     *
     * 枚举 {@link TODO haoka_operator 对应的类}
     */
    private Integer operation;
    /**
     * 收货地址电话
     */
    private String addressPhone;
    /**
     * 身份证
     */
    private String personIdCard;
    /**
     * 部门ID
     */
    private Long deptId;

}