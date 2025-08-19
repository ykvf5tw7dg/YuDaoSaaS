package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesCheckStandardMapper;
import com.ruoyi.mes.check.domain.MesCheckStandard;
import com.ruoyi.mes.check.service.IMesCheckStandardService;
import com.ruoyi.common.core.text.Convert;

/**
 * 检验标准Service业务层处理
 * 
 * @author robin
 * @date 2022-12-09
 */
@Service
public class MesCheckStandardServiceImpl implements IMesCheckStandardService 
{
    @Autowired
    private MesCheckStandardMapper mesCheckStandardMapper;

    /**
     * 查询检验标准
     * 
     * @param id 检验标准主键
     * @return 检验标准
     */
    @Override
    public MesCheckStandard selectMesCheckStandardById(Long id)
    {
        return mesCheckStandardMapper.selectMesCheckStandardById(id);
    }

    /**
     * 查询检验标准列表
     * 
     * @param mesCheckStandard 检验标准
     * @return 检验标准
     */
    @Override
    public List<MesCheckStandard> selectMesCheckStandardList(MesCheckStandard mesCheckStandard)
    {
        return mesCheckStandardMapper.selectMesCheckStandardList(mesCheckStandard);
    }

    /**
     * 新增检验标准
     * 
     * @param mesCheckStandard 检验标准
     * @return 结果
     */
    @Override
    public int insertMesCheckStandard(MesCheckStandard mesCheckStandard)
    {
        mesCheckStandard.setCreateBy(ShiroUtils.getLoginName());
        mesCheckStandard.setCreateTime(DateUtils.getNowDate());
        return mesCheckStandardMapper.insertMesCheckStandard(mesCheckStandard);
    }

    /**
     * 修改检验标准
     * 
     * @param mesCheckStandard 检验标准
     * @return 结果
     */
    @Override
    public int updateMesCheckStandard(MesCheckStandard mesCheckStandard)
    {
        mesCheckStandard.setUpdateBy(ShiroUtils.getLoginName());
        mesCheckStandard.setUpdateTime(DateUtils.getNowDate());
        return mesCheckStandardMapper.updateMesCheckStandard(mesCheckStandard);
    }

    /**
     * 批量删除检验标准
     * 
     * @param ids 需要删除的检验标准主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckStandardByIds(String ids)
    {
        return mesCheckStandardMapper.deleteMesCheckStandardByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除检验标准信息
     * 
     * @param id 检验标准主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckStandardById(Long id)
    {
        return mesCheckStandardMapper.deleteMesCheckStandardById(id);
    }
}
