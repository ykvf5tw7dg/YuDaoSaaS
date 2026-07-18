package cn.iocoder.yudao.module.report.service.goview.project;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.*;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import jakarta.validation.Valid;

/**
 * GoView 项目 Service 接口
 *
 * @author 芋道源码
 */
public interface GoViewProjectService {

    /**
     * 创建项目
     */
    Long createProject(@Valid GoViewProjectCreateReqVO createReqVO);

    /**
     * 更新项目
     */
    void updateProject(@Valid GoViewProjectUpdateReqVO updateReqVO);

    /**
     * 删除项目
     */
    void deleteProject(Long id);

    /**
     * 获得项目
     */
    GoViewProjectDO getProject(Long id);

    /**
     * 获得我的项目分页
     */
    PageResult<GoViewProjectDO> getMyProjectPage(PageParam pageReqVO, Long userId);

    /**
     * 按空间/文件夹分页查询项目
     */
    PageResult<GoViewProjectDO> getProjectPage(Long workspaceId, Long folderId, String keyword, PageParam pageReqVO);

    /**
     * 复制项目
     */
    Long copyProject(@Valid GoViewProjectCopyReqVO reqVO);

    /**
     * 移动项目
     */
    void moveProject(@Valid GoViewProjectMoveReqVO reqVO);

    /**
     * 重命名项目
     */
    void renameProject(@Valid GoViewProjectRenameReqVO reqVO);

    /**
     * 发布项目
     */
    GoViewProjectPublishRespVO publishProject(@Valid GoViewProjectPublishReqVO reqVO);

    /**
     * 取消发布
     */
    void unpublishProject(Long id);

    /**
     * 转成模板
     */
    Long convertToTemplate(@Valid GoViewProjectConvertTemplateReqVO reqVO);

    /**
     * 更新预览图
     */
    void updatePreviewImage(Long id, String picUrl);
}
