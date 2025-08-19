package com.ruoyi.mes.line.list.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.line.list.domain.Linelist;
import com.ruoyi.mes.line.list.mapper.LinelistMapper;
import com.ruoyi.mes.line.list.service.ILinelistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class LinelistServiceImpl implements ILinelistService
{
    @Autowired
    private LinelistMapper linelistMapper;

    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    @Override
    public Linelist selectById(Long id)
    {
        return linelistMapper.selectById(id);
    }

    /**
     * 查询
     * 
     * @param linelist
     * @return
     */
    @Override
    public List<Linelist> selectList(Linelist linelist)
    {
        return linelistMapper.selectList(linelist);
    }

    /**
     * 新增
     * 
     * @param linelist
     * @return 结果
     */
    @Override
    public int insert(Linelist linelist)
    {
        linelist.setCreateTime(DateUtils.getNowDate());
        return linelistMapper.insert(linelist);
    }

    /**
     * 修改
     * 
     * @param linelist
     * @return 结果
     */
    @Override
    public int update(Linelist linelist)
    {
        linelist.setResult("0");
        linelist.setUpdateTime(DateUtils.getNowDate());
        return linelistMapper.update(linelist);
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
        return linelistMapper.deleteByIds(Convert.toStrArray(ids));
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
        return linelistMapper.deleteById(id);
    }


    @Override
    public int chehuiById(Long id)
    {
        return linelistMapper.chehuiById(id);
    }


}
