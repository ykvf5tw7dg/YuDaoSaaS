package cn.iocoder.yudao.module.report.service.goview.folder;

import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderCreateReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderMoveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo.GoViewFolderRenameReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.folder.GoViewFolderDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 文件夹 Service 接口
 *
 * @author 芋道源码
 */
public interface GoViewFolderService {

    /**
     * 创建文件夹
     *
     * @param reqVO 文件夹信息
     * @return 新创建的文件夹编号
     */
    Long createFolder(@Valid GoViewFolderCreateReqVO reqVO);

    /**
     * 重命名文件夹
     *
     * @param reqVO 重命名信息
     */
    void renameFolder(@Valid GoViewFolderRenameReqVO reqVO);

    /**
     * 移动文件夹
     *
     * @param reqVO 移动信息
     */
    void moveFolder(@Valid GoViewFolderMoveReqVO reqVO);

    /**
     * 删除文件夹
     *
     * @param id      文件夹编号
     * @param cascade 是否级联删除内部项目
     */
    void deleteFolder(Long id, boolean cascade);

    /**
     * 获得文件夹列表
     *
     * @param workspaceId 工作空间编号
     * @param parentId    父文件夹编号
     * @return 文件夹 DO 列表
     */
    List<GoViewFolderDO> getFolderList(Long workspaceId, Long parentId);
}
