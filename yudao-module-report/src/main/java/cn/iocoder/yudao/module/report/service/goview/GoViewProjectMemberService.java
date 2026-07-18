package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.projectmember.GoViewProjectMemberSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewProjectMemberDO;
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

    void checkProjectReadable(Long projectId);

    void checkProjectWritable(Long projectId);

    void checkProjectManageable(Long projectId);
}
