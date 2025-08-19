package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesDefectMapper;
import com.ruoyi.mes.check.domain.MesDefect;
import com.ruoyi.mes.check.service.IMesDefectService;
import com.ruoyi.common.core.text.Convert;

/**
 * 缺陷类型Service业务层处理
 * 
 * @author robin
 * @date 2022-12-08
 */
@Service
public class MesDefectServiceImpl implements IMesDefectService 
{
    @Autowired
    private MesDefectMapper mesDefectMapper;

    /**
     * 查询缺陷类型
     * 
     * @param id 缺陷类型主键
     * @return 缺陷类型
     */
    @Override
    public MesDefect selectMesDefectById(Long id)
    {
        return mesDefectMapper.selectMesDefectById(id);
    }

    /**
     * 查询缺陷类型列表
     * 
     * @param mesDefect 缺陷类型
     * @return 缺陷类型
     */
    @Override
    public List<MesDefect> selectMesDefectList(MesDefect mesDefect)
    {
        return mesDefectMapper.selectMesDefectList(mesDefect);
    }

    /**
     * 新增缺陷类型
     * 
     * @param mesDefect 缺陷类型
     * @return 结果
     */
    @Override
    public int insertMesDefect(MesDefect mesDefect)
    {
        mesDefect.setCreateBy(ShiroUtils.getLoginName());
        mesDefect.setCreateTime(DateUtils.getNowDate());
        return mesDefectMapper.insertMesDefect(mesDefect);
    }

    /**
     * 修改缺陷类型
     * 
     * @param mesDefect 缺陷类型
     * @return 结果
     */
    @Override
    public int updateMesDefect(MesDefect mesDefect)
    {
        mesDefect.setUpdateBy(ShiroUtils.getLoginName());
        mesDefect.setUpdateTime(DateUtils.getNowDate());
        return mesDefectMapper.updateMesDefect(mesDefect);
    }

    /**
     * 批量删除缺陷类型
     * 
     * @param ids 需要删除的缺陷类型主键
     * @return 结果
     */
    @Override
    public int deleteMesDefectByIds(String ids)
    {
        return mesDefectMapper.deleteMesDefectByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除缺陷类型信息
     * 
     * @param id 缺陷类型主键
     * @return 结果
     */
    @Override
    public int deleteMesDefectById(Long id)
    {
        return mesDefectMapper.deleteMesDefectById(id);
    }


    /**
     * 查询信息
     *
     * @param code Code
     * @return 信息
     */
    @Override
    public MesDefect selectObjectByCode(String code)
    {
        return mesDefectMapper.selectObjectByCode(code);
    }
}
