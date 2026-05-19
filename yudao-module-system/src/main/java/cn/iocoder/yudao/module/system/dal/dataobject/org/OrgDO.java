package cn.iocoder.yudao.module.system.dal.dataobject.org;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 组织架构表
 */
@TableName("sys_org")
@KeySequence("sys_org_seq")
@Data
public class OrgDO implements Serializable {

    public static final Long PARENT_ID_ROOT = 0L;

    @TableId(value = "org_id")
    private Long orgId;

    private String orgCode;

    @TableField("orgname")
    private String orgName;

    private Long parentId;

    private String parentCode;

    private Integer orgLevel;

    private Integer orgType;

    private Integer orgStatus;

    private LocalDateTime endDate;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(fill = FieldFill.INSERT)
    private String creator;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updater;

    @TableLogic
    @TableField("is_deleted")
    private Boolean deleted;
}
