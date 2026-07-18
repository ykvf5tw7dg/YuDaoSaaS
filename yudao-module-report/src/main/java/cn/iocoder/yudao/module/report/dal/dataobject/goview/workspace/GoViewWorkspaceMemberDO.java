package cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 工作空间成员表
 *
 * @author 芋道源码
 */
@TableName(value = "report_go_view_workspace_member", autoResultMap = true)
@KeySequence("report_go_view_workspace_member_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewWorkspaceMemberDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 工作空间编号
     */
    private Long workspaceId;
    /**
     * 用户编号
     */
    private String userId;
    /**
     * 角色：owner-拥有者 admin-管理员 editor-编辑者 viewer-查看者
     *
     * 枚举 {@link cn.iocoder.yudao.module.report.enums.goview.GoViewWorkspaceRoleEnum}
     */
    private String role;
}
