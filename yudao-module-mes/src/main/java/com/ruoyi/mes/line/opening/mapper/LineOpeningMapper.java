package com.ruoyi.mes.line.opening.mapper;


import com.ruoyi.mes.line.opening.domain.LineOpening;

import java.util.List;


public interface LineOpeningMapper
{
    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    public LineOpening selectById(Long id);

    /**
     * 查询
     * 
     * @param lineOpening
     * @return
     */
    public List<LineOpening> selectList(LineOpening lineOpening);

    /**
     * 新增
     * 
     * @param lineOpening
     * @return 结果
     */
    public int insert(LineOpening lineOpening);

    /**
     * 修改
     * 
     * @param lineOpening
     * @return 结果
     */
    public int update(LineOpening lineOpening);

    /**
     * 删除
     * 
     * @param id 主键
     * @return 结果
     */
    public int deleteById(Long id);

    /**
     * 批量删除
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteByIds(String[] ids);



}
