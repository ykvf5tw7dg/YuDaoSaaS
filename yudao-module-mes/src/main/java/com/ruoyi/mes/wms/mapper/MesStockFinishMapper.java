package com.ruoyi.mes.wms.mapper;

import com.ruoyi.mes.wms.domain.MesStockFinish;
import java.util.List;

/**
 * 出库交接(MesStockFinish)Mapper接口
 *
 * @author 薛光泽
 * @since 2022-10-16 00:29:08
 */
public interface MesStockFinishMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    MesStockFinish selectById(Long id);

    /**
     * 查询数据列表
     *
     * @param mesStockFinish 查询条件
     * @return 对象列表
     */
    List<MesStockFinish> selectList(MesStockFinish mesStockFinish);

    /**
     * 新增数据
     *
     * @param mesStockFinish 实例对象
     * @return 影响行数
     */
    int insert(MesStockFinish mesStockFinish);

    /**
     * 修改数据
     *
     * @param mesStockFinish 实例对象
     * @return 影响行数
     */
    int update(MesStockFinish mesStockFinish);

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

