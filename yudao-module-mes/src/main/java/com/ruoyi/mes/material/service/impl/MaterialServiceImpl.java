package com.ruoyi.mes.material.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.material.service.IMaterialService;
import com.ruoyi.mes.material.domain.Material;
import com.ruoyi.mes.material.mapper.MaterialMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 公告 服务层实现
 *
 * @author ruoyi
 * @date 2018-06-25
 */
@Service
public class MaterialServiceImpl implements IMaterialService
{
    @Autowired
    private MaterialMapper materialMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 查询公告信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    @Override
    public Material selectMaterialById(Long id)
    {
        return materialMapper.selectMaterialById(id);
    }

    /**
     * 查询公告列表
     *
     * @param material 设备信息
     * @return 设备集合
     */
    @Override
    public List<Material> selectMaterialList(Material material)
    {
        return materialMapper.selectMaterialList(material);
    }

    @Override
    public List<Material> selectMaterialListWithBatchAndSupplier(Material material) {
        return materialMapper.selectMaterialListWithBatchAndSupplier(material);
    }

    @Override
    public List<Material> selectGroupNameList(){
        return materialMapper.selectGroupNameList();
    };

    /**
     * 新增公告
     *
     * @param material 设备信息
     * @return 结果
     */
    @Override
    public int insertMaterial(Material material)
    {
        return materialMapper.insertMaterial(material);
    }

    /**
     * 修改公告
     *
     * @param material 设备信息
     * @return 结果
     */
    @Override
    public int updateMaterial(Material material)
    {
        return materialMapper.updateMaterial(material);
    }

    /**
     * 删除公告对象
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteMaterialByIds(String ids)
    {
        return materialMapper.deleteMaterialByIds(Convert.toStrArray(ids));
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
    public String importData(List<Material> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Material user : userList)
        {

            try
            {
                user.setGroupNameCode(DictUtils.getDictValue("mes_material_group",user.getGroupName()));
                user.setMaterialTypeCode(DictUtils.getDictValue("mes_material_type",user.getMaterialType()));
                if (StringUtils.isNotEmpty(user.getUnitName())) {
                    List<Map<String, Object>> mapList = jdbcTemplate.queryForList("select id from mes_unitname where unit_name='" + user.getUnitName() + "'");
                    if(mapList.size()>0){
                        user.setUnitNameCode(mapList.get(0).get("id").toString());
                    }
                }
                user.setCreateBy(operName);
                this.insertMaterial(user);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据 " + user.getMaterialName() + " 导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据 " + user.getMaterialName() + " 导入失败：";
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
    public List<Material> getHaoyueIds(Material material)
    {
        return materialMapper.getHaoyueIds(material);
    }
}
