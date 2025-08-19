package com.ruoyi.mes.line.opening.service;


import com.ruoyi.mes.line.opening.domain.LineOpening;

import java.util.List;


public interface ILineOpeningService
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
     *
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
     * 批量删除
     * 
     * @param ids 需要删除的主键集合
     * @return 结果
     */
    public int deleteByIds(String ids);

    /**
     * 删除
     * 
     * @param id 主键
     * @return 结果
     */
    public int deleteById(Long id);


    /*导入*/
    String importData(List<LineOpening> openingList, Boolean isUpdateSupport, String operName);

}
