package com.ruoyi.mes.task.service.impl;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.task.service.IMesTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.task.mapper.MesTaskLogMapper;
import com.ruoyi.mes.task.domain.MesTaskLog;
import com.ruoyi.mes.task.service.IMesTaskLogService;
import com.ruoyi.common.core.text.Convert;

/**
 * 任务日志Service业务层处理
 * 
 * @author robin
 * @date 2023-03-27
 */
@Service
public class MesTaskLogServiceImpl implements IMesTaskLogService 
{
    @Autowired
    private MesTaskLogMapper mesTaskLogMapper;

    /**
     * 查询任务日志
     * 
     * @param id 任务日志主键
     * @return 任务日志
     */
    @Override
    public MesTaskLog selectMesTaskLogById(Long id)
    {
        return mesTaskLogMapper.selectMesTaskLogById(id);
    }

    /**
     * 查询任务日志列表
     * 
     * @param mesTaskLog 任务日志
     * @return 任务日志
     */
    @Override
    public List<MesTaskLog> selectMesTaskLogList(MesTaskLog mesTaskLog)
    {
        return mesTaskLogMapper.selectMesTaskLogList(mesTaskLog);
    }

    /**
     * 新增任务日志
     * 
     * @param mesTaskLog 任务日志
     * @return 结果
     */
    @Autowired
    JdbcTemplate jdbcTemplate;
    @Override
    public int insertMesTaskLog(MesTaskLog mesTaskLog)
    {
        if(StringUtils.isEmpty(mesTaskLog.getCreateBy())) {
            mesTaskLog.setCreateBy(ShiroUtils.getLoginName());
        }
        mesTaskLog.setCreateTime(DateUtils.getNowDate());
        if(mesTaskLogMapper.insertMesTaskLog(mesTaskLog)>0){
            MesTaskLog taskLog=new MesTaskLog();
            taskLog.setTaskId(mesTaskLog.getTaskId());
            List<MesTaskLog> logList=mesTaskLogMapper.selectMesTaskLogList(taskLog);
            //仅有一个报工单时，即改变任务的状态为生产中
            if(logList.size()==1){
                //2表示生产中，3表示已延时，4表示已完成，5表示延时完成
                jdbcTemplate.update("update mes_task set status='2',over_time='"+DateUtils.getDate()+"' where id="+mesTaskLog.getTaskId());
                //如果更新生产订单的开始时间
                List<Map<String,Object>> mapList=jdbcTemplate.queryForList("select id from mes_order where (ISNULL(real_startdate) or real_startdate='') and order_code='"+mesTaskLog.getOrderCode()+"'");
                if (mapList.size()>0){
                    jdbcTemplate.update("update mes_order set real_startdate='"+DateUtils.getDate()+"' where (ISNULL(real_startdate) or real_startdate='') and order_code='"+mesTaskLog.getOrderCode()+"'");
                }
            }
            return 1;
        }else{
            return 0;
        }
    }

    /**
     * 修改任务日志
     * 
     * @param mesTaskLog 任务日志
     * @return 结果
     */
    @Autowired
    IMesTaskService iMesTaskService;
    @Override
    public int updateMesTaskLog(MesTaskLog mesTaskLog)
    {
        mesTaskLog.setUpdateBy(ShiroUtils.getLoginName());
        mesTaskLog.setUpdateTime(DateUtils.getNowDate());
        if(mesTaskLogMapper.updateMesTaskLog(mesTaskLog)>0){
            //检测是否所有的同报工数量和是否等于计划产量，如果相同表示任务已经完成
            //如果任务完成，就检测同级的所有任务是否都已完成，如果完成就标识生产订单完成
            //如果订单完成，就生产对应的产品入库和相关材料的出库单，同时修改入库数量和出库数量
            if(mesTaskLog.getStatus().equals("1")) {
                iMesTaskService.updateMesTask4Log(mesTaskLog);
            }
            return 1;
        }else{
            return 0;
        }
    }

    /**
     * 批量删除任务日志
     * 
     * @param ids 需要删除的任务日志主键
     * @return 结果
     */
    @Override
    public int deleteMesTaskLogByIds(String ids)
    {
        return mesTaskLogMapper.deleteMesTaskLogByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除任务日志信息
     * 
     * @param id 任务日志主键
     * @return 结果
     */
    @Override
    public int deleteMesTaskLogById(Long id)
    {
        return mesTaskLogMapper.deleteMesTaskLogById(id);
    }
}
