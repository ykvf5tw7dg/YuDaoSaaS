package com.ruoyi.mes.bom.service.impl;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.equipment.domain.Equipment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.bom.mapper.MesBomMapper;
import com.ruoyi.mes.bom.domain.MesBom;
import com.ruoyi.mes.bom.service.IMesBomService;
import com.ruoyi.common.core.text.Convert;

/**
 * BOM清单Service业务层处理
 *
 * @author robin
 * @date 2022-12-07
 */
@Service
public class MesBomServiceImpl implements IMesBomService
{
    @Autowired
    private MesBomMapper mesBomMapper;

    /**
     * 查询BOM清单
     *
     * @param id BOM清单主键
     * @return BOM清单
     */
    @Override
    public MesBom selectMesBomById(Long id)
    {
        return mesBomMapper.selectMesBomById(id);
    }

    /**
     * 查询BOM清单列表
     *
     * @param mesBom BOM清单
     * @return BOM清单
     */
    @Override
    public List<MesBom> selectMesBomList(MesBom mesBom)
    {
        return mesBomMapper.selectMesBomList(mesBom);
    }

    /**
     * 新增BOM清单
     *
     * @param mesBom BOM清单
     * @return 结果
     */
    @Override
    public int insertMesBom(MesBom mesBom)
    {
        mesBom.setCreateBy(ShiroUtils.getLoginName());
        mesBom.setCreateTime(DateUtils.getNowDate());
        return mesBomMapper.insertMesBom(mesBom);
    }

    /**
     * 修改BOM清单
     *
     * @param mesBom BOM清单
     * @return 结果
     */
    @Override
    public int updateMesBom(MesBom mesBom)
    {
        mesBom.setUpdateBy(ShiroUtils.getLoginName());
        mesBom.setUpdateTime(DateUtils.getNowDate());
        return mesBomMapper.updateMesBom(mesBom);
    }

    /**
     * 批量删除BOM清单
     *
     * @param ids 需要删除的BOM清单主键
     * @return 结果
     */
    @Override
    public int deleteMesBomByIds(String ids)
    {
        return mesBomMapper.deleteMesBomByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除BOM清单信息
     *
     * @param id BOM清单主键
     * @return 结果
     */
    @Override
    public int deleteMesBomById(Long id)
    {
        return mesBomMapper.deleteMesBomById(id);
    }
    /**
     * 查询信息
     *
     * @param code Code
     * @return 信息
     */
    @Override
    public MesBom selectObjectByCode(String code)
    {
        return mesBomMapper.selectObjectByCode(code);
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
    public String importData(List<MesBom> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (MesBom user : userList)
        {
            try
            {
                user.setCreateBy(operName);
                this.insertMesBom(user);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据导入失败：";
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


}
