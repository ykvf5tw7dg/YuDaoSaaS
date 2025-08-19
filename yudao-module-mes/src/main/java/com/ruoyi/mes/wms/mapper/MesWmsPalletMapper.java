package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesWmsPallet;
import java.util.List;

/**
 * (MesWmsPallet)Mapper接口
 *
 * @author 薛光泽
 * @since 2022-09-02 11:25:36
 */
public interface MesWmsPalletMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesWmsPallet selectById(Long id);

    /**
     * 查询数据列表
     *
     * @param mesWmsPallet 查询条件
     * @return 对象列表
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
     * 通批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByIds(String[] ids);

    public String getMaxNo();
}

