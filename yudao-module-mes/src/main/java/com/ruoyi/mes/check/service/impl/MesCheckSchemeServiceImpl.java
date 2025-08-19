package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesCheckSchemeMapper;
import com.ruoyi.mes.check.domain.MesCheckScheme;
import com.ruoyi.mes.check.service.IMesCheckSchemeService;
import com.ruoyi.common.core.text.Convert;

/**
 * 校验方案Service业务层处理
 * 
 * @author robin
 * @date 2022-12-09
 */
@Service
public class MesCheckSchemeServiceImpl implements IMesCheckSchemeService 
{
    @Autowired
    private MesCheckSchemeMapper mesCheckSchemeMapper;

    /**
     * 查询校验方案
     * 
     * @param id 校验方案主键
     * @return 校验方案
     */
    @Override
    public MesCheckScheme selectMesCheckSchemeById(Long id)
    {
        return mesCheckSchemeMapper.selectMesCheckSchemeById(id);
    }

    /**
     * 查询校验方案列表
     * 
     * @param mesCheckScheme 校验方案
     * @return 校验方案
     */
    @Override
    public List<MesCheckScheme> selectMesCheckSchemeList(MesCheckScheme mesCheckScheme)
    {
        return mesCheckSchemeMapper.selectMesCheckSchemeList(mesCheckScheme);
    }

    /**
     * 新增校验方案
     * 
     * @param mesCheckScheme 校验方案
     * @return 结果
     */
    @Override
    public int insertMesCheckScheme(MesCheckScheme mesCheckScheme)
    {
        mesCheckScheme.setCreateBy(ShiroUtils.getLoginName());
        mesCheckScheme.setCreateTime(DateUtils.getNowDate());
        return mesCheckSchemeMapper.insertMesCheckScheme(mesCheckScheme);
    }

    /**
     * 修改校验方案
     * 
     * @param mesCheckScheme 校验方案
     * @return 结果
     */
    @Override
    public int updateMesCheckScheme(MesCheckScheme mesCheckScheme)
    {
        mesCheckScheme.setUpdateBy(ShiroUtils.getLoginName());
        mesCheckScheme.setUpdateTime(DateUtils.getNowDate());
        return mesCheckSchemeMapper.updateMesCheckScheme(mesCheckScheme);
    }

    /**
     * 批量删除校验方案
     * 
     * @param ids 需要删除的校验方案主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckSchemeByIds(String ids)
    {
        return mesCheckSchemeMapper.deleteMesCheckSchemeByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除校验方案信息
     * 
     * @param id 校验方案主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckSchemeById(Long id)
    {
        return mesCheckSchemeMapper.deleteMesCheckSchemeById(id);
    }
}
