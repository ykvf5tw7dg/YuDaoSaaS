package cn.iocoder.yudao.module.system.dal.dataobject.permission;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户和角色关联
 *
 * @author ruoyi
 */
@TableName("sys_user_role")
@Data
public class UserRoleDO {

    /**
     * 自增主键
     */
    @TableId
    private Long id;
    /**
     * 用户 ID
     */
    private Long userId;
    /**
     * 角色 ID
     */
    private Long roleId;
    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

}
