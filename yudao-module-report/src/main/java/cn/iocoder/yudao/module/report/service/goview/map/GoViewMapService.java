package cn.iocoder.yudao.module.report.service.goview.map;

import cn.iocoder.yudao.module.report.controller.admin.goview.map.vo.GoViewMapSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.map.GoViewMapDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 地图配置 Service 接口
 *
 * 提供地图配置的 CRUD 操作，支持树形懒加载和 GeoJSON 数据
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewMapService {

    /**
     * 创建地图
     *
     * @param reqVO 地图信息（含名称、类型、GeoJSON 数据等）
     * @return 新创建的地图编号
     */
    Long createMap(@Valid GoViewMapSaveReqVO reqVO);

    /**
     * 更新地图
     *
     * @param reqVO 地图更新信息（必须包含 id）
     */
    void updateMap(@Valid GoViewMapSaveReqVO reqVO);

    /**
     * 删除地图（逻辑删除）
     *
     * @param id 地图编号
     */
    void deleteMap(Long id);

    /**
     * 获得单个地图详情
     *
     * @param id 地图编号
     * @return 地图 DO，不存在时抛 GO_VIEW_MAP_NOT_EXISTS 异常
     */
    GoViewMapDO getMap(Long id);

    /**
     * 获得所有地图列表（树形结构，按 parentId 组装）
     *
     * @return 地图 DO 列表
     */
    List<GoViewMapDO> getMapList();
}
