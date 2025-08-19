package com.ruoyi.mes.craft.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.domain.CraftEqu;
import com.ruoyi.mes.craft.mapper.CraftEquMapper;
import com.ruoyi.mes.craft.mapper.CraftMapper;
import com.ruoyi.mes.craft.service.ICraftEquService;
import com.ruoyi.mes.craft.service.ICraftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 工艺管理Service业务层处理
 * 
 * @author robin
 * @date 2022-03-16
 */
@Service
public class CraftEquServiceImpl implements ICraftEquService
{
    @Autowired
    private CraftEquMapper craftEquMapper;

    /**
     * 查询工艺管理
     * 
     * @param id 工艺管理主键
     * @return 工艺管理
     */
    @Override
    public CraftEqu selectCraftById(Long id)
    {
        return craftEquMapper.selectCraftById(id);
    }

    /**
     * 查询工艺管理列表
     * 
     * @param craftEqu 工艺管理
     * @return 工艺管理
     */
    @Override
    public List<CraftEqu> selectCraftList(CraftEqu craftEqu)
    {
        return craftEquMapper.selectCraftList(craftEqu);
    }

    /**
     * 新增工艺管理
     * 
     * @param craftEqu 工艺管理
     * @return 结果
     */
    @Override
    public int insertCraft(CraftEqu craftEqu)
    {
        craftEqu.setCreateTime(DateUtils.getNowDate());
        return craftEquMapper.insertCraft(craftEqu);
    }

    /**
     * 修改工艺管理
     * 
     * @param craftEqu 工艺管理
     * @return 结果
     */
    @Override
    public int updateCraft(CraftEqu craftEqu)
    {
        craftEqu.setUpdateTime(DateUtils.getNowDate());
        return craftEquMapper.updateCraft(craftEqu);
    }

    /**
     * 批量删除工艺管理
     * 
     * @param ids 需要删除的工艺管理主键
     * @return 结果
     */
    @Override
    public int deleteCraftByIds(String ids)
    {
        return craftEquMapper.deleteCraftByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除工艺管理信息
     * 
     * @param id 工艺管理主键
     * @return 结果
     */
    @Override
    public int deleteCraftById(Long id)
    {
        return craftEquMapper.deleteCraftById(id);
    }



    @Override
    public int deleteCraftByCode(String processCode)
    {
        return craftEquMapper.deleteCraftByCode(processCode);
    }

}
