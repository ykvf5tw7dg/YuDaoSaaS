package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.recycle.RecycleItemRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.recycle.RecyclePageReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewProjectDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewProjectMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFolderMapper;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFolderDO;
import cn.iocoder.yudao.module.report.enums.GoViewRecycleTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_RECYCLE_BIN_EMPTY;

/**
 * GoView 回收站 Service 实现类
 */
@Service
public class GoViewRecycleServiceImpl implements GoViewRecycleService {

    @Resource
    private GoViewProjectMapper goViewProjectMapper;

    @Resource
    private GoViewFolderMapper goViewFolderMapper;

    @Override
    public PageResult<RecycleItemRespVO> getRecyclePage(RecyclePageReqVO reqVO) {
        // 默认查询所有类型
        List<RecycleItemRespVO> items = new ArrayList<>();

        if (reqVO.getType() == null || "project".equals(reqVO.getType())) {
            List<GoViewProjectDO> deletedProjects = goViewProjectMapper.selectDeletedList(reqVO.getWorkspaceId());
            for (GoViewProjectDO project : deletedProjects) {
                RecycleItemRespVO item = new RecycleItemRespVO();
                item.setId(project.getId());
                item.setName(project.getName());
                item.setType("project");
                item.setDeleteTime(project.getUpdateTime());
                items.add(item);
            }
        }

        if (reqVO.getType() == null || "folder".equals(reqVO.getType())) {
            List<GoViewFolderDO> deletedFolders = goViewFolderMapper.selectDeletedList(reqVO.getWorkspaceId());
            for (GoViewFolderDO folder : deletedFolders) {
                RecycleItemRespVO item = new RecycleItemRespVO();
                item.setId(folder.getId());
                item.setName(folder.getName());
                item.setType("folder");
                item.setDeleteTime(folder.getUpdateTime());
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
        }
    }

    @Override
    @Transactional
    public void purge(String type, List<Long> ids) {
        if ("project".equals(type)) {
            goViewProjectMapper.deletePermanentlyByIds(ids);
        } else if ("folder".equals(type)) {
            goViewFolderMapper.deletePermanentlyByIds(ids);
        }
    }
}
