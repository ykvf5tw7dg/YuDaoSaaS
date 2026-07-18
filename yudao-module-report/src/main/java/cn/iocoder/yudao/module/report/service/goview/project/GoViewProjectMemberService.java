package cn.iocoder.yudao.module.report.service.goview.project;

import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectMemberDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * GoView 项目协作与对象级权限。
 */
public interface GoViewProjectMemberService {

    Long addMember(@Valid GoViewProjectMemberSaveReqVO reqVO);

    void updateMemberPermission(Long id, String permission);

    void removeMember(Long id);

    List<GoViewProjectMemberDO> getMemberList(Long projectId);

    String getProjectOwnerUserId(Long projectId);

    String getCurrentPermission(Long projectId);

    boolean canManage(Long projectId);

    ProjectAccess getCurrentAccess(Long projectId);

    void checkProjectReadable(Long projectId);

    void checkProjectWritable(Long projectId);

    void checkProjectManageable(Long projectId);

    record ProjectAccess(String permission, boolean writable, boolean manageable) {
        public static final ProjectAccess NONE = new ProjectAccess(null, false, false);
    }
}
