package cn.iocoder.yudao.module.system.dal.dataobject.user;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.system.dal.typehandler.TargetEnableStatusHandler;
import cn.iocoder.yudao.module.system.enums.common.SexEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fhs.core.trans.vo.VO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * 管理后台的用户 DO
 *
 * @author 芋道源码
 */
@TableName(value = "sys_user", autoResultMap = true)
@KeySequence("sys_user_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class AdminUserDO implements VO {

    /**
     * 用户ID
     */
    @TableId("user_id")
    private Long id;
    /**
     * 用户账号
     */
    @TableField("login_name")
    private String username;
    /**
     * 加密后的密码 Hash
     */
    @TableField("password_hash")
    private String password;
    /**
     * 密码盐
     */
    @TableField("password_salt")
    private String passwordSalt;
    /**
     * 用户昵称
     */
    @TableField("real_name")
    private String nickname;
    /**
     * 员工编号
     */
    @TableField("emp_no")
    private String empNo;
    /**
     * 备注
     */
    @TableField(exist = false)
    private String remark;
    /**
     * 部门 ID
     */
    @TableField(exist = false)
    private Long deptId;
    /**
     * 组织 ID
     */
    @TableField("org_id")
    private Long orgId;
    /**
     * 岗位编号
     */
    @TableField("post_id")
    private Long postId;
    /**
     * 岗位编号数组
     */
    @TableField(exist = false)
    private Set<Long> postIds;
    /**
     * 用户邮箱
     */
    private String email;
    /**
     * 手机号码
     */
    private String mobile;
    /**
     * 用户性别
     *
     * 枚举类 {@link SexEnum}
     */
    @TableField(exist = false)
    private Integer sex;
    /**
     * 用户头像
     */
    @TableField(exist = false)
    private String avatar;
    /**
     * 帐号状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    @TableField(value = "user_status", typeHandler = TargetEnableStatusHandler.class)
    private Integer status;
    /**
     * 最后登录IP
     */
    @TableField("last_login_ip")
    private String loginIp;
    /**
     * 最后登录时间
     */
    @TableField("last_login_time")
    private LocalDateTime loginDate;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 最后更新时间
     */
    private LocalDateTime updateTime;
    /**
     * 创建者
     */
    @TableField("create_by")
    private String creator;
    /**
     * 更新者
     */
    @TableField("update_by")
    private String updater;
    /**
     * 是否删除
     */
    @TableLogic
    @TableField("is_deleted")
    private Boolean deleted;

}
