package com.ruoyi.mes.report.service.impl;

import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.report.domain.dto.JinYueDTO;
import com.ruoyi.mes.report.domain.dto.JinYueFourDTO;
import com.ruoyi.mes.report.domain.dto.JinYueLogDTO;
import com.ruoyi.mes.report.domain.po.JInYueErr;
import com.ruoyi.mes.report.mapper.JinYueMapper;
import com.ruoyi.mes.report.service.JinYueService;
import com.ruoyi.mes.report.util.ReportUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Created by FanXY on 2024/9/12
 */
@Service
@RequiredArgsConstructor
@Transactional
public class JinYueServiceImpl implements JinYueService {


    private final JinYueMapper jinYueMapper;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<JinYueDTO> listJinYue(JinYueDTO jinYueDTO) {
        return jinYueMapper.listJinYue(jinYueDTO);
    }

    @Override
    public List<JinYueDTO> listJinYueDESC(JinYueDTO jinYueDTO) {
        return jinYueMapper.listJinYueDESC(jinYueDTO);
    }

    @Override
    public JinYueDTO getJinYue(Long id, String tableName) {
        return jinYueMapper.getJinYue(id, tableName);
    }

    @Override
    public int updateJinYue(JinYueDTO jinYueDTO) {
        return jinYueMapper.updateJinYue(jinYueDTO);
    }

    @Override
    public int deleteJinYue(Long id,String tableName) {
        return jinYueMapper.deleteJinYue(id,tableName);
    }

    @Override
    public JinYueDTO getJinYueByCode(JinYueDTO jinYueDTO) {
        return jinYueMapper.getJinYueByCode(jinYueDTO);
    }

    @Override
    public int addJinYue(JinYueDTO jinYueDTO) {
        return jinYueMapper.addJinYue(jinYueDTO);
    }

    @Override
    public List<JinYueDTO> getRepeatList(String emptyCode) {
        String time = DateUtils.getDate();
        String start = "2409";
        List<JinYueDTO> list = new ArrayList<>();
        String end = time.substring(2, 4)+time.substring(5, 7);
        // 解析起始和结束YearMonth（数值格式）
        int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
        int startMonth = Integer.parseInt(start.substring(2));
        YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

        int endYear = Integer.parseInt(end.substring(0, 2)) + 2000;
        int endMonth = Integer.parseInt(end.substring(2));
        YearMonth endYearMonth = YearMonth.of(endYear, endMonth);

        // 确保结束月份是包含的（因为isAfter不包括结束月份本身）
        // 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)
        YearMonth currentMonth = startYearMonth;
        while (!currentMonth.isAfter(endYearMonth)) {
            // 格式化输出为yyMM
            String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
            String queryTable = "mes_recept_image_" + formattedMonth;
            if (existsTable(queryTable)) {
                List<JinYueDTO> mapList = jdbcTemplate
                        .query("select id , equCode, emptyCode, barCode, qrCode, valveCode, sendObject, createTime from " + queryTable + " where emptyCode = ?", new Object[]{emptyCode}, new BeanPropertyRowMapper<>(JinYueDTO.class));
                if (mapList != null && mapList.size() > 0) {
                    list.addAll(mapList);
                }
            }
            currentMonth = currentMonth.plusMonths(1);
        }
        ReportUtil.convertEquCode(list);
        return list;
    }

    @Override
    public List<JinYueFourDTO> listJinYueByEquCode(JinYueFourDTO jinYueFourDTO) {
        return jinYueMapper.listJinYueByEquCode(jinYueFourDTO);
    }

    public boolean existsTable(String tableName) {
        boolean tableExists = Boolean.TRUE.equals(jdbcTemplate.execute((ConnectionCallback<Boolean>) connection -> {
            DatabaseMetaData metaData = connection.getMetaData();
            try (ResultSet resultSet = metaData.getTables(null, null, tableName, null)) {
                return resultSet.next();
            }
        }));
        return tableExists;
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
    public String importData(List<JinYueDTO> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        String sql = "insert into mes_recept_log (old_data,new_data,update_by,update_time,title) values (?,?,?,?,?)";
        for (JinYueDTO user : userList)
        {
            try
            {
                user.setCreateBy(operName);
                user.setSendObject(ReportUtil.sendObj(user.getQrCode()));
                JinYueDTO jinYueByCode = this.getJinYueByCode(user);
                if (jinYueByCode != null){
                    user.setId(jinYueByCode.getId());
                    this.updateJinYue(user);
                    successNum++;
                    Object[] args = new Object[]{
                            JSON.toJSONString(jinYueByCode),
                            JSON.toJSONString(user),
                            "修改数据导入",
                            DateUtil.now(),
                            "修改"
                    };
                    jdbcTemplate.update(sql,args);
                }else {
                    this.addJinYue(user);
                    successNum++;
                    Object[] args = new Object[]{
                            "",
                            JSON.toJSONString(user),
                            "修改数据导入",
                            DateUtil.now(),
                            "新增"
                    };
                    jdbcTemplate.update(sql,args);
                }
                successMsg.append("<br/>" + successNum + "、数据 " +  user.getProductNumber() + " 导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据 " + user.getProductNumber() + " 导入失败：";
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
    public List<JinYueLogDTO> listJinYueLog(JinYueLogDTO jinYueLogDTO) {
        return jinYueMapper.listJinYueLog(jinYueLogDTO);
    }

    @Override
    public List<JInYueErr> listJinYueErr(JInYueErr jInYueErr) {
        return jinYueMapper.listJInYueErr(jInYueErr);
    }

    @Override
    public List<JinYueDTO> repeat(String tableName) {
        return jinYueMapper.repeat(tableName);
    }

    @Override
    public List<JinYueDTO> listJinYueNextMonth(List<JinYueDTO> list) {
        return jinYueMapper.listJinYueNextMonth(list);
    }

}
