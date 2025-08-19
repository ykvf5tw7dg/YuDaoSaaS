package com.ruoyi.mes.line.returm.mapper;


import com.ruoyi.mes.line.returm.domain.LineReturn;

import java.util.List;


public interface LineReturnMapper
{
    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    public LineReturn selectById(Long id);

    /**
     * 查询
     * 
     * @param lineReturn
     * @return
     */
    public List<LineReturn> selectList(LineReturn lineReturn);

    /**
     * 新增
     * 
     * @param lineReturn
     * @return 结果
     */
    public int insert(LineReturn lineReturn);

    /**
     * 修改
     * 
     * @param lineReturn
     * @return 结果
     */
    public int update(LineReturn lineReturn);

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
