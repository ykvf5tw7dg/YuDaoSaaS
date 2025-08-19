package com.ruoyi.mes.orderjob.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.orderjob.mapper.MesOrderJobMapper;
import com.ruoyi.mes.orderjob.domain.MesOrderJob;
import com.ruoyi.mes.orderjob.service.IMesOrderJobService;
import com.ruoyi.common.core.text.Convert;

/**
 * 工艺管理Service业务层处理
 *
 * @author robin
 * @date 2022-03-21
 */
@Service
public class MesOrderJobServiceImpl implements IMesOrderJobService
{
    @Autowired
    private MesOrderJobMapper mesOrderJobMapper;

    /**
     * 查询工艺管理
     *
     * @param id 工艺管理主键
     * @return 工艺管理
     */
    @Override
    public MesOrderJob selectMesOrderJobById(Long id)
    {
        return mesOrderJobMapper.selectMesOrderJobById(id);
    }

    /**
     * 查询工艺管理列表
     *
     * @param mesOrderJob 工艺管理
     * @return 工艺管理
     */
    @Override
    public List<MesOrderJob> selectMesOrderJobList(MesOrderJob mesOrderJob)
    {
        if(mesOrderJob.getOrderCode()==null||mesOrderJob.getOrderCode().length()==0){
            mesOrderJob.setOrderCode("0");
        }
        return mesOrderJobMapper.selectMesOrderJobList(mesOrderJob);
    }

    /**
     * 新增工艺管理
     *
     * @param mesOrderJob 工艺管理
     * @return 结果
     */
    @Override
    public int insertMesOrderJob(MesOrderJob mesOrderJob)
    {
        mesOrderJob.setCreateTime(DateUtils.getNowDate());
        return mesOrderJobMapper.insertMesOrderJob(mesOrderJob);
    }

    /**
     * 修改工艺管理
     *
     * @param mesOrderJob 工艺管理
     * @return 结果
     */
    @Override
    public int updateMesOrderJob(MesOrderJob mesOrderJob)
    {
        mesOrderJob.setUpdateTime(DateUtils.getNowDate());
        return mesOrderJobMapper.updateMesOrderJob(mesOrderJob);
    }

    /**
     * 批量删除工艺管理
     *
     * @param ids 需要删除的工艺管理主键
     * @return 结果
     */
    @Override
    public int deleteMesOrderJobByIds(String ids)
    {
        return mesOrderJobMapper.deleteMesOrderJobByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除工艺管理信息
     *
     * @param id 工艺管理主键
     * @return 结果
     */
    @Override
    public int deleteMesOrderJobById(Long id)
    {
        return mesOrderJobMapper.deleteMesOrderJobById(id);
    }

}
