package cn.iocoder.yudao.module.report.service.goview.scada;

import cn.iocoder.yudao.module.report.controller.admin.goview.scada.vo.GoViewScadaSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.scada.GoViewScadaDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 组态设备 Service 接口
 *
 * 提供 IoT 组态设备的 CRUD 操作，用于管理组态大屏连接的 IoT 设备
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewScadaService {

    /**
     * 创建组态设备
     *
     * @param reqVO 组态设备信息（含设备名称、产品 Key、认证信息等）
     * @return 新创建的组态设备编号
     */
    Long createScada(@Valid GoViewScadaSaveReqVO reqVO);

    /**
     * 更新组态设备
     *
     * @param reqVO 组态设备更新信息（必须包含 id）
     */
    void updateScada(@Valid GoViewScadaSaveReqVO reqVO);

    /**
     * 删除组态设备（逻辑删除）
     *
     * @param id 组态设备编号
     */
    void deleteScada(Long id);

    /**
     * 获得单个组态设备详情
     *
     * @param id 组态设备编号
     * @return 组态设备 DO，不存在时抛 GO_VIEW_SCADA_NOT_EXISTS 异常
     */
    GoViewScadaDO getScada(Long id);

    /**
     * 获得所有组态设备列表
     *
     * @return 组态设备 DO 列表
     */
    List<GoViewScadaDO> getScadaList();
    boolean testConnection(Long id);
}
