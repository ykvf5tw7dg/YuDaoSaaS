package com.ruoyi.mes.line.receive.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.line.receive.domain.LineReceive;
import com.ruoyi.mes.line.receive.mapper.LineReceiveMapper;
import com.ruoyi.mes.line.receive.service.ILineReceiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class LineReceiveServiceImpl implements ILineReceiveService
{
    @Autowired
    private LineReceiveMapper lineReceiveMapper;

    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    @Override
    public LineReceive selectById(Long id)
    {
        return lineReceiveMapper.selectById(id);
    }

    /**
     * 查询
     * 
     * @param lineReceive
     * @return
     */
    @Override
    public List<LineReceive> selectList(LineReceive lineReceive)
    {
        return lineReceiveMapper.selectList(lineReceive);
    }

    /**
     * 新增
     * 
     * @param lineReceive
     * @return 结果
     */
    @Override
    public int insert(LineReceive lineReceive)
    {
        lineReceive.setCreateTime(DateUtils.getNowDate());
        return lineReceiveMapper.insert(lineReceive);
    }

    /**
     * 修改
     * 
     * @param lineReceive
     * @return 结果
     */
    @Override
    public int update(LineReceive lineReceive)
    {
        lineReceive.setUpdateTime(DateUtils.getNowDate());
        return lineReceiveMapper.update(lineReceive);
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
        return lineReceiveMapper.deleteByIds(Convert.toStrArray(ids));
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
        return lineReceiveMapper.deleteById(id);
    }




}
