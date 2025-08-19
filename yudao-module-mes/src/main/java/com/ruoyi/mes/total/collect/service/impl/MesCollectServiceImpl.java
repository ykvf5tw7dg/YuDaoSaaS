package com.ruoyi.mes.total.collect.service.impl;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.total.collect.domain.MesCollect;
import com.ruoyi.mes.total.collect.service.MesCollectService;
import net.sf.jsqlparser.expression.LongValue;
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
public class MesCollectServiceImpl implements MesCollectService {

    @Resource
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<MesCollect> getProductionCountByMonth(String month) {
        // 默认为当前月份
        LocalDate currentDate = LocalDate.now();
        String monthStr = subStringMonth(String.valueOf(currentDate));
        // 前端日期选择的样式是“2024-10”，这边需要转换为“2410”,来找对应的数据库
        if (StringUtils.isNotEmpty(month)) {
            monthStr = subStringMonth(month);
        }
        //  构建动态表名称
        String tableName = "mes_collect_base_" + monthStr;
        String sql = "SELECT mes_code mesCode, DATE(update_time) AS updateDate, COUNT(*) AS productCount\n" +
                "FROM (SELECT mes_code, update_time\n" +
                "      FROM " + tableName +
                "      GROUP BY mes_code, update_time) AS s\n" +
                "GROUP BY mes_code, DATE(update_time)\n" +
                "ORDER BY updateDate DESC,CAST(mes_code AS SIGNED) ASC";


        List<MesCollect> mesCollectList = new ArrayList<>();
        List<Map<String, Object>> maps = null;
        try {
            maps = jdbcTemplate.queryForList(sql);
        } catch (DataAccessException e) {
            throw new RuntimeException("选择月份未创建数据！");
        }
        for (Map<String, Object> map : maps) {
            MesCollect mesCollect = new MesCollect();
            Date updateTime = (Date) map.get("updateDate");
            String mesCode = (String) map.get("mesCode");
            Long productCount = (Long) map.get("productCount");
            mesCollect.setMesCode(mesCode);
            mesCollect.setProductCount(productCount);
            mesCollect.setUpdateTime(updateTime);
            mesCollectList.add(mesCollect);
        }
        return mesCollectList;
    }

    // 统计出
    @Override
    public List<MesCollect> getTotalProductionCountByDay(String month) {
        // 默认为当前月份
        LocalDate currentDate = LocalDate.now();
        String monthStr = subStringMonth(String.valueOf(currentDate));
        // 前端日期选择的样式是“2024-10”，这边需要转换为“2410”,来找对应的数据库
        if (StringUtils.isNotEmpty(month)) {
            monthStr = subStringMonth(month);
        }
        //  构建动态表名称
        String tableName = "mes_collect_base_" + monthStr;
        String sql = "SELECT DATE(update_time) AS updateDate,\n" +
                "       SUM(COUNT(*)) OVER (PARTITION BY DATE(update_time)) AS totalProductCount\n" +
                "FROM " + tableName + "\n" +
                "GROUP BY DATE(update_time)\n" +
                "ORDER BY updateDate DESC;";
        List<MesCollect> mesCollectList = new ArrayList<>();
        List<Map<String, Object>> maps = null;
        try {
            maps = jdbcTemplate.queryForList(sql);
        } catch (RuntimeException e) {
            throw new RuntimeException("选择月份未创建数据！");
        }
        for (Map<String, Object> map : maps) {
            Date updateTime = (Date) map.get("updateDate");
            Long productCount = new LongValue(String.valueOf(map.get("totalProductCount"))).getValue();
            MesCollect mesCollect = new MesCollect();
            mesCollect.setProductCount(productCount);
            mesCollect.setUpdateTime(updateTime);
            mesCollectList.add(mesCollect);
        }
        return mesCollectList;
    }

    //日期截取方法，用来动态查询数据库(根据前端日期表单格式)
    private String subStringMonth(String month) {
        return month.substring(2, 4) + month.substring(5, 7);
    }
}
