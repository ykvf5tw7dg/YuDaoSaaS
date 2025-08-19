package com.ruoyi.mes.common.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.common.domain.Valve;
import com.ruoyi.mes.common.domain.ValveNew;
import com.ruoyi.mes.common.mapper.ValveNewRestMapper;
import com.ruoyi.mes.common.mapper.ValveRestMapper;
import com.ruoyi.mes.common.service.ValveRestNewService;
import com.ruoyi.mes.common.service.ValveRestService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;

/**
 * Created by FanXY on 2024/10/31
 */
@Service
@RequiredArgsConstructor
public class ValveRestNewServiceImpl implements ValveRestNewService {

    private final ValveNewRestMapper valveNewRestMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${spring.datasource.druid.master.url}")
    private String dataSourceUrl;


    @Override
    public List<ValveNew> listValveRest(ValveNew valve, List<String> tableNameList) {
        String startDate = valve.getStartDate();
        String endDate = valve.getEndDate();
        if(CollectionUtils.isEmpty(tableNameList)){
            tableNameList = new ArrayList<>();
        }
        if (StringUtils.isNotEmpty(startDate) && StringUtils.isNotEmpty(endDate)) {
            tableNameList = getTableNameList(startDate, endDate);
            if (checkTableName(tableNameList)){
                throw new RuntimeException("数据库中不存在该日期范围内的表：" + startDate + "至" + endDate);
            }
        } else {
            if (!StringUtils.isEmpty(valve.getProductionDate())) {
                String[] date = valve.getProductionDate().split("-");
                tableNameList.add("mes_recept_valve_new_" + date[0].substring(2, 4) + date[1]) ;
                if (checkTableName(tableNameList)) {
                    return Collections.emptyList();
                }
            } else {
                tableNameList.add("mes_recept_valve_new_" + DateUtils.dateTimeNow("yyyyMM").substring(2, 6));
                if (checkTableName(tableNameList)) {
                    return Arrays.asList();
                }
            }
        }
        return valveNewRestMapper.listValveRest(valve, tableNameList);
    }

    /**
     * 用户选择日期范围截取表名获取一个表名的集合
     */
    private List<String> getTableNameList(String startDate, String endDate) {
        List<String> tableNameList = new ArrayList<>();
        if (StringUtils.isNotEmpty(startDate) && StringUtils.isNotEmpty(endDate)) {
            startDate = startDate.substring(2, 4) + startDate.substring(5, 7);
            endDate = endDate.substring(2, 4) + endDate.substring(5, 7);
            for (int i = Integer.parseInt(startDate); i <= Integer.parseInt(endDate); i++) {
                if (i % 100 > 12) {
                    i += 88;
                }
                tableNameList.add("mes_recept_valve_new_" + i);
            }
        }
        return tableNameList;
    }

    /**
     * 检查数据库中是否存在表
     * @param tableNameList
     * @return
     */
    private boolean checkTableName(List<String> tableNameList) {
        String dataSourceName = extractDatabaseNameFromUrl(dataSourceUrl);
        StringBuilder sqlBuilder = new StringBuilder("SELECT COUNT(*) FROM information_schema.tables WHERE table_schema = ? AND table_name IN (");

        // 添加占位符
        for (int i = 0; i < tableNameList.size(); i++) {
            sqlBuilder.append("?");
            if (i < tableNameList.size() - 1) {
                sqlBuilder.append(", ");
            }
        }
        sqlBuilder.append(")");
        Object[] params = new Object[tableNameList.size() + 1];
        params[0] = dataSourceName;
        for (int i = 0; i < tableNameList.size(); i++) {
            params[i + 1] = tableNameList.get(i);
        }
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sqlBuilder.toString(), params);
        if (!maps.isEmpty()) {
            int count = Integer.parseInt(maps.get(0).get("COUNT(*)").toString());
            return count < tableNameList.size();
        }
        return false;
    }

    /**
     * 截取数据库名称
     * @param url
     * @return
     */
    private String extractDatabaseNameFromUrl(String url) {
        // 从 URL 中提取数据库名称
        String[] parts = url.split("/");
        return parts[parts.length - 1].split("\\?")[0];
    }

    @Override
    public ValveNew getLastValve(String tableName) {
        return valveNewRestMapper.getLastValve(tableName);
    }

    @Override
    public ValveNew getLastValveByUpdateTime(String tableName) {
        return valveNewRestMapper.getLastValveByUpdateTime(tableName);
    }

    @Override
    public int insertValveRest(ValveNew valve, String tableName) {
        return valveNewRestMapper.insertValveRest(valve, tableName);
    }

    @Override
    public int batchInsertValveRest(List<ValveNew> valves, String tableName) {
        return valveNewRestMapper.batchInsertValveRest(valves, tableName);
    }

    @Override
    public int updateValveRest(ValveNew valve) {
        return valveNewRestMapper.updateValveRest(valve);
    }

    @Override
    public int deleteValveRest(String[] ids) {
        return valveNewRestMapper.deleteValveRest(ids);
    }
}
