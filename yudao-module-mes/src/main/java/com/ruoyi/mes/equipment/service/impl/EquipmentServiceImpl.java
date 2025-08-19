package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.equipment.mapper.EquipmentMapper;
import com.ruoyi.mes.equipment.service.IEquipmentService;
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
public class EquipmentServiceImpl implements IEquipmentService
{
    @Autowired
    private EquipmentMapper equipmentMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;
    /**
     * 查询公告信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    @Override
    public Equipment selectEquipmentById(Long id)
    {
        return equipmentMapper.selectEquipmentById(id);
    }
    /**
     * 查询公告信息
     *
     * @param code 设备Code
     * @return 设备信息
     */
    @Override
    public Equipment selectEquipmentByCode(String code)
    {
        return equipmentMapper.selectEquipmentByCode(code);
    }

    /**
     * 查询公告列表
     *
     * @param equipment 设备信息
     * @return 设备集合
     */
    @Override
    public List<Equipment> selectEquipmentList(Equipment equipment)
    {
        return equipmentMapper.selectEquipmentList(equipment);
    }

    /**
     * 新增公告
     *
     * @param equipment 设备信息
     * @return 结果
     */
    @Override
    public int insertEquipment(Equipment equipment)
    {
        return equipmentMapper.insertEquipment(equipment);
    }

    /**
     * 修改公告
     *
     * @param equipment 设备信息
     * @return 结果
     */
    @Override
    public int updateEquipment(Equipment equipment)
    {
        return equipmentMapper.updateEquipment(equipment);
    }

    /**
     * 删除公告对象
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteEquipmentByIds(String ids)
    {
        return equipmentMapper.deleteEquipmentByIds(Convert.toStrArray(ids));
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
    public String importData(List<Equipment> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Equipment user : userList)
        {
            try
            {
                user.setEquTypeCode(DictUtils.getDictValue("mes_equipment_type", user.getEquType()));
                if (StringUtils.isNotEmpty(user.getSupplier())) {
                    List<Map<String, Object>> mapList = jdbcTemplate.queryForList("select id from mes_supplier where short_name='" + user.getSupplier() + "'");
                    if(mapList.size()>0){
                        user.setSupplierCode(mapList.get(0).get("id").toString());
                    }
                }
                user.setCreateBy(operName);
                user.setStatus("0");
                this.insertEquipment(user);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据 " + user.getEquName() + " 导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据 " + user.getEquName() + " 导入失败：";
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
    public List<Equipment> listEquName() {
        return equipmentMapper.listEquName();
    }
}
