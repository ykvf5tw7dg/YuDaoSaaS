package cn.iocoder.yudao.module.report.service.goview.workspace;

import cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo.GoViewWorkspaceSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 工作空间 Service 接口
 *
 * @author 芋道源码
 */
public interface GoViewWorkspaceService {

    /**
     * 创建空间
     *
     * @param reqVO 空间信息
     * @return 新创建的空间编号
     */
    Long createWorkspace(@Valid GoViewWorkspaceSaveReqVO reqVO);

    /**
     * 更新空间
     *
     * @param reqVO 空间更新信息
     */
    void updateWorkspace(@Valid GoViewWorkspaceSaveReqVO reqVO);

    /**
     * 删除空间
     *
     * @param id 空间编号
     */
    void deleteWorkspace(Long id);

    /**
     * 转让空间拥有者
     *
     * @param id 空间编号
     * @param targetUserId 新拥有者用户编号
     */
    void transferWorkspace(Long id, Long targetUserId);

    /**
     * 获得空间详情
     *
     * @param id 空间编号
     * @return 空间 DO
     */
    GoViewWorkspaceDO getWorkspace(Long id);

    /**
     * 获得当前用户所在的所有空间列表
     *
     * @return 空间 DO 列表
     */
    List<GoViewWorkspaceDO> getWorkspaceList();

    /**
     * 获得或创建用户的个人空间
     *
     * @param userId 用户编号
     * @return 个人空间编号
     */
    Long getOrCreatePersonalWorkspaceId(Long userId);
}
