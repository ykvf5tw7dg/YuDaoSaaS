package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockPicking;

import java.util.List;

/**
 * 设备台账表(MesStockPicking)Mapper接口
 *
 * @author 薛光泽
 * @since 2022-09-27 10:47:45
 */
public interface MesStockPickingMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockPicking selectById(Long id);

    MesStockPicking selectByStockOutId(Long id);
    /**
     * 查询数据列表
     *
     * @param mesStockPicking 查询条件
     * @return 对象列表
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
     * 通批量删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    int deleteByIds(String[] ids);


    public String getMaxNo(String datetime);
}

