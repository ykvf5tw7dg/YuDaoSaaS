package com.ruoyi.mes.wms.service;

import com.ruoyi.mes.wms.domain.MesWmsPallet;
import java.util.List;

/**
 * (MesWmsPallet)表服务接口
 *
 * @author 薛光泽
 * @since 2022-09-02 11:25:35
 */
public interface IMesWmsPalletService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesWmsPallet selectById(Long id);

    /**
     * 查询列表
     *
     * @param mesWmsPallet 筛选条件
     * @return 查询结果
     */
    List<MesWmsPallet> selectList(MesWmsPallet mesWmsPallet);

    /**
     * 新增数据
     *
     * @param mesWmsPallet 实例对象
     * @return 影响行数
     */
    int insert(MesWmsPallet mesWmsPallet);

    /**
     * 修改数据
     *
     * @param mesWmsPallet 实例对象
     * @return 影响行数
     */
    int update(MesWmsPallet mesWmsPallet);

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

    String importData(List<MesWmsPallet> list, Boolean isUpdateSupport, String operName);

    String getMaxNo();
}
