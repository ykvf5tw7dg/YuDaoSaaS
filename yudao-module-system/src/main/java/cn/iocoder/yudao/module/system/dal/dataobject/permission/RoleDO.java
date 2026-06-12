package cn.iocoder.yudao.module.system.dal.dataobject.permission;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.system.dal.typehandler.TargetEnableStatusHandler;
import cn.iocoder.yudao.module.system.enums.permission.DataScopeEnum;
import cn.iocoder.yudao.module.system.enums.permission.RoleTypeEnum;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * 角色 DO
 *
 * @author ruoyi
 */
@TableName(value = "sys_role", autoResultMap = true)
@Data
@Accessors(chain = true)
@TenantIgnore
public class RoleDO {

    /**
     * 角色ID
     */
    @TableId("role_id")
    private Long id;
    /**
     * 角色名称
     */
    @TableField("role_name")
    private String name;
    /**
     * 角色标识
     */
    @TableField("role_key")
    private String code;
    /**
     * 角色排序
     */
    @TableField("role_sort")
    private Integer sort;
    /**
     * 角色状态
     *
     * 目标库 1=启用、0=禁用；代码层保持 {@link CommonStatusEnum} 的 0=启用、1=禁用。
     */
    @TableField(value = "role_status", typeHandler = TargetEnableStatusHandler.class)
    private Integer status;
    /**
     * 角色类型
     *
     * 目标库暂无该字段，仅保留代码层兼容。
     */
    @TableField(exist = false)
    private Integer type;
    /**
     * 备注
     */
    private String remark;

    /**
     * 数据范围
     *
     * 枚举 {@link DataScopeEnum}
     */
    @TableField("data_scope")
    private Integer dataScope;
    /**
     * 数据范围(指定部门数组)
     *
     * 目标库使用 sys_role_org 独立维护，这里仅保留接口兼容。
     */
    @TableField(exist = false)
    private Set<Long> dataScopeDeptIds;

    /**
     * 数据范围(指定组织数组)
     *
     * 目标库使用 sys_role_org 独立维护。
     */
    @TableField(exist = false)
    private Set<Long> dataScopeOrgIds;

    /**
     * 租户兼容字段。
     *
     * 租户模块已下线，目标库 sys_role 不保留 tenant_id；保留该字段仅用于兼容仍未清理的编译引用。
     */
    @TableField(exist = false)
    private Long tenantId;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;
    /**
     * 最后更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;
    /**
     * 是否删除
     */
    @TableLogic(value = "0", delval = "1")
    @TableField("is_deleted")
    private Boolean deleted;

}
