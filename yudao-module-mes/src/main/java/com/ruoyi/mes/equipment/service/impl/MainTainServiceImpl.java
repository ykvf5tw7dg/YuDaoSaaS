package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.equipment.domain.*;
import com.ruoyi.mes.equipment.mapper.AttachMapper;
import com.ruoyi.mes.equipment.mapper.AttachUseLogMapper;
import com.ruoyi.mes.equipment.mapper.MainTainMapper;
import com.ruoyi.mes.equipment.mapper.SpotcheckRepairReportMapper;
import com.ruoyi.mes.equipment.service.IMainTainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import static com.ruoyi.common.utils.ShiroUtils.getLoginName;

/**
 * 公告 服务层实现
 *
 * @author ruoyi
 * @date 2018-06-25
 */
@Service
@Transactional
public class MainTainServiceImpl implements IMainTainService
{
    @Autowired
    private MainTainMapper mainTainMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private AttachMapper attachMapper;
    @Autowired
    private AttachUseLogMapper attachUseLogMapper;
    @Autowired
    private SpotcheckRepairReportMapper spotcheckRepairReportMapper;
    /**
     * 查询公告信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    @Override
    public MainTain selectMainTainById(Long id)
    {
        return mainTainMapper.selectMainTainById(id);
    }

    /**
     * 查询公告列表
     *
     * @param mainTain 设备信息
     * @return 设备集合
     */
    @Override
    public List<MainTain> selectMainTainList(MainTain mainTain)
    {
        return mainTainMapper.selectMainTainList(mainTain);
    }

    /**
     * 新增公告
     *
     * @param mainTain 设备信息
     * @return 结果
     */
    @Override
    public int insertMainTain(MainTain mainTain)
    {
        String status="1";
        if("0".equals(mainTain.getStatus())) {
            status="4";
        }
        //更新设备状态
        jdbcTemplate.update("update mes_equipment set status='"+status+"' where equ_code='" + mainTain.getEquNameCode()+"'");
        if(StringUtils.isEmpty(mainTain.getCreateBy())) {
            mainTain.setCreateBy(ShiroUtils.getLoginName());
        }
        int row = mainTainMapper.insertMainTain(mainTain);
        if (row > 0){
            Long id = mainTain.getId();
            List<Fitting> fittingList = mainTain.getFittingsList();
            for (Fitting fitting : fittingList){
                fitting.setEquipmentMaintainId(id);
                fitting.setCreateBy(mainTain.getCreateBy());
                Attach attach = attachMapper.selectByPrimaryKey(fitting.getId().intValue());
                if (attach != null && fitting.getAmount() != null){
                    int num = attach.getAttachNumber() - fitting.getAmount();
                    if (num<0){
                        throw new ServiceException("备件数量不足");
                    }else {
                        attach.setAttachNumber(num);
                        attachMapper.updateByPrimaryKeySelective(attach);
                    }
                }else {
                    throw new ServiceException("所选备件不存在，请重新选择");
                }
            }
            if (!mainTain.getFittingsList().isEmpty()){
                for (Fitting fitting : mainTain.getFittingsList()) {
                    Attach attach = attachMapper.selectByPrimaryKey(fitting.getId().intValue());
                    AttachUseLog attachUseLog = new AttachUseLog();
                    if (attach != null){
                        attachUseLog.setAttachNumber(attach.getAttachNumber());
                        attachUseLog.setAttachId(attach.getId());
                    }
                    attachUseLog.setMaintainId(mainTain.getId().intValue());
                    SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
                    String format = sdf.format(new Date());
                    attachUseLog.setUseTime(format);
                    attachUseLog.setUseNumber(fitting.getAmount());
                    attachUseLog.setPicker(mainTain.getOperator());
                    attachUseLog.setUseType(0);
                    attachUseLog.setAttachName(fitting.getName());
                    int i = attachUseLogMapper.insertSelective(attachUseLog);
                    if (i<0){
                        throw new ServiceException("备件使用信息添加失败");
                    }
                }
            }
            if (fittingList.size() > 0){
                mainTainMapper.insertFittings(fittingList);
            }
            List<Stoppage> stoppageList = mainTain.getStoppagesList();
            for (Stoppage stoppage : stoppageList){
                stoppage.setEquipmentMaintainId(id);
                stoppage.setCreateBy(mainTain.getCreateBy());
            }
            if (stoppageList.size() > 0){
                mainTainMapper.insertStoppages(stoppageList);
            }
        }
        return row;
    }

