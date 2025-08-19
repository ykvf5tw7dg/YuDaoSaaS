package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockPickingMaterialPicking;

import java.util.List;

/**
 * 出库预分配明细(MesStockPickingMaterialPicking)表服务接口
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:33
 */
public interface IMesStockPickingMaterialPickingService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockPickingMaterialPicking selectById(Long id);

    /**
     * 查询列表
     *
     * @param mesStockPickingMaterialPicking 筛选条件
     * @return 查询结果
     */
    List<MesStockPickingMaterialPicking> selectList(MesStockPickingMaterialPicking mesStockPickingMaterialPicking);

    /**
     * 新增数据
     *
     * @param mesStockPickingMaterialPicking 实例对象
     * @return 影响行数
     */
    int insert(MesStockPickingMaterialPicking mesStockPickingMaterialPicking);

    /**
     * 修改数据
     *
     * @param mesStockPickingMaterialPicking 实例对象
     * @return 影响行数
     */
    int update(MesStockPickingMaterialPicking mesStockPickingMaterialPicking);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);
    
     /**
     * 批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByIds(String ids);

    String importData(List<MesStockPickingMaterialPicking> list, Boolean isUpdateSupport, String operName);
}
