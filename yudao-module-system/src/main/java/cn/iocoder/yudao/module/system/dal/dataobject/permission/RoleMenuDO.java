package cn.iocoder.yudao.module.system.dal.dataobject.permission;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 角色和菜单关联
 *
 * @author ruoyi
 */
@TableName("sys_role_menu")
@Data
public class RoleMenuDO {

    /**
     * 自增主键
     */
    @TableId
    private Long id;
    /**
     * 角色ID
     */
    @TableField("role_id")
    private Long roleId;
    /**
     * 菜单ID
     */
    @TableField("menu_id")
    private Long menuId;
    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

}
