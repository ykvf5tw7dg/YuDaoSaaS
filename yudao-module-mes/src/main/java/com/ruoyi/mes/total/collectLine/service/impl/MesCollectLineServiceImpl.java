package com.ruoyi.mes.total.collectLine.service.impl;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.total.collectLine.domain.MesCollectLine;
import com.ruoyi.mes.total.collectLine.service.MesCollectLineService;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class MesCollectLineServiceImpl implements MesCollectLineService {

    @Resource
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<MesCollectLine> getProductionCountLineByMonth(String month) {
        // 默认为当前月份
        LocalDate currentDate = LocalDate.now();
        String monthStr = subStringMonth(String.valueOf(currentDate));
        // 前端日期选择的样式是“2024-10”，这边需要转换为“2410”,来找对应的数据库
        if (StringUtils.isNotEmpty(month)) {
            monthStr = subStringMonth(month);
        }
        String sql = "SELECT DATE(UPDATETIME)  AS UPDATETIME,\n" +
                "       MESCODEGROUP,\n" +
                "       COUNT(*) AS TOTALCOUNT\n" +
                "FROM (SELECT UPDATE_TIME AS UPDATETIME,\n" +
                "             CASE\n" +
                "                 WHEN MES_CODE IN (1, 2, 3, 4) THEN 'FIRSTLINE'\n" +
                "                 WHEN MES_CODE IN (5, 6, 7, 8, 9, 10) THEN 'SECONDLINE'\n" +
                "                 WHEN MES_CODE IN (11, 12, 13, 14, 15, 16) THEN 'THIRDLINE'\n" +
                "                 ELSE MES_CODE\n" +
                "                 END     AS MESCODEGROUP\n" +
                "      FROM MES_COLLECT_BASE_" + monthStr + ") AS SUBQUERY\n" +
                "GROUP BY MESCODEGROUP, DATE(UPDATETIME)\n" +
                "ORDER BY DATE(UPDATETIME) DESC,\n" +
                "         MESCODEGROUP ASC";

        List<MesCollectLine> mesCollectLineList = new ArrayList<>();
        List<Map<String, Object>> maps = null;
        try {
            maps = jdbcTemplate.queryForList(sql);
        } catch (DataAccessException e) {
            throw new RuntimeException("选择月份未创建数据！");
        }
        for (Map<String, Object> map : maps) {
            MesCollectLine mesCollectLine = new MesCollectLine();
            mesCollectLine.setUpdateTime((Date) map.get("updateTime"));
            mesCollectLine.setProductionLine((String) map.get("mesCodeGroup"));
            mesCollectLine.setProductionLineCount((Long) map.get("totalCount"));
            mesCollectLineList.add(mesCollectLine);
        }
        return mesCollectLineList;
    }

    private String subStringMonth(String month) {
        return month.substring(2, 4) + month.substring(5, 7);
    }
}
