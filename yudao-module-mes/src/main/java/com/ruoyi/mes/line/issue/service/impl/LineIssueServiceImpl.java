package com.ruoyi.mes.line.issue.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.line.issue.domain.LineIssue;
import com.ruoyi.mes.line.issue.mapper.LineIssueMapper;
import com.ruoyi.mes.line.issue.service.ILineIssueService;
import com.ruoyi.mes.line.receive.domain.LineReceive;
import com.ruoyi.mes.line.receive.mapper.LineReceiveMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class LineIssueServiceImpl implements ILineIssueService
{
    @Autowired
    private LineIssueMapper lineIssueMapper;


    @Autowired
    private LineReceiveMapper lineReceiveMapper;

    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    @Override
    public LineIssue selectById(Long id)
    {
        return lineIssueMapper.selectById(id);
    }

    /**
     * 查询
     * 
     * @param lineIssue
     * @return
     */
    @Override
    public List<LineIssue> selectList(LineIssue lineIssue)
    {
        return lineIssueMapper.selectList(lineIssue);
    }

    /**
     * 新增
     * 
     * @param lineIssue
     * @return 结果
     */
    @Override
    public int insert(LineIssue lineIssue)
    {
        //更新收料单剩余数量为0，一个批次领完
        LineReceive lineReceive = new LineReceive();
        lineReceive.setLeaveNum("0");
        lineReceive.setBatchNumber(lineIssue.getBatchNumber());
        lineReceive.setMaterialCode(lineIssue.getMaterialCode());
        lineReceive.setReceiveNum(lineIssue.getIssueNum());
        List<LineReceive> list = lineReceiveMapper.selectList(lineReceive);
        if (list != null && list.size() > 0){
            Long id = list.get(0).getId();
            lineReceive.setId(id);
            lineReceiveMapper.update(lineReceive);
        }

        lineIssue.setCreateTime(DateUtils.getNowDate());
        return lineIssueMapper.insert(lineIssue);
    }

    /**
     * 修改
     * 
     * @param lineIssue
     * @return 结果
     */
    @Override
    public int update(LineIssue lineIssue)
    {
        lineIssue.setResult("0");
        lineIssue.setUpdateTime(DateUtils.getNowDate());
        return lineIssueMapper.update(lineIssue);
    }

    /**
     * 批量删除
     * 
     * @param ids 需要删除的主键
     * @return 结果
     */
    @Override
    public int deleteByIds(String ids)
    {
        return lineIssueMapper.deleteByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除信息
     * 
     * @param id 主键
     * @return 结果
     */
    @Override
    public int deleteById(Long id)
    {
        return lineIssueMapper.deleteById(id);
    }





}
