package cn.iocoder.yudao.module.system.dal.dataobject.org;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 组织架构表
 */
@TableName("sys_org")
@KeySequence("sys_org_seq")
@TenantIgnore
@Data
@EqualsAndHashCode(callSuper = true)
public class OrgDO extends BaseDO {

    public static final Long PARENT_ID_ROOT = 0L;

    @TableId(value = "org_id")
    private Long orgId;

    private String orgCode;

    @TableField("orgname")
    private String orgName;

    private Long parentId;

    private String parentCode;

    private Integer orgLevel;

    private Integer orgStatus;

    private LocalDateTime endDate;

    @TableField("is_deleted")
    private Boolean deleted;
}
