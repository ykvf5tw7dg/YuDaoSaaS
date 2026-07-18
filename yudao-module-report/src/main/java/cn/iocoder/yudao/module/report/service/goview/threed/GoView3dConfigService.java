package cn.iocoder.yudao.module.report.service.goview.threed;

import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dConfigSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dConfigDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 3D配置 Service 接口
 *
 * 提供 3D 大屏配置的 CRUD 操作，用于管理 3D 大屏的场景配置信息
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoView3dConfigService {

    /**
     * 创建 3D配置
     *
     * @param reqVO 3D配置信息（含 3D大屏编号、配置选项等）
     * @return 新创建的 3D配置编号
     */
    Long create3dConfig(@Valid GoView3dConfigSaveReqVO reqVO);

    /**
     * 更新 3D配置
     *
     * @param reqVO 3D配置更新信息（必须包含 id）
     */
    void update3dConfig(@Valid GoView3dConfigSaveReqVO reqVO);

    /**
     * 删除 3D配置（逻辑删除）
     *
     * @param id 3D配置编号
     */
    void delete3dConfig(Long id);

    /**
     * 获得单个 3D配置详情
     *
     * @param id 3D配置编号
     * @return 3D配置 DO，不存在时抛 GO_VIEW_3D_CONFIG_NOT_EXISTS 异常
     */
    GoView3dConfigDO get3dConfig(Long id);

    /**
     * 获得所有 3D配置列表
     *
     * @return 3D配置 DO 列表
     */
    List<GoView3dConfigDO> get3dConfigList();

    /**
     * 根据 3D大屏编号获得配置列表
     *
     * @param visual3dId 3D大屏编号
     * @return 3D配置 DO 列表
     */
    List<GoView3dConfigDO> get3dConfigListBy3dId(Long visual3dId);
}
