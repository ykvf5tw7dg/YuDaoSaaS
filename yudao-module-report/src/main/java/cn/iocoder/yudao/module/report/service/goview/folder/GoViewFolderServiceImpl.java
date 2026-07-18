package cn.iocoder.yudao.module.report.service.goview.folder;

import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderCreateReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderMoveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderRenameReqVO;
import cn.iocoder.yudao.module.report.convert.goview.folder.GoViewFolderConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.folder.GoViewFolderDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.folder.GoViewFolderMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FOLDER_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FOLDER_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 文件夹 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class GoViewFolderServiceImpl implements GoViewFolderService {

    @Resource
    private GoViewFolderMapper goViewFolderMapper;

    @Override
    public Long createFolder(GoViewFolderCreateReqVO reqVO) {
        // 校验同一父文件夹下名称唯一
        validateFolderNameUnique(reqVO.getWorkspaceId(), reqVO.getParentId(), reqVO.getName(), null);

        GoViewFolderDO folder = GoViewFolderConvert.INSTANCE.convert(reqVO);
        if (reqVO.getParentId() == null) {
            folder.setParentId(0L);
        }
        folder.setSort(0);
        goViewFolderMapper.insert(folder);
        log.info("创建文件夹成功, id={}, name={}, workspaceId={}", folder.getId(), folder.getName(), folder.getWorkspaceId());
        return folder.getId();
    }

    @Override
    public void renameFolder(GoViewFolderRenameReqVO reqVO) {
        GoViewFolderDO folder = goViewFolderMapper.selectById(reqVO.getId());
        if (folder == null) {
            throw exception(GO_VIEW_FOLDER_NOT_EXISTS);
        }
        // 校验同一父文件夹下名称唯一
        validateFolderNameUnique(folder.getWorkspaceId(), folder.getParentId(), reqVO.getName(), reqVO.getId());
        folder.setName(reqVO.getName());
        goViewFolderMapper.updateById(folder);
    }

    @Override
    public void moveFolder(GoViewFolderMoveReqVO reqVO) {
        GoViewFolderDO folder = goViewFolderMapper.selectById(reqVO.getId());
        if (folder == null) {
            throw exception(GO_VIEW_FOLDER_NOT_EXISTS);
        }
        // 校验目标文件夹存在
        if (reqVO.getTargetParentId() != null && reqVO.getTargetParentId() > 0) {
            if (goViewFolderMapper.selectById(reqVO.getTargetParentId()) == null) {
                throw exception(GO_VIEW_FOLDER_NOT_EXISTS);
            }
            // 防止移动到自己的子文件夹下
            if (reqVO.getTargetParentId().equals(reqVO.getId())) {
                throw exception(GO_VIEW_FOLDER_NOT_EXISTS);
            }
        }
        folder.setWorkspaceId(reqVO.getTargetWorkspaceId());
        if (reqVO.getTargetParentId() != null) {
            folder.setParentId(reqVO.getTargetParentId());
        }
        goViewFolderMapper.updateById(folder);
    }

    @Override
    public void deleteFolder(Long id, boolean cascade) {
        GoViewFolderDO folder = goViewFolderMapper.selectById(id);
        if (folder == null) {
            throw exception(GO_VIEW_FOLDER_NOT_EXISTS);
        }
        // 级联软删除子文件夹
        if (cascade) {
            List<GoViewFolderDO> children = goViewFolderMapper.selectList(
                    new LambdaQueryWrapper<GoViewFolderDO>()
                            .eq(GoViewFolderDO::getParentId, id));
            for (GoViewFolderDO child : children) {
                deleteFolder(child.getId(), true);
            }
        }
        goViewFolderMapper.softDeleteById(id, java.time.LocalDateTime.now());
        log.info("删除文件夹成功, id={}, name={}, cascade={}", id, folder.getName(), cascade);
    }

    /**
     * 校验同一父文件夹下名称唯一
     */
    private void validateFolderNameUnique(Long workspaceId, Long parentId, String name, Long excludeId) {
        Long effectiveParentId = parentId != null ? parentId : 0L;
        List<GoViewFolderDO> siblings = goViewFolderMapper.selectList(
                new LambdaQueryWrapper<GoViewFolderDO>()
                        .eq(GoViewFolderDO::getWorkspaceId, workspaceId)
                        .eq(GoViewFolderDO::getParentId, effectiveParentId)
                        .eq(GoViewFolderDO::getName, name));
        if (excludeId != null) {
            siblings = siblings.stream().filter(f -> !f.getId().equals(excludeId)).toList();
        }
        if (!siblings.isEmpty()) {
            throw exception(GO_VIEW_FOLDER_NAME_DUPLICATE);
        }
    }

    @Override
    public List<GoViewFolderDO> getFolderList(Long workspaceId, Long parentId) {
        return goViewFolderMapper.selectListWithItemCount(workspaceId, parentId != null ? parentId : 0L);
    }
}
