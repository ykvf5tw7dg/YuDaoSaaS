package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource.GoViewDatasourceSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewDatasourceDO;

import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 数据源 Service 接口
 *
 * 提供数据源的 CRUD 操作及连通性测试功能
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewDatasourceService {

    /**
     * 创建数据源
     *
     * @param reqVO 数据源配置信息（含驱动、连接地址、认证信息等）
     * @return 新创建的数据源编号
     */
    Long createDatasource(@Valid GoViewDatasourceSaveReqVO reqVO);

    /**
     * 更新数据源
     *
     * @param reqVO 数据源更新信息（必须包含 id）
     */
    void updateDatasource(@Valid GoViewDatasourceSaveReqVO reqVO);

    /**
     * 删除数据源（逻辑删除）
     *
     * @param id 数据源编号
     */
    void deleteDatasource(Long id);

    /**
     * 获得单个数据源详情
     *
     * @param id 数据源编号
     * @return 数据源 DO，不存在时抛 GO_VIEW_DATASOURCE_NOT_EXISTS 异常
     */
    GoViewDatasourceDO getDatasource(Long id);

    /**
     * 获得所有数据源列表
     *
     * @return 数据源 DO 列表
     */
    List<GoViewDatasourceDO> getDatasourceList();

    /**
     * 测试数据源连通性
     *
     * @param reqVO 数据源配置信息
     * @return 是否连通成功
     */
    boolean testConnection(@Valid GoViewDatasourceSaveReqVO reqVO);
}
