package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockInInspect;

import java.util.List;

/**
 * 设备台账表(MesStockInInspect)表服务接口
 *
 * @author 薛光泽
 * @since 2022-12-14 04:04:21
 */
public interface IMesStockInInspectService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockInInspect selectById(Long id);
    MesStockInInspect selectByStockInMaterialId(Long id);
    /**
     * 查询列表
     *
     * @param mesStockInInspect 筛选条件
     * @return 查询结果
     */
    List<MesStockInInspect> selectList(MesStockInInspect mesStockInInspect);

    /**
     * 新增数据
     *
     * @param mesStockInInspect 实例对象
     * @return 影响行数
     */
    int insert(MesStockInInspect mesStockInInspect);

    /**
     * 修改数据
     *
     * @param mesStockInInspect 实例对象
     * @return 影响行数
     */
    int update(MesStockInInspect mesStockInInspect);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    int deleteByStockInMaterialIds(String ids);
    int deleteByStockInId(Long id);
    int deleteByStockInIds(String ids);
     /**
     * 批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByIds(String ids);

    String importData(List<MesStockInInspect> list, Boolean isUpdateSupport, String operName);
}
