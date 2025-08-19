package com.ruoyi.mes.line.issue.mapper;

import com.ruoyi.mes.line.issue.domain.LineIssue;

import java.util.List;


public interface LineIssueMapper
{
    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    public LineIssue selectById(Long id);

    /**
     * 查询
     * 
     * @param lineIssue
     * @return
     */
    public List<LineIssue> selectList(LineIssue lineIssue);

    /**
     * 新增
     * 
     * @param lineIssue
     * @return 结果
     */
    public int insert(LineIssue lineIssue);

    /**
     * 修改
     * 
     * @param lineIssue
     * @return 结果
     */
    public int update(LineIssue lineIssue);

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
