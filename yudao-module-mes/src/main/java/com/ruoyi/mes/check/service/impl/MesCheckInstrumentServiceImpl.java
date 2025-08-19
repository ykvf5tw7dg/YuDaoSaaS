package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesCheckInstrumentMapper;
import com.ruoyi.mes.check.domain.MesCheckInstrument;
import com.ruoyi.mes.check.service.IMesCheckInstrumentService;
import com.ruoyi.common.core.text.Convert;

/**
 * 检验仪器Service业务层处理
 * 
 * @author robin
 * @date 2022-12-09
 */
@Service
public class MesCheckInstrumentServiceImpl implements IMesCheckInstrumentService 
{
    @Autowired
    private MesCheckInstrumentMapper mesCheckInstrumentMapper;

    /**
     * 查询检验仪器
     * 
     * @param id 检验仪器主键
     * @return 检验仪器
     */
    @Override
    public MesCheckInstrument selectMesCheckInstrumentById(Long id)
    {
        return mesCheckInstrumentMapper.selectMesCheckInstrumentById(id);
    }

    /**
     * 查询检验仪器列表
     * 
     * @param mesCheckInstrument 检验仪器
     * @return 检验仪器
     */
    @Override
    public List<MesCheckInstrument> selectMesCheckInstrumentList(MesCheckInstrument mesCheckInstrument)
    {
        return mesCheckInstrumentMapper.selectMesCheckInstrumentList(mesCheckInstrument);
    }

    /**
     * 新增检验仪器
     * 
     * @param mesCheckInstrument 检验仪器
     * @return 结果
     */
    @Override
    public int insertMesCheckInstrument(MesCheckInstrument mesCheckInstrument)
    {
        mesCheckInstrument.setCreateBy(ShiroUtils.getLoginName());
        mesCheckInstrument.setCreateTime(DateUtils.getNowDate());
        return mesCheckInstrumentMapper.insertMesCheckInstrument(mesCheckInstrument);
    }

    /**
     * 修改检验仪器
     * 
     * @param mesCheckInstrument 检验仪器
     * @return 结果
     */
    @Override
    public int updateMesCheckInstrument(MesCheckInstrument mesCheckInstrument)
    {
        mesCheckInstrument.setUpdateBy(ShiroUtils.getLoginName());
        mesCheckInstrument.setUpdateTime(DateUtils.getNowDate());
        return mesCheckInstrumentMapper.updateMesCheckInstrument(mesCheckInstrument);
    }

    /**
     * 批量删除检验仪器
     * 
     * @param ids 需要删除的检验仪器主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckInstrumentByIds(String ids)
    {
        return mesCheckInstrumentMapper.deleteMesCheckInstrumentByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除检验仪器信息
     * 
     * @param id 检验仪器主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckInstrumentById(Long id)
    {
        return mesCheckInstrumentMapper.deleteMesCheckInstrumentById(id);
    }
}
