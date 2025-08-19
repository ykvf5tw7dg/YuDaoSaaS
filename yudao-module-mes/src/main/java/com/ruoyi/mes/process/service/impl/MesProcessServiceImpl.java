package com.ruoyi.mes.process.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.process.mapper.MesProcessMapper;
import com.ruoyi.mes.process.domain.MesProcess;
import com.ruoyi.mes.process.service.IMesProcessService;
import com.ruoyi.common.core.text.Convert;

/**
 * 工艺流程Service业务层处理
 * 
 * @author robin
 * @date 2022-12-04
 */
@Service
public class MesProcessServiceImpl implements IMesProcessService 
{
    @Autowired
    private MesProcessMapper mesProcessMapper;

    /**
     * 查询工艺流程
     * 
     * @param id 工艺流程主键
     * @return 工艺流程
     */
    @Override
    public MesProcess selectMesProcessById(Long id)
    {
        return mesProcessMapper.selectMesProcessById(id);
    }

    /**
     * 查询工艺流程列表
     * 
     * @param mesProcess 工艺流程
     * @return 工艺流程
     */
    @Override
    public List<MesProcess> selectMesProcessList(MesProcess mesProcess)
    {
        return mesProcessMapper.selectMesProcessList(mesProcess);
    }

    /**
     * 新增工艺流程
     * 
     * @param mesProcess 工艺流程
     * @return 结果
     */
    @Override
    public int insertMesProcess(MesProcess mesProcess)
    {
        mesProcess.setCreateBy(ShiroUtils.getLoginName());
        mesProcess.setCreateTime(DateUtils.getNowDate());
        return mesProcessMapper.insertMesProcess(mesProcess);
    }

    /**
     * 修改工艺流程
     * 
     * @param mesProcess 工艺流程
     * @return 结果
     */
    @Override
    public int updateMesProcess(MesProcess mesProcess)
    {
        mesProcess.setUpdateBy(ShiroUtils.getLoginName());
        mesProcess.setUpdateTime(DateUtils.getNowDate());
        return mesProcessMapper.updateMesProcess(mesProcess);
    }

    /**
     * 批量删除工艺流程
     * 
     * @param ids 需要删除的工艺流程主键
     * @return 结果
     */
    @Override
    public int deleteMesProcessByIds(String ids)
    {
        return mesProcessMapper.deleteMesProcessByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除工艺流程信息
     * 
     * @param id 工艺流程主键
     * @return 结果
     */
    @Override
    public int deleteMesProcessById(Long id)
    {
        return mesProcessMapper.deleteMesProcessById(id);
    }
}
