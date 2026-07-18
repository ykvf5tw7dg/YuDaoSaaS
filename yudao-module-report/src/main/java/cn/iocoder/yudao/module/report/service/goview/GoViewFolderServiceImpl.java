package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.folder.GoViewFolderCreateReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.folder.GoViewFolderMoveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.folder.GoViewFolderRenameReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewFolderConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFolderDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFolderMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FOLDER_NOT_EXISTS;

/**
 * GoView 文件夹 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class GoViewFolderServiceImpl implements GoViewFolderService {

    @Resource
    private GoViewFolderMapper goViewFolderMapper;

    @Override
    public Long createFolder(GoViewFolderCreateReqVO reqVO) {
        GoViewFolderDO folder = GoViewFolderConvert.INSTANCE.convert(reqVO);
        if (reqVO.getParentId() == null) {
            folder.setParentId(0L);
        }
        folder.setSort(0);
        goViewFolderMapper.insert(folder);
        return folder.getId();
    }

    @Override
    public void renameFolder(GoViewFolderRenameReqVO reqVO) {
        GoViewFolderDO folder = goViewFolderMapper.selectById(reqVO.getId());
        if (folder == null) {
            throw exception(GO_VIEW_FOLDER_NOT_EXISTS);
        }
        folder.setName(reqVO.getName());
        goViewFolderMapper.updateById(folder);
    }

    @Override
    public void moveFolder(GoViewFolderMoveReqVO reqVO) {
        GoViewFolderDO folder = goViewFolderMapper.selectById(reqVO.getId());
        if (folder == null) {
            throw exception(GO_VIEW_FOLDER_NOT_EXISTS);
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
        goViewFolderMapper.deleteById(id);
    }

    @Override
    public List<GoViewFolderDO> getFolderList(Long workspaceId, Long parentId) {
        return goViewFolderMapper.selectList(
                new LambdaQueryWrapper<GoViewFolderDO>()
                        .eq(GoViewFolderDO::getWorkspaceId, workspaceId)
                        .eq(GoViewFolderDO::getParentId, parentId != null ? parentId : 0L));
    }
}
