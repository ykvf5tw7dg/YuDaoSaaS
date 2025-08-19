package com.ruoyi.mes.equipment.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.mes.equipment.domain.MainTain;
import com.ruoyi.mes.equipment.domain.SpotcheckRepairReport;
import com.ruoyi.mes.equipment.mapper.MainTainMapper;
import com.ruoyi.mes.equipment.mapper.SpotcheckRepairReportMapper;
import com.ruoyi.mes.equipment.service.SpotcheckRepairReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Formatter;
import java.util.List;
import java.util.Random;

@Service
@Slf4j
@Transactional
public class SpotcheckRepairReportServiceImpl implements SpotcheckRepairReportService {
    @Autowired
    private SpotcheckRepairReportMapper spotcheckRepairReportMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private MainTainMapper mainTainMapper;

    @Override
    public int deleteByPrimaryKey(String  id) {
        String[] strArray = Convert.toStrArray(id);
        int i = 0;
        for (String s : strArray) {
            SpotcheckRepairReport spotcheckRepairReport = spotcheckRepairReportMapper.selectByPrimaryKey(Long.parseLong(s));
            String identCode = spotcheckRepairReport.getIdentCode();
            if (identCode!=null){
                MainTain mainTain = mainTainMapper.selectMaintainUUID(identCode);
                if (mainTain == null){
                    spotcheckRepairReportMapper.deleteByPrimaryKey(Integer.parseInt(s));
                    i++;
                }else {
                    i = 0;
                    throw new ServiceException("请先删除维修台账的信息");
                }
            }else {
                int i1 = Integer.parseInt(s);
                spotcheckRepairReportMapper.deleteByPrimaryKey(i1);
                i++;
            }
        }
        return i;
    }

    @Override
    public int insertSelective(SpotcheckRepairReport record) {
        String uuid = IdUtil.getSnowflakeNextIdStr();
        record.setIdentCode(uuid);
        record.setStatus("0");
        int i = spotcheckRepairReportMapper.insertSelective(record);
        if (i>0){
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String format = sdf.format(record.getCreateTime());
            /*生成维修单号*/
            SimpleDateFormat sdf1 = new SimpleDateFormat("yyMMdd-HHmmss");
            String timeUUID = sdf1.format(record.getCreateTime());
            Random random = new Random();
            int a = random.nextInt(90)+10;
            timeUUID = timeUUID + - + a;
            String sql = "INSERT into `mes_equipment_maintain` " +
                    "(equ_name,stoppage_phenomena,work_date,equ_name_code,trouble_location,contact,status,ident_code,approval_status,maintain_code) " +
                    "VALUES " +
                    "('"+record.getEquName()+"','"+record.getFaultCause()+"','"+format+"','" +
                    ""+record.getEquCode()+"','"+record.getWorkStation()+"','"+record.getSpotcheckMan()+"',0,'"+uuid+"',0,'"+timeUUID+"')";
            jdbcTemplate.update(sql);
        }
        return i;
    }

    @Override
    public SpotcheckRepairReport selectByPrimaryKey(Long id) {
        return spotcheckRepairReportMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(SpotcheckRepairReport record) {
        return spotcheckRepairReportMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public List<SpotcheckRepairReport> selectSpotcheckRepairReportList(SpotcheckRepairReport spotcheckRepairReport) {
        return spotcheckRepairReportMapper.selectSpotcheckRepairReportList(spotcheckRepairReport);
    }

    @Override
    public SpotcheckRepairReport getSpotcheckRepairReportByUUID(String uuid) {
        return spotcheckRepairReportMapper.getSpotcheckRepairReportByUUID(uuid);
    }


}
