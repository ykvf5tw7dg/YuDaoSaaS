package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.equipment.domain.Repair;
import com.ruoyi.mes.equipment.mapper.RepairMapper;
import com.ruoyi.mes.equipment.service.IRepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公告 服务层实现
 *
 * @author ruoyi
 * @date 2018-06-25
 */
@Service
public class RepairServiceImpl implements IRepairService
{
    @Autowired
    private RepairMapper repairMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 查询公告信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    @Override
    public Repair selectRepairById(Long id)
    {
        return repairMapper.selectRepairById(id);
    }

    /**
     * 查询公告列表
     *
     * @param repair 设备信息
     * @return 设备集合
     */
    @Override
    public List<Repair> selectRepairList(Repair repair)
    {
        return repairMapper.selectRepairList(repair);
    }

    /**
     * 新增公告
     *
     * @param repair 设备信息
     * @return 结果
     */
    @Override
    public int insertRepair(Repair repair)
    {
        String status="1";
        if("0".equals(repair.getStatus())) {
            status="3";
        }
        //更新设备状态
        jdbcTemplate.update("update mes_equipment set status='"+status+"' where equ_code=" + "'"+repair.getEquNameCode()+"'");
        return repairMapper.insertRepair(repair);
    }

    /**
     * 修改公告
     *
     * @param repair 设备信息
     * @return 结果
     */
    @Override
    public int updateRepair(Repair repair)
    {
        String status="1";
        if("0".equals(repair.getStatus())) {
            status="3";
        }
        //更新设备状态
        jdbcTemplate.update("update mes_equipment set status='"+status+"' where equ_code=" + "'"+repair.getEquNameCode()+"'");
        return repairMapper.updateRepair(repair);
    }

    /**
     * 删除公告对象
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteRepairByIds(String ids)
    {
        return repairMapper.deleteRepairByIds(Convert.toStrArray(ids));
    }
}
