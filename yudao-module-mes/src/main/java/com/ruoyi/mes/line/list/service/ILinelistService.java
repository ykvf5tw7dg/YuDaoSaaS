package com.ruoyi.mes.line.list.service;

import com.ruoyi.mes.line.list.domain.Linelist;

import java.util.List;


public interface ILinelistService
{
    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    public Linelist selectById(Long id);

    /**
     * 查询
     * 
     * @param linelist
     * @return
     */
    public List<Linelist> selectList(Linelist linelist);

    /**
     * 新增
     * 
     * @param linelist
     * @return 结果
     */
    public int insert(Linelist linelist);

    /**
     * 修改
     * 
     * @param linelist
     * @return 结果
     */
    public int update(Linelist linelist);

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


    /*撤回*/
    public int chehuiById(Long id);


}
