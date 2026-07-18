package cn.iocoder.yudao.module.report.service.goview.threed;

import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dVersionSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dVersionDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 3D版本 Service 接口
 *
 * 提供 3D 大屏版本的 CRUD 操作，用于管理 3D 大屏的版本历史
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoView3dVersionService {

    /**
     * 创建 3D版本
     *
     * @param reqVO 3D版本信息（含 3D大屏编号、版本数据等）
     * @return 新创建的 3D版本编号
     */
    Long create3dVersion(@Valid GoView3dVersionSaveReqVO reqVO);

    /**
     * 更新 3D版本
     *
     * @param reqVO 3D版本更新信息（必须包含 id）
     */
    void update3dVersion(@Valid GoView3dVersionSaveReqVO reqVO);

    /**
     * 删除 3D版本（逻辑删除）
     *
     * @param id 3D版本编号
     */
    void delete3dVersion(Long id);

    /**
     * 获得单个 3D版本详情
     *
     * @param id 3D版本编号
     * @return 3D版本 DO，不存在时抛 GO_VIEW_3D_VERSION_NOT_EXISTS 异常
     */
    GoView3dVersionDO get3dVersion(Long id);

    /**
     * 获得所有 3D版本列表
     *
     * @return 3D版本 DO 列表
     */
    List<GoView3dVersionDO> get3dVersionList();

    /**
     * 根据 3D大屏编号获得版本列表
     *
     * @param visual3dId 3D大屏编号
     * @return 3D版本 DO 列表
     */
    List<GoView3dVersionDO> get3dVersionListBy3dId(Long visual3dId);
    void restore3dVersion(Long id);
}
