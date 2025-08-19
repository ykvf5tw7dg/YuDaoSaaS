package com.ruoyi.mes.line.receive.service;


import com.ruoyi.mes.line.receive.domain.LineReceive;

import java.util.List;

public interface ILineReceiveService
{
    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    public LineReceive selectById(Long id);

    /**
     * 查询
     * 
     * @param lineReceive
     * @return
     */
    public List<LineReceive> selectList(LineReceive lineReceive);

    /**
     * 新增
     * 
     * @param lineReceive
     * @return 结果
     */
    public int insert(LineReceive lineReceive);

    /**
     * 修改
     * 
     * @param lineReceive
     * @return 结果
     */
    public int update(LineReceive lineReceive);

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




}
