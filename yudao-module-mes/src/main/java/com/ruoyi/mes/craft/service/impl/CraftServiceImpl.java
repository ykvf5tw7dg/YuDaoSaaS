package com.ruoyi.mes.craft.service.impl;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.craft.domain.CraftMaterial;
import com.ruoyi.mes.order.domain.MesOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.craft.mapper.CraftMapper;
import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.service.ICraftService;
import com.ruoyi.common.core.text.Convert;

/**
 * 工艺管理Service业务层处理
 * 
 * @author robin
 * @date 2022-03-16
 */
@Service
public class CraftServiceImpl implements ICraftService 
{
    @Autowired
    private CraftMapper craftMapper;

    /**
     * 查询工艺管理
     * 
     * @param id 工艺管理主键
     * @return 工艺管理
     */
    @Override
    public Craft selectCraftById(Long id)
    {
        return craftMapper.selectCraftById(id);
    }

    /**
     * 查询工艺管理列表
     * 
     * @param craft 工艺管理
     * @return 工艺管理
     */
    @Override
    public List<Craft> selectCraftList(Craft craft)
    {
        return craftMapper.selectCraftList(craft);
    }

    /**
     * 新增工艺管理
     * 
     * @param craft 工艺管理
     * @return 结果
     */
    @Override
    public int insertCraft(Craft craft)
    {
        craft.setCreateTime(DateUtils.getNowDate());
        return craftMapper.insertCraft(craft);
    }

    /**
     * 修改工艺管理
     * 
     * @param craft 工艺管理
     * @return 结果
     */
    @Override
    public int updateCraft(Craft craft)
    {
        craft.setUpdateTime(DateUtils.getNowDate());
        return craftMapper.updateCraft(craft);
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
        return craftMapper.deleteCraftByIds(Convert.toStrArray(ids));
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
        return craftMapper.deleteCraftById(id);
    }

    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    @Override
    public String importData(List<Craft> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Craft user : userList)
        {
            try
            {
                user.setCheckModelCode(DictUtils.getDictValue("mes_craft_model",user.getCheckModel()));
                user.setJobTypeCode(DictUtils.getDictValue("mes_craft_job",user.getJobType()));
                user.setOutsource(0);
                user.setCreateBy(operName);
                this.insertCraft(user);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据 " + user.getCraft() + " 导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据 " + user.getCraft() + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }



    @Override
    public int bindingMaterial(Craft craft) {
        int row = craftMapper.updateCraft(craft);
        if (row > 0){
            List<CraftMaterial> list = craft.getList();
            for (CraftMaterial c : list){
                c.setCraftId(craft.getId());
                //c.setCreateBy(craft.getCreateBy());
            }
            craftMapper.deleteFittingsById(craft.getId());
            if (list.size() > 0){
                craftMapper.insertFittings(list);
            }
        }
        return row;
    }



    @Override
    public List<CraftMaterial> selectCraftMaterial(Long craftId) {
        return craftMapper.selectCraftMaterial(craftId);
    }


}
