package cn.iocoder.yudao.module.report.service.goview.workspace;

import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceMemberDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 工作空间成员 Service 接口
 *
 * @author 芋道源码
 */
public interface GoViewWorkspaceMemberService {

    /**
     * 添加成员
     *
     * @param reqVO 成员信息
     * @return 新创建的成员编号
     */
    Long addMember(@Valid GoViewWorkspaceMemberSaveReqVO reqVO);

    /**
     * 更新成员角色
     *
     * @param id   成员编号
     * @param role 新角色
     */
    void updateMemberRole(Long id, String role);

    /**
     * 移除成员
     *
     * @param id 成员编号
     */
    void removeMember(Long id);

    /**
     * 退出空间
     *
     * @param workspaceId 工作空间编号
     */
    void leaveWorkspace(Long workspaceId);

    /**
     * 获得空间成员列表
     *
     * @param workspaceId 工作空间编号
     * @return 成员 DO 列表
     */
    List<GoViewWorkspaceMemberDO> getMemberList(Long workspaceId);
}
