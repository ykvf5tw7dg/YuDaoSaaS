package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesCheckCraftMapper;
import com.ruoyi.mes.check.domain.MesCheckCraft;
import com.ruoyi.mes.check.service.IMesCheckCraftService;
import com.ruoyi.common.core.text.Convert;

/**
 * 工序巡检Service业务层处理
 * 
 * @author robin
 * @date 2022-12-23
 */
@Service
public class MesCheckCraftServiceImpl implements IMesCheckCraftService 
{
    @Autowired
    private MesCheckCraftMapper mesCheckCraftMapper;

    /**
     * 查询工序巡检
     * 
     * @param id 工序巡检主键
     * @return 工序巡检
     */
    @Override
    public MesCheckCraft selectMesCheckCraftById(Long id)
    {
        return mesCheckCraftMapper.selectMesCheckCraftById(id);
    }

    /**
     * 查询工序巡检列表
     * 
     * @param mesCheckCraft 工序巡检
     * @return 工序巡检
     */
    @Override
    public List<MesCheckCraft> selectMesCheckCraftList(MesCheckCraft mesCheckCraft)
    {
        return mesCheckCraftMapper.selectMesCheckCraftList(mesCheckCraft);
    }

    /**
     * 新增工序巡检
     * 
     * @param mesCheckCraft 工序巡检
     * @return 结果
     */
    @Override
    public int insertMesCheckCraft(MesCheckCraft mesCheckCraft)
    {









        mesCheckCraft.setCreateBy(ShiroUtils.getLoginName());

        mesCheckCraft.setCreateTime(DateUtils.getNowDate());




        return mesCheckCraftMapper.insertMesCheckCraft(mesCheckCraft);
    }

    /**
     * 修改工序巡检
     * 
     * @param mesCheckCraft 工序巡检
     * @return 结果
     */
    @Override
    public int updateMesCheckCraft(MesCheckCraft mesCheckCraft)
    {
        mesCheckCraft.setUpdateBy(ShiroUtils.getLoginName());
        mesCheckCraft.setUpdateTime(DateUtils.getNowDate());
        return mesCheckCraftMapper.updateMesCheckCraft(mesCheckCraft);
    }

    /**
     * 批量删除工序巡检
     * 
     * @param ids 需要删除的工序巡检主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckCraftByIds(String ids)
    {
        return mesCheckCraftMapper.deleteMesCheckCraftByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除工序巡检信息
     * 
     * @param id 工序巡检主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckCraftById(Long id)
    {
        return mesCheckCraftMapper.deleteMesCheckCraftById(id);
    }
}