    /**
     * 修改公告
     *
     * @param mainTain 设备信息
     * @return 结果
     */
    @Override
    public int updateMainTain(MainTain mainTain)
    {
        String status="1";
        if("0".equals(mainTain.getStatus())) {
            status="4";
        }
        //更新设备状态
        jdbcTemplate.update("update mes_equipment set status='"+status+"' where equ_code ='"+mainTain.getEquNameCode()+"'");
        jdbcTemplate.update("update mes_equipment_spotcheck_repair_report set status='"+1+"' where equ_code='" + mainTain.getEquNameCode()+"'");
        int row = mainTainMapper.updateMainTain(mainTain);
        String userName = getLoginName();
        if (row > 0){
            Long id = mainTain.getId();
            Date now = new Date();
            List<Fitting> fittingList = mainTain.getFittingsList();
            for (Fitting fitting : fittingList){
                fitting.setUpdateBy(userName);
                fitting.setUpdateTime(now);
            }
            if (fittingList.size() > 0){
                Date createTime = mainTainMapper.getFittingCreateTimeById(id);
                String createUserName = mainTainMapper.getFittingCreateUserNameById(id);
                if (StringUtils.isEmpty(createUserName)){
                    createUserName = userName;
                }
                if (createTime == null){
                    createTime = now;
                }
                for (Fitting fitting : fittingList){
                    fitting.setEquipmentMaintainId(id);
                    fitting.setCreateTime(createTime);
                    fitting.setCreateBy(createUserName);
                }
                mainTainMapper.deleteFittingsById(id);
                mainTainMapper.insertFittings(fittingList);
            }
            List<Stoppage> stoppageList = mainTain.getStoppagesList();
            for (Stoppage stoppage : stoppageList){
                stoppage.setUpdateBy(userName);
                stoppage.setUpdateTime(now);
            }
            if (stoppageList.size() > 0){
                Date createTime = mainTainMapper.getStoppageCreateTimeById(id);
                String createUserName = mainTainMapper.getStoppageCreateUserNameById(id);
                if (StringUtils.isEmpty(createUserName)){
                    createUserName = userName;
                }
                if (createTime == null){
                    createTime = now;
                }
                for (Stoppage stoppage : stoppageList){
                    stoppage.setEquipmentMaintainId(id);
                    stoppage.setCreateTime(createTime);
                    stoppage.setCreateBy(createUserName);
                }
                mainTainMapper.deleteStoppagesById(id);
                mainTainMapper.insertStoppages(stoppageList);
            }
        }
        return row;
    }

    /**
     * 删除公告对象
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteMainTainByIds(String ids)
    {
        return mainTainMapper.deleteMainTainByIds(Convert.toStrArray(ids));
    }

    @Override
    public List<Fitting> selectFittingList(MainTain mainTain){
        return mainTainMapper.selectFittingList(mainTain);
    }

    @Override
    public List<Stoppage> selectStoppageList(MainTain mainTain){
        return mainTainMapper.selectStoppageList(mainTain);
    }

    /**
     * 一键审批
     *
     * @param ids
     * @return
     */
    @Override
    public int updStatus(List<Integer> ids) {
        for (Integer id : ids) {
            MainTain mainTain = mainTainMapper.selectMainTainById(Long.valueOf(id));
            if (mainTain.getOperator()==null || mainTain.getOperator().isEmpty()){
                throw new ServiceException("请指定维修人");
            }
            if (mainTain.getIdentCode()!=null){
                SpotcheckRepairReport spotcheckRepairReportByUUID = spotcheckRepairReportMapper.getSpotcheckRepairReportByUUID(mainTain.getIdentCode());
                spotcheckRepairReportByUUID.setStatus("1");
                spotcheckRepairReportMapper.updateByPrimaryKeySelective(spotcheckRepairReportByUUID);
            }
        }
        return mainTainMapper.updStatus(ids);
    }

    /**
     * 查询已处理
     */
    @Override
    public List<MainTain> getMaintainListByStatus(MainTain mainTain) {
        return mainTainMapper.getMaintainListByStatus(mainTain);
    }

    /**
     * 完成确认
     *
     * @param id
     */
    @Override
    public int updOkStatus(int id) {
        MainTain mainTain = new MainTain();
        mainTain.setId((long) id);
        mainTain.setStatus("1");
        return mainTainMapper.updateMainTain(mainTain);
    }
}
