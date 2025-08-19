package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockPicking;

import java.util.List;

/**
 * 设备台账表(MesStockPicking)表服务接口
 *
 * @author 薛光泽
 * @since 2022-09-27 10:47:45
 */
public interface IMesStockPickingService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockPicking selectById(Long id);

    MesStockPicking selectByStockOutId(Long id);
    /**
     * 查询列表
     *
     * @param mesStockPicking 筛选条件
     * @return 查询结果
     */
    List<MesStockPicking> selectList(MesStockPicking mesStockPicking);

    /**
     * 新增数据
     *
     * @param mesStockPicking 实例对象
     * @return 影响行数
     */
    int insert(MesStockPicking mesStockPicking);

    /**
     * 修改数据
     *
     * @param mesStockPicking 实例对象
     * @return 影响行数
     */
    int update(MesStockPicking mesStockPicking);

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

    String importData(List<MesStockPicking> list, Boolean isUpdateSupport, String operName);


    public String getMaxNo(String datetime);
}
