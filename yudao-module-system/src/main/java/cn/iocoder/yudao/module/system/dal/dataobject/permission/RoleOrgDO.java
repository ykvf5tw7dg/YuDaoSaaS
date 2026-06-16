package cn.iocoder.yudao.module.system.dal.dataobject.permission;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 角色和组织数据权限关联。
 */
@TableName("sys_role_org")
@Data
public class RoleOrgDO {

    @TableId
    private Long id;

    @TableField("role_id")
    private Long roleId;

    @TableField("org_id")
    private Long orgId;

    @TableField("create_time")
    private LocalDateTime createTime;

}
