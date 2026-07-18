package cn.iocoder.yudao.module.report.service.goview.recycle;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.recycle.vo.GoViewRecycleItemRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.recycle.vo.GoViewRecyclePageReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.component.GoViewComponentDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.component.GoViewComponentMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.project.GoViewProjectMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.project.GoViewProjectMemberMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.folder.GoViewFolderMapper;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.folder.GoViewFolderDO;
import cn.iocoder.yudao.module.report.enums.GoViewRecycleTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_RECYCLE_BIN_EMPTY;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 回收站 Service 实现类
 */
@Service
@Validated
@Slf4j
public class GoViewRecycleServiceImpl implements GoViewRecycleService {

    @Resource
    private GoViewProjectMapper goViewProjectMapper;

    @Resource
    private GoViewProjectMemberMapper goViewProjectMemberMapper;

    @Resource
    private GoViewFolderMapper goViewFolderMapper;

    @Resource
    private GoViewComponentMapper goViewComponentMapper;

    @Override
    public PageResult<GoViewRecycleItemRespVO> getRecyclePage(GoViewRecyclePageReqVO reqVO) {
        // 默认查询所有类型
        List<GoViewRecycleItemRespVO> items = new ArrayList<>();

        if (reqVO.getType() == null || "project".equals(reqVO.getType())) {
            List<GoViewProjectDO> deletedProjects = goViewProjectMapper.selectDeletedList(reqVO.getWorkspaceId());
            for (GoViewProjectDO project : deletedProjects) {
                GoViewRecycleItemRespVO item = new GoViewRecycleItemRespVO();
                item.setId(project.getId());
                item.setName(project.getName());
                item.setType("project");
                item.setDeleteTime(project.getUpdateTime());
                item.setCreateTime(project.getCreateTime());
                item.setUpdateTime(project.getUpdateTime());
                items.add(item);
            }
        }

        if (reqVO.getType() == null || "folder".equals(reqVO.getType())) {
            List<GoViewFolderDO> deletedFolders = goViewFolderMapper.selectDeletedList(reqVO.getWorkspaceId());
            for (GoViewFolderDO folder : deletedFolders) {
                GoViewRecycleItemRespVO item = new GoViewRecycleItemRespVO();
                item.setId(folder.getId());
                item.setName(folder.getName());
                item.setType("folder");
                item.setDeleteTime(folder.getUpdateTime());
                item.setCreateTime(folder.getCreateTime());
                item.setUpdateTime(folder.getUpdateTime());
                items.add(item);
            }
        }

        if (reqVO.getType() == null || "component".equals(reqVO.getType())) {
            List<GoViewComponentDO> deletedComponents = goViewComponentMapper.selectDeletedList(reqVO.getWorkspaceId());
            for (GoViewComponentDO component : deletedComponents) {
                GoViewRecycleItemRespVO item = new GoViewRecycleItemRespVO();
                item.setId(component.getId());
                item.setName(component.getName());
                item.setType("component");
                item.setDeleteTime(component.getUpdateTime());
                item.setCreateTime(component.getCreateTime());
                item.setUpdateTime(component.getUpdateTime());
                items.add(item);
            }
        }

        items.sort((a, b) -> b.getDeleteTime().compareTo(a.getDeleteTime()));

        // 手动分页
        int total = items.size();
        int from = (reqVO.getPageNo() - 1) * reqVO.getPageSize();
        int to = Math.min(from + reqVO.getPageSize(), total);
        if (from >= total) {
            return new PageResult<>(java.util.Collections.emptyList(), (long) total);
        }
        return new PageResult<>(items.subList(from, to), (long) total);
    }

    @Override
    @Transactional
    public void restore(String type, List<Long> ids) {
        if ("project".equals(type)) {
            goViewProjectMapper.restoreByIds(ids);
        } else if ("folder".equals(type)) {
            goViewFolderMapper.restoreByIds(ids);
        } else if ("component".equals(type)) {
            goViewComponentMapper.restoreByIds(ids);
        }
    }

    @Override
    @Transactional
    public void purge(String type, List<Long> ids) {
        if ("project".equals(type)) {
            goViewProjectMemberMapper.deletePermanentlyByProjectIds(ids);
            goViewProjectMapper.deletePermanentlyByIds(ids);
        } else if ("folder".equals(type)) {
            goViewFolderMapper.deletePermanentlyByIds(ids);
        } else if ("component".equals(type)) {
            goViewComponentMapper.deletePermanentlyByIds(ids);
        }
    }

    @Override
    @Transactional
    public int cleanExpired(java.time.LocalDateTime expiredBefore) {
        List<Long> expiredProjectIds = goViewProjectMapper.selectExpiredIds(expiredBefore);
        if (!expiredProjectIds.isEmpty()) {
            goViewProjectMemberMapper.deletePermanentlyByProjectIds(expiredProjectIds);
        }
        int projectCount = goViewProjectMapper.deleteExpired(expiredBefore);
        int folderCount = goViewFolderMapper.deleteExpired(expiredBefore);
        int componentCount = goViewComponentMapper.deleteExpired(expiredBefore);
        int total = projectCount + folderCount + componentCount;
        log.info("[cleanExpired][清理 GoView 回收站数据 project={}, folder={}, component={}]",
                projectCount, folderCount, componentCount);
        return total;
    }
}
