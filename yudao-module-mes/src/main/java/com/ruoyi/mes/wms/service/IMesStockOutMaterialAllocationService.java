package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockOutMaterialAllocation;

import java.util.List;

/**
 * 出库预分配(MesStockOutMaterialAllocation)表服务接口
 *
 * @author 薛光泽
 * @since 2022-09-22 00:00:11
 */
public interface IMesStockOutMaterialAllocationService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockOutMaterialAllocation selectById(Long id);

    /**
     * 查询列表
     *
     * @param mesStockOutMaterialAllocation 筛选条件
     * @return 查询结果
     */
    List<MesStockOutMaterialAllocation> selectList(MesStockOutMaterialAllocation mesStockOutMaterialAllocation);

    /**
     * 新增数据
     *
     * @param mesStockOutMaterialAllocation 实例对象
     * @return 影响行数
     */
    int insert(MesStockOutMaterialAllocation mesStockOutMaterialAllocation);

    /**
     * 修改数据
     *
     * @param mesStockOutMaterialAllocation 实例对象
     * @return 影响行数
     */
    int update(MesStockOutMaterialAllocation mesStockOutMaterialAllocation);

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

    String importData(List<MesStockOutMaterialAllocation> list, Boolean isUpdateSupport, String operName);
}
