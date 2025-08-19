package com.ruoyi.mes.equlog.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.equlog.mapper.MesCollectTaskLogMapper;
import com.ruoyi.mes.equlog.domain.MesCollectTaskLog;
import com.ruoyi.mes.equlog.service.IMesCollectTaskLogService;
import com.ruoyi.common.core.text.Convert;

/**
 * 采集任务日志Service业务层处理
 * 
 * @author robin
 * @date 2023-04-27
 */
@Service
public class MesCollectTaskLogServiceImpl implements IMesCollectTaskLogService 
{
    @Autowired
    private MesCollectTaskLogMapper mesCollectTaskLogMapper;

    /**
     * 查询采集任务日志
     * 
     * @param id 采集任务日志主键
     * @return 采集任务日志
     */
    @Override
    public MesCollectTaskLog selectMesCollectTaskLogById(Long id)
    {
        return mesCollectTaskLogMapper.selectMesCollectTaskLogById(id);
    }

    /**
     * 查询采集任务日志列表
     * 
     * @param mesCollectTaskLog 采集任务日志
     * @return 采集任务日志
     */
    @Override
    public List<MesCollectTaskLog> selectMesCollectTaskLogList(MesCollectTaskLog mesCollectTaskLog)
    {
        return mesCollectTaskLogMapper.selectMesCollectTaskLogList(mesCollectTaskLog);
    }

    /**
     * 新增采集任务日志
     * 
     * @param mesCollectTaskLog 采集任务日志
     * @return 结果
     */
    @Override
    public int insertMesCollectTaskLog(MesCollectTaskLog mesCollectTaskLog)
    {

















        mesCollectTaskLog.setCreateTime(DateUtils.getNowDate());




        return mesCollectTaskLogMapper.insertMesCollectTaskLog(mesCollectTaskLog);
    }

    /**
     * 修改采集任务日志
     * 
     * @param mesCollectTaskLog 采集任务日志
     * @return 结果
     */
    @Override
    public int updateMesCollectTaskLog(MesCollectTaskLog mesCollectTaskLog)
    {
        mesCollectTaskLog.setUpdateBy(ShiroUtils.getLoginName());
        mesCollectTaskLog.setUpdateTime(DateUtils.getNowDate());
        return mesCollectTaskLogMapper.updateMesCollectTaskLog(mesCollectTaskLog);
    }

    /**
     * 批量删除采集任务日志
     * 
     * @param ids 需要删除的采集任务日志主键
     * @return 结果
     */
    @Override
    public int deleteMesCollectTaskLogByIds(String ids)
    {
        return mesCollectTaskLogMapper.deleteMesCollectTaskLogByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除采集任务日志信息
     * 
     * @param id 采集任务日志主键
     * @return 结果
     */
    @Override
    public int deleteMesCollectTaskLogById(Long id)
    {
        return mesCollectTaskLogMapper.deleteMesCollectTaskLogById(id);
    }
}
