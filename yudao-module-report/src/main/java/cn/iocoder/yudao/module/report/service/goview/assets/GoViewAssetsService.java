package cn.iocoder.yudao.module.report.service.goview.assets;

import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsImportReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.assets.GoViewAssetsDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 资源管理 Service 接口
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewAssetsService {

    /**
     * 创建资源
     *
     * @param reqVO 资源信息
     * @return 新创建的资源编号
     */
    Long createAssets(@Valid GoViewAssetsSaveReqVO reqVO);

    /**
     * 按来源标识幂等导入资源；已存在记录会更新，未存在记录会新增。
     *
     * @return 新增或更新的记录数
     */
    int importAssets(@Valid GoViewAssetsImportReqVO reqVO);

    /**
     * 更新资源
     *
     * @param reqVO 资源更新信息（必须包含 id）
     */
    void updateAssets(@Valid GoViewAssetsSaveReqVO reqVO);

    /**
     * 删除资源（逻辑删除）
     *
     * @param id 资源编号
     */
    void deleteAssets(Long id);

    /**
     * 获得单个资源详情
     *
     * @param id 资源编号
     * @return 资源 DO，不存在时抛 GO_VIEW_ASSETS_NOT_EXISTS 异常
     */
    GoViewAssetsDO getAssets(Long id);

    /**
     * 获得资源列表
     *
     * @param workspaceId 工作空间编号，为空时返回全部
     * @return 资源 DO 列表
     */
    List<GoViewAssetsDO> getAssetsList(Long workspaceId);
}
