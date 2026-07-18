package cn.iocoder.yudao.module.report.service.goview.threed;

import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 3D大屏 Service 接口
 *
 * 提供 3D 大屏的 CRUD 操作，用于管理 3D 可视化大屏的基本信息
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoView3dService {

    /**
     * 创建 3D大屏
     *
     * @param reqVO 3D大屏信息（含名称、图标、分类等）
     * @return 新创建的 3D大屏编号
     */
    Long create3d(@Valid GoView3dSaveReqVO reqVO);

    /**
     * 更新 3D大屏
     *
     * @param reqVO 3D大屏更新信息（必须包含 id）
     */
    void update3d(@Valid GoView3dSaveReqVO reqVO);

    /**
     * 删除 3D大屏（逻辑删除）
     *
     * @param id 3D大屏编号
     */
    void delete3d(Long id);

    /**
     * 获得单个 3D大屏详情
     *
     * @param id 3D大屏编号
     * @return 3D大屏 DO，不存在时抛 GO_VIEW_3D_NOT_EXISTS 异常
     */
    GoView3dDO get3d(Long id);

    /**
     * 获得 3D大屏列表
     *
     * @param workspaceId 工作空间编号，为空时返回全部
     * @return 3D大屏 DO 列表
     */
    List<GoView3dDO> get3dList(Long workspaceId);
}
