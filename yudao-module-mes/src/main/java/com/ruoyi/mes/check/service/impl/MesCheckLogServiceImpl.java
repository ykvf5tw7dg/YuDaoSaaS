package com.ruoyi.mes.check.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.check.mapper.MesCheckLogMapper;
import com.ruoyi.mes.check.service.IMesCheckLogService;
import com.ruoyi.mes.check.domain.MesCheckLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 任务日志Service业务层处理
 * 
 * @author robin
 * @date 2023-03-27
 */
@Service
public class MesCheckLogServiceImpl implements IMesCheckLogService
{
    @Autowired
    private MesCheckLogMapper mesCheckLogMapper;

    /**
     * 查询任务日志
     * 
     * @param id 任务日志主键
     * @return 任务日志
     */
    @Override
    public MesCheckLog selectMesCheckLogById(Long id)
    {
        return mesCheckLogMapper.selectMesCheckLogById(id);
    }

    /**
     * 查询任务日志列表
     * 
     * @param mesTaskLog 任务日志
     * @return 任务日志
     */
    @Override
    public List<MesCheckLog> selectMesCheckLogList(MesCheckLog mesTaskLog)
    {
        return mesCheckLogMapper.selectMesCheckLogList(mesTaskLog);
    }

    /**
     * 新增任务日志
     * 
     * @param mesTaskLog 任务日志
     * @return 结果
     */
    @Override
    public int insertMesCheckLog(MesCheckLog mesTaskLog)
    {
        if(StringUtils.isEmpty(mesTaskLog.getCreateBy())) {
            mesTaskLog.setCreateBy(ShiroUtils.getLoginName());
        }
        mesTaskLog.setCreateTime(DateUtils.getNowDate());
        return mesCheckLogMapper.insertMesCheckLog(mesTaskLog);
    }

    /**
     * 修改任务日志
     * 
     * @param mesTaskLog 任务日志
     * @return 结果
     */
    @Override
    public int updateMesCheckLog(MesCheckLog mesTaskLog)
    {
        mesTaskLog.setUpdateBy(ShiroUtils.getLoginName());
        mesTaskLog.setUpdateTime(DateUtils.getNowDate());
        return mesCheckLogMapper.updateMesCheckLog(mesTaskLog);
    }

    /**
     * 批量删除任务日志
     * 
     * @param ids 需要删除的任务日志主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckLogByIds(String ids)
    {
        return mesCheckLogMapper.deleteMesCheckLogByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除任务日志信息
     * 
     * @param id 任务日志主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckLogById(Long id)
    {
        return mesCheckLogMapper.deleteMesCheckLogById(id);
    }
}
