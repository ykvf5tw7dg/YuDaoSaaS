package cn.iocoder.yudao.module.report.service.goview.version;

import cn.iocoder.yudao.module.report.controller.admin.goview.version.vo.GoViewVersionSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.version.GoViewVersionDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 版本历史 Service 接口
 *
 * 提供大屏项目版本快照的 CRUD 操作及版本回滚功能
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewVersionService {

    /**
     * 创建版本快照
     *
     * @param reqVO 版本快照信息（含项目 ID、快照数据、版本号等）
     * @return 新创建的版本编号
     */
    Long createVersion(@Valid GoViewVersionSaveReqVO reqVO);

    /**
     * 更新版本信息
     *
     * @param reqVO 版本更新信息（必须包含 id）
     */
    void updateVersion(@Valid GoViewVersionSaveReqVO reqVO);

    /**
     * 删除版本（逻辑删除）
     *
     * @param id 版本编号
     */
    void deleteVersion(Long id);

    /**
     * 获得单个版本详情
     *
     * @param id 版本编号
     * @return 版本 DO，不存在时抛 GO_VIEW_VERSION_NOT_EXISTS 异常
     */
    GoViewVersionDO getVersion(Long id);

    /**
     * 获得指定项目的所有版本列表
     *
     * @param projectId 大屏项目 ID
     * @return 该项目的版本 DO 列表
     */
    List<GoViewVersionDO> getVersionListByProjectId(Long projectId);

    void restoreVersion(Long id);
}
