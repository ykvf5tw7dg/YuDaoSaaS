package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockMove;

import java.util.List;

/**
 * 设备台账表(MesStockMove)Mapper接口
 *
 * @author 薛光泽
 * @since 2022-10-18 00:41:19
 */
public interface MesStockMoveMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockMove selectById(Long id);

    /**
     * 查询数据列表
     *
     * @param mesStockMove 查询条件
     * @return 对象列表
     */
    List<MesStockMove> selectList(MesStockMove mesStockMove);

    /**
     * 新增数据
     *
     * @param mesStockMove 实例对象
     * @return 影响行数
     */
    int insert(MesStockMove mesStockMove);

    /**
     * 修改数据
     *
     * @param mesStockMove 实例对象
     * @return 影响行数
     */
    int update(MesStockMove mesStockMove);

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

    public String getMaxNo(String datetime);
}

