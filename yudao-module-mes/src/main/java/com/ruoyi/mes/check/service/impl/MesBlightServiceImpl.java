package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesBlightMapper;
import com.ruoyi.mes.check.domain.MesBlight;
import com.ruoyi.mes.check.service.IMesBlightService;
import com.ruoyi.common.core.text.Convert;

/**
 * 不良影响Service业务层处理
 * 
 * @author robin
 * @date 2022-12-08
 */
@Service
public class MesBlightServiceImpl implements IMesBlightService 
{
    @Autowired
    private MesBlightMapper mesBlightMapper;

    /**
     * 查询不良影响
     * 
     * @param id 不良影响主键
     * @return 不良影响
     */
    @Override
    public MesBlight selectMesBlightById(Long id)
    {
        return mesBlightMapper.selectMesBlightById(id);
    }

    /**
     * 查询不良影响列表
     * 
     * @param mesBlight 不良影响
     * @return 不良影响
     */
    @Override
    public List<MesBlight> selectMesBlightList(MesBlight mesBlight)
    {
        return mesBlightMapper.selectMesBlightList(mesBlight);
    }

    /**
     * 新增不良影响
     * 
     * @param mesBlight 不良影响
     * @return 结果
     */
    @Override
    public int insertMesBlight(MesBlight mesBlight)
    {
        mesBlight.setCreateBy(ShiroUtils.getLoginName());
        mesBlight.setCreateTime(DateUtils.getNowDate());
        return mesBlightMapper.insertMesBlight(mesBlight);
    }

    /**
     * 修改不良影响
     * 
     * @param mesBlight 不良影响
     * @return 结果
     */
    @Override
    public int updateMesBlight(MesBlight mesBlight)
    {
        mesBlight.setUpdateBy(ShiroUtils.getLoginName());
        mesBlight.setUpdateTime(DateUtils.getNowDate());
        return mesBlightMapper.updateMesBlight(mesBlight);
    }

    /**
     * 批量删除不良影响
     * 
     * @param ids 需要删除的不良影响主键
     * @return 结果
     */
    @Override
    public int deleteMesBlightByIds(String ids)
    {
        return mesBlightMapper.deleteMesBlightByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除不良影响信息
     * 
     * @param id 不良影响主键
     * @return 结果
     */
    @Override
    public int deleteMesBlightById(Long id)
    {
        return mesBlightMapper.deleteMesBlightById(id);
    }
    /**
     * 查询信息
     *
     * @param code Code
     * @return 信息
     */
    @Override
    public MesBlight selectObjectByCode(String code)
    {
        return mesBlightMapper.selectObjectByCode(code);
    }
}
