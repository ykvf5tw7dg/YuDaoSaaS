package com.ruoyi.mes.total.equCollect.service.impl;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.total.equCollect.domain.EquCollect;
import com.ruoyi.mes.total.equCollect.domain.reportEqu;
import com.ruoyi.mes.total.equCollect.service.EquCollectService;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EquCollectServiceImpl implements EquCollectService {

    @Resource
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<EquCollect> getProductionCountByMonth(EquCollect equCollect) {
        // 默认为当前月份
        LocalDate currentDate = LocalDate.now();
        String monthStr = subStringMonth(String.valueOf(currentDate));
        if (StringUtils.isNotEmpty(equCollect.getStartDate()) && StringUtils.isNotEmpty(equCollect.getEndDate())) {
            monthStr = subStringMonth(equCollect.getStartDate());
        } else if (StringUtils.isNotEmpty(equCollect.getMonth())) {
            monthStr = subStringMonth(String.valueOf(equCollect.getMonth()));
        }
        //  构建动态表名称
        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("SELECT EQUCODE as equCode, DATE(CREATETIME) AS CREATETIME ");

        if (equCollect.getIsDistinct().equals("true")) {
            sqlBuilder.append(",COUNT(DISTINCT emptyCode) AS PRODUCTCOUNT ");
        } else {
            sqlBuilder.append(",COUNT(*) AS PRODUCTCOUNT ");
        }

        sqlBuilder.append("FROM MES_RECEPT_IMAGE_").append(monthStr).append(" ");
        sqlBuilder.append("WHERE 1=1 ");

        if (StringUtils.isNotEmpty(equCollect.getStartDate()) && StringUtils.isNotEmpty(equCollect.getEndDate())) {
            sqlBuilder.append("AND DATE(CREATETIME) BETWEEN " + "'" + equCollect.getStartDate() + "'" + "AND" + "'" + equCollect.getEndDate() + "'");
        }

        if (!CollectionUtils.isEmpty(equCollect.getEquCodeList())) {
            sqlBuilder.append("AND EQUCODE IN (");
            sqlBuilder.append(equCollect.getEquCodeList().stream()
                    .map(code -> "'" + code + "'")
                    .collect(Collectors.joining(", ")));
            sqlBuilder.append(") ");
        }

        sqlBuilder.append("GROUP BY EQUCODE, DATE(CREATETIME) ")
                .append("ORDER BY DATE(CREATETIME) DESC, EQUCODE ASC ");

        List<EquCollect> equCollectList = new ArrayList<>();
        List<Map<String, Object>> maps = null;
        try {
            maps = jdbcTemplate.queryForList(sqlBuilder.toString());
        } catch (DataAccessException e) {
            throw new RuntimeException("当前月份未创建数据！");
        }
        for (Map<String, Object> map : maps) {
            EquCollect collect = new EquCollect();
            String equCode = (String) map.get("equCode");
            Date createTime = (Date) map.get("createTime");
            Long productCount = (Long) map.get("productCount");
            collect.setEquCode(equCode);
            collect.setCreateTime(createTime);
            collect.setProductCount(productCount);
            equCollectList.add(collect);
        }
        return equCollectList;
    }

    @Override
    public List<reportEqu> getReportEquCodeList() {
        String sql = "SELECT EQU_CODE AS equCode\n" +
                "FROM MES_REPORT_EQU\n" +
                "GROUP BY EQU_CODE\n" +
                "ORDER BY EQU_CODE ASC;";

        List<reportEqu> equCodeList = new ArrayList<>();
        List<Map<String, Object>> maps = null;
        try {
            maps = jdbcTemplate.queryForList(sql);
        } catch (DataAccessException e) {
            throw new RuntimeException("选择月份未创建数据！");
        }
        for (Map<String, Object> map : maps) {
            reportEqu reportEqu = new reportEqu();
            String equCode = (String) map.get("equCode");
            reportEqu.setEquCode(equCode);
            equCodeList.add(reportEqu);
        }
        return equCodeList;
    }

    private String subStringMonth(String month) {
        return month.substring(2, 4) + month.substring(5, 7);
    }
}
