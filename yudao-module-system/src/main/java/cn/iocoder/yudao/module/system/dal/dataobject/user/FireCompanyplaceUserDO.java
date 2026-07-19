package cn.iocoder.yudao.module.system.dal.dataobject.user;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 用户场所权限 DO
 *
 * 记录用户对企业/场所的访问权限关系
 */
@TableName("fire_companyplace_user")
@KeySequence("fire_companyplace_user_seq")
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FireCompanyplaceUserDO {

    /**
     * 主键 ID
     */
    @TableId
    private Long id;
    /**
     * 所属企业 ID
     */
    private Long companyId;
    /**
     * 场所主键 ID（为空表示该企业下所有场所）
     */
    private Long companyplaceId;
    /**
     * 租户编码（场所的 tenant_code）
     */
    private String tenantCode;
    /**
     * 租户编号（存储租户代码字符串）
     */
    private String tenantId;
    /**
     * 用户 ID
     *
     * 关联 {@link AdminUserDO#getId()}
     */
    private Long userId;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 逻辑删除（0-未删 1-已删）
     */
    @TableLogic
    private Boolean deleted;
    /**
     * 创建人账号
     */
    private String creator;
    /**
     * 更新人账号
     */
    private String updater;
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
