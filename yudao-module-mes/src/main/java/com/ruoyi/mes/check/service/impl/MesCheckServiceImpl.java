package com.ruoyi.mes.check.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.check.domain.MesCheck;
import com.ruoyi.mes.check.mapper.MesCheckMapper;
import com.ruoyi.mes.check.service.IMesCheckService;
import com.ruoyi.mes.task.domain.MesTask;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 质检单Service业务层处理
 * 
 * @author xgz
 * @date 2022-07-06
 */
@Service
public class MesCheckServiceImpl implements IMesCheckService
{
    @Autowired
    private MesCheckMapper mesCheckMapper;

    /**
     * 查询质检单
     * 
     * @param id 质检单主键
     * @return 质检单
     */
    @Override
    public MesCheck selectMesCheckById(Long id)
    {
        return mesCheckMapper.selectMesCheckById(id);
    }

    /**
     * 查询质检单
     *
     * @param id 任务单主键
     * @return 质检单
     */
    @Override
    public MesCheck selectMesCheckByTaskId(Long id)
    {
        return mesCheckMapper.selectMesCheckByTaskId(id);
    }


    /**
     * 查询质检单列表
     * 
     * @param mesTask 质检单
     * @return 质检单
     */
    @Override
    public List<MesTask> selectMesTaskList(MesTask mesTask)
    {
        return mesCheckMapper.selectMesTaskList(mesTask);
    }

    /**
     * 新增质检单
     * 
     * @param mesCheck 质检单
     * @return 结果
     */
    @Override
    public int insertMesCheck(MesCheck mesCheck)
    {
        mesCheck.setCreateTime(DateUtils.getNowDate());
        return mesCheckMapper.insertMesCheck(mesCheck);
    }

    /**
     * 修改质检单
     * 
     * @param mesCheck 质检单
     * @return 结果
     */
    @Override
    public int updateMesCheck(MesCheck mesCheck)
    {
        mesCheck.setUpdateTime(DateUtils.getNowDate());
        return mesCheckMapper.updateMesCheck(mesCheck);
    }

    /**
     * 批量删除质检单
     * 
     * @param ids 需要删除的质检单主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckByIds(String ids)
    {
        return mesCheckMapper.deleteMesCheckByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除质检单信息
     * 
     * @param id 质检单主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckById(Long id)
    {
        return mesCheckMapper.deleteMesCheckById(id);
    }
}
