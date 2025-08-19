package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesStockReject;
import java.util.List;

/**
 * 入库表(MesStockReject)表服务接口
 *
 * @author 薛光泽
 * @since 2022-12-14 06:09:37
 */
public interface IMesStockRejectService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockReject selectById(Long id);

    /**
     * 查询列表
     *
     * @param mesStockReject 筛选条件
     * @return 查询结果
     */
    List<MesStockReject> selectList(MesStockReject mesStockReject);

    /**
     * 新增数据
     *
     * @param mesStockReject 实例对象
     * @return 影响行数
     */
    int insert(MesStockReject mesStockReject);

    /**
     * 修改数据
     *
     * @param mesStockReject 实例对象
     * @return 影响行数
     */
    int update(MesStockReject mesStockReject);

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

    String importData(List<MesStockReject> list, Boolean isUpdateSupport, String operName);
}
