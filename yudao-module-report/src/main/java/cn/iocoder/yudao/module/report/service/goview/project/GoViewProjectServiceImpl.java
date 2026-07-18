package cn.iocoder.yudao.module.report.service.goview.project;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.*;
import cn.iocoder.yudao.module.report.convert.goview.project.GoViewProjectConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.publish.GoViewPublishDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDataDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.project.GoViewProjectMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.publish.GoViewPublishMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.template.GoViewTemplateDataMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.template.GoViewTemplateMapper;
import cn.iocoder.yudao.module.report.enums.goview.GoViewProjectSourceTypeEnum;
import cn.iocoder.yudao.module.report.service.goview.workspace.GoViewWorkspaceAccessService;
import cn.iocoder.yudao.module.report.service.goview.workspace.GoViewWorkspaceService;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.UUID;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PROJECT_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 项目 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class GoViewProjectServiceImpl implements GoViewProjectService {

    @Resource
    private GoViewProjectMapper goViewProjectMapper;

    @Resource
    private GoViewPublishMapper goViewPublishMapper;

    @Resource
    private GoViewTemplateMapper goViewTemplateMapper;

    @Resource
    private GoViewTemplateDataMapper goViewTemplateDataMapper;

    @Resource
    private GoViewWorkspaceService goViewWorkspaceService;
    @Resource
    private GoViewWorkspaceAccessService workspaceAccessService;
    @Resource
    private GoViewProjectMemberService projectMemberService;
    @Resource
    private PasswordEncoder passwordEncoder;

    @Override
    public Long createProject(GoViewProjectCreateReqVO createReqVO) {
        GoViewProjectDO goViewProject = GoViewProjectConvert.INSTANCE.convert(createReqVO)
                .setStatus(CommonStatusEnum.DISABLE.getStatus());
        if (goViewProject.getWorkspaceId() == null || Long.valueOf(0L).equals(goViewProject.getWorkspaceId())) {
            goViewProject.setWorkspaceId(goViewWorkspaceService.getOrCreatePersonalWorkspaceId(getLoginUserId()));
        }
        workspaceAccessService.checkWritable(goViewProject.getWorkspaceId());
        if (goViewProject.getWidth() == null) {
            goViewProject.setWidth(1920);
        }
        if (goViewProject.getHeight() == null) {
            goViewProject.setHeight(1080);
        }
        if (goViewProject.getFolderId() == null) {
            goViewProject.setFolderId(0L);
        }
        goViewProject.setSourceType(GoViewProjectSourceTypeEnum.CREATED.getType());
        goViewProject.setSort(0);
        goViewProject.setViewCount(0);
        goViewProject.setEditCount(0);
        goViewProjectMapper.insert(goViewProject);
        return goViewProject.getId();
    }

    @Override
    public void updateProject(GoViewProjectUpdateReqVO updateReqVO) {
        validateProjectExists(updateReqVO.getId());
        projectMemberService.checkProjectWritable(updateReqVO.getId());
        GoViewProjectDO updateObj = GoViewProjectConvert.INSTANCE.convert(updateReqVO);
        goViewProjectMapper.updateById(updateObj);
    }

    @Override
    public void deleteProject(Long id) {
        validateProjectExists(id);
        projectMemberService.checkProjectWritable(id);
        goViewProjectMapper.softDeleteById(id, LocalDateTime.now());
    }

    @Override
    public GoViewProjectDO getProject(Long id) {
        return goViewProjectMapper.selectById(id);
    }

    @Override
    public PageResult<GoViewProjectDO> getMyProjectPage(PageParam pageReqVO, Long userId) {
        return goViewProjectMapper.selectPage(pageReqVO, userId);
    }

    @Override
    public PageResult<GoViewProjectDO> getProjectPage(Long workspaceId, Long folderId, String keyword,
                                                       PageParam pageReqVO) {
        workspaceAccessService.checkReadable(workspaceId);
        return goViewProjectMapper.selectPage(workspaceId, folderId, keyword, pageReqVO);
    }

    @Override
    public Long copyProject(GoViewProjectCopyReqVO reqVO) {
        GoViewProjectDO source = goViewProjectMapper.selectById(reqVO.getId());
        if (source == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
        projectMemberService.checkProjectReadable(reqVO.getId());
        workspaceAccessService.checkWritable(reqVO.getTargetWorkspaceId());
        GoViewProjectDO copy = new GoViewProjectDO();
        copy.setName(reqVO.getName() != null ? reqVO.getName() : source.getName() + " copy");
        copy.setPicUrl(source.getPicUrl());
        copy.setContent(source.getContent());
        copy.setStatus(CommonStatusEnum.DISABLE.getStatus());
        copy.setWorkspaceId(reqVO.getTargetWorkspaceId());
        copy.setFolderId(reqVO.getTargetFolderId() != null ? reqVO.getTargetFolderId() : 0L);
        copy.setWidth(source.getWidth());
        copy.setHeight(source.getHeight());
        copy.setSourceType(GoViewProjectSourceTypeEnum.COPIED.getType());
        copy.setSort(0);
        goViewProjectMapper.insert(copy);
        return copy.getId();
    }

    @Override
    public void moveProject(GoViewProjectMoveReqVO reqVO) {
        GoViewProjectDO project = goViewProjectMapper.selectById(reqVO.getId());
        if (project == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
        projectMemberService.checkProjectWritable(reqVO.getId());
        workspaceAccessService.checkWritable(reqVO.getTargetWorkspaceId());
        project.setWorkspaceId(reqVO.getTargetWorkspaceId());
        if (reqVO.getTargetFolderId() != null) {
            project.setFolderId(reqVO.getTargetFolderId());
        }
        goViewProjectMapper.updateById(project);
    }

    @Override
    public void renameProject(GoViewProjectRenameReqVO reqVO) {
        GoViewProjectDO project = goViewProjectMapper.selectById(reqVO.getId());
        if (project == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
        projectMemberService.checkProjectWritable(reqVO.getId());
        project.setName(reqVO.getName());
        goViewProjectMapper.updateById(project);
    }

    @Override
    public GoViewProjectPublishRespVO publishProject(GoViewProjectPublishReqVO reqVO) {
        GoViewProjectDO project = goViewProjectMapper.selectById(reqVO.getId());
        if (project == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
        projectMemberService.checkProjectWritable(reqVO.getId());
        // 生成发布短码
        String code = UUID.randomUUID().toString().replace("-", "").substring(0, 24);
        project.setCode(code);
        project.setPublishedAt(LocalDateTime.now());
        project.setStatus(CommonStatusEnum.ENABLE.getStatus());
        String passwordHash = StringUtils.hasText(reqVO.getPreviewPassword())
                ? passwordEncoder.encode(reqVO.getPreviewPassword()) : null;
        project.setPreviewPassword(passwordHash);
        goViewProjectMapper.updateById(project);

        // 同一项目只保留一条生效发布记录，避免旧短码继续可访问。
        goViewPublishMapper.update(null, new LambdaUpdateWrapper<GoViewPublishDO>()
                .eq(GoViewPublishDO::getProjectId, project.getId())
                .eq(GoViewPublishDO::getStatus, 1)
                .set(GoViewPublishDO::getStatus, 0));

        String publishedPath = "/#/chart/preview/" + code + "?published=1";
        // 创建发布记录
        GoViewPublishDO publishRecord = GoViewPublishDO.builder()
                .projectId(project.getId())
                .code(code)
                .previewUrl(publishedPath)
                .shareUrl(publishedPath)
                .passwordHash(passwordHash)
                .status(1)
                .publishedAt(LocalDateTime.now())
                .build();
        goViewPublishMapper.insert(publishRecord);

        GoViewProjectPublishRespVO resp = new GoViewProjectPublishRespVO();
        resp.setCode(code);
        resp.setPreviewUrl(publishedPath);
        resp.setShareUrl(publishedPath);
        return resp;
    }

    @Override
    public void unpublishProject(Long id) {
        GoViewProjectDO project = goViewProjectMapper.selectById(id);
        if (project == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
        projectMemberService.checkProjectWritable(id);
        goViewProjectMapper.update(null, new LambdaUpdateWrapper<GoViewProjectDO>()
                .eq(GoViewProjectDO::getId, id)
                .set(GoViewProjectDO::getStatus, CommonStatusEnum.DISABLE.getStatus())
                .set(GoViewProjectDO::getCode, null)
                .set(GoViewProjectDO::getPublishedAt, null));
        goViewPublishMapper.update(null, new LambdaUpdateWrapper<GoViewPublishDO>()
                .eq(GoViewPublishDO::getProjectId, id).eq(GoViewPublishDO::getStatus, 1)
                .set(GoViewPublishDO::getStatus, 0));
    }

    @Override
    @Transactional
    public Long convertToTemplate(GoViewProjectConvertTemplateReqVO reqVO) {
        GoViewProjectDO project = goViewProjectMapper.selectById(reqVO.getId());
        if (project == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
        projectMemberService.checkProjectWritable(reqVO.getId());
        GoViewTemplateDO template = new GoViewTemplateDO();
        template.setName(reqVO.getTemplateName());
        template.setPicUrl(project.getPicUrl());
        template.setType(reqVO.getCategoryId() == null ? null : String.valueOf(reqVO.getCategoryId()));
        template.setDescription(reqVO.getDescription());
        template.setUseCount(0);
        template.setIsPublic(false);
        template.setIsFeatured(false);
        template.setIsHot(false);
        template.setSort(0);
        goViewTemplateMapper.insert(template);

        GoViewTemplateDataDO templateData = GoViewTemplateDataDO.builder()
                .templateId(template.getId())
                .name(reqVO.getTemplateName())
                .content(project.getContent())
                .remark(reqVO.getDescription())
                .build();
        goViewTemplateDataMapper.insert(templateData);
        return template.getId();
    }

    @Override
    public void updatePreviewImage(Long id, String picUrl) {
        GoViewProjectDO project = goViewProjectMapper.selectById(id);
        if (project == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
        projectMemberService.checkProjectWritable(id);
        project.setPicUrl(picUrl);
        goViewProjectMapper.updateById(project);
    }

    private void validateProjectExists(Long id) {
        if (goViewProjectMapper.selectById(id) == null) {
            throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        }
    }
}
