package com.ruoyi.mes.common.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.mes.common.domain.ApiResponse;
import com.ruoyi.mes.common.domain.ApiResponseNew;
import com.ruoyi.mes.common.domain.Valve;
import com.ruoyi.mes.common.domain.ValveNew;
import com.ruoyi.mes.common.service.ValveRest;
import com.ruoyi.mes.common.service.ValveRestNew;
import com.ruoyi.mes.common.service.ValveRestNewService;
import com.ruoyi.mes.common.service.ValveRestService;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.helper.DataUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import javax.annotation.PostConstruct;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 新格式二维码 根据生产时间查询
 */
@Component
@Slf4j
public class ValveRestUtilNewUpd {

    private static final Logger logger = LoggerFactory.getLogger(ValveRestUtilNewUpd.class);

    @Autowired
    private ValveRestNew valveRest;

    @Autowired
    private ValveRestNewService valveRestNewService;

    @Autowired
    private JdbcTemplate jdbcTemplate;
    public static ValveRestUtilNewUpd valveRestUtil;

    @Autowired
    private ValveRestNew valveRestNew;

    public ValveRestUtilNewUpd() {
    }

    @PostConstruct
    public void init() {
        valveRestUtil = this;
    }

    /**
     * 新二维码格式
     */
    public static void getValveRest() {
        String pageSize = DictUtils.getDictValue("valve_type", "新标最大值");
        String updateTime = "";
        if (valveRestUtil.existTable(valveRestUtil.getTableName())) {
            ValveNew lastValve = valveRestUtil.valveRestNewService.getLastValveByUpdateTime(valveRestUtil.getTableName());
            if (lastValve == null || ObjectUtil.isEmpty(lastValve.getUpdateTime())) {
                updateTime = DateUtils.getFirstDayOfCurrentMonth();
            } else {
                updateTime = lastValve.getUpdateTime();
            }
            Flux<ApiResponseNew> valveRestResponse = valveRestUtil.valveRest.getValveRestResponse(updateTime, pageSize, "2");
            List<ValveNew> valveNews = dataHandl(valveRestResponse).block();
            getList(valveNews, updateTime, pageSize);
        } else {
            int currentMo = DateUtil.thisMonth() + 1; // 从0 开始计数
            int beforeMo = currentMo - 1; // 从0 开始计数
            String formattedMonth = String.format("%02d", beforeMo);
            String tableName = "mes_recept_valve_new_" + String.valueOf(DateUtil.thisYear() - 2000) + formattedMonth;
            if (!valveRestUtil.existTable(tableName)) { // 如果上个月不存在表， 默认从最后一张表开始查询
                String tableNameLast = valveRestUtil.getTableNameLast();
                if (ObjectUtil.isNotEmpty(tableNameLast)) {
                    String name = tableNameLast.substring(tableNameLast.length() - 4);
                    String year = name.substring(0, 2);
                    int month = Integer.parseInt(name.substring(2, 4)) + 1;
                    if (month > 12) month = 1;
                    String monthStr = String.format("%02d", month);
                    updateTime = "20" + year + "-" + monthStr + "-01" + " 00:00:00";
                } else {
                    updateTime = DateUtils.getTime();
                }
                Flux<ApiResponseNew> valveRestResponse = valveRestUtil.valveRest.getValveRestResponse(updateTime, pageSize, "2");
                List<ValveNew> valveNews = dataHandl(valveRestResponse).block();
                getList(valveNews, updateTime, pageSize);
            } else {
                ValveNew lastValve = valveRestUtil.valveRestNewService.getLastValveByUpdateTime(tableName);
                if (lastValve != null && ObjectUtil.isNotEmpty(lastValve.getUpdateTime())) {
                    updateTime = lastValve.getUpdateTime();
                } else { // 如果上个月也没记录,从本月第一天查询
                    updateTime = DateUtils.getFirstDayOfCurrentMonth();
                }
                Flux<ApiResponseNew> valveRestResponse = valveRestUtil.valveRest.getValveRestResponse(updateTime, pageSize, "2");
                List<ValveNew> valveNews = dataHandl(valveRestResponse).block();
                getList(valveNews, updateTime, pageSize);
            }
        }
    }


    private static void getList (List<ValveNew> valveNews, String updateTime, String pageSize) {
        if (ObjectUtil.isEmpty(valveNews)) {
            updateTime = DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", DateUtils.addHours(DateUtils.parseDate(updateTime), 72));
            Date updateTimeDate = DateUtils.parseDate(updateTime);
            while (updateTimeDate.before(new Date()) && ObjectUtil.isEmpty(valveNews)) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }

                // 调用接口
                Flux<ApiResponseNew> valveRestResponse = valveRestUtil.valveRest.getValveRestResponse(
                        DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", updateTimeDate),
                        pageSize,
                        "2"
                );
                valveNews = dataHandl(valveRestResponse).block();

                // 更新时间（避免重复解析字符串）
                if (ObjectUtil.isEmpty(valveNews)) {
                    updateTimeDate = DateUtils.addHours(updateTimeDate, 72);
                }
            }
            if (!ObjectUtil.isEmpty(valveNews)) {
                addValve(valveNews);
            }
        } else {
            addValve(valveNews);
        }
    }


    private static Mono<List<ValveNew>> dataHandl(Flux<ApiResponseNew> valveRestResponse) {
        return valveRestResponse
                .flatMap(response -> {
                    if ("0".equals(response.getErrcode()) && response.getData() != null) {
                        return Flux.fromIterable(response.getData());
                    } else {
                        logger.info("获取数据失败: {}", response.getMessage());
                        return Flux.empty();
                    }
                })
                .collectList();
    }

    private static void addValve(List<ValveNew> valvesList) {
        if (valvesList.size() > 1) {
//            List<ValveNew> valves = valvesList.stream().filter(item -> ObjectUtil.isEmpty(item.getBatchCertUrl())).collect(Collectors.toList());
            /* 判断返回数据是否为同一月份数据 */
            String firstDate = valvesList.get(0).getUpdateTime();
            String lastDate = valvesList.get(valvesList.size() - 1).getUpdateTime();
            String first = firstDate.substring(0, 7);
            String last = lastDate.substring(0, 7);
            if (first.equals(last)) {
                if (!valveRestUtil.existTable(valveRestUtil.getTableName(lastDate))) {
                    valveRestUtil.createTable(valveRestUtil.getTableName(lastDate));
                }
                valveRestUtil.valveRestNewService.batchInsertValveRest(valvesList, valveRestUtil.getTableName(lastDate));
            } else {
                if (!valveRestUtil.existTable(valveRestUtil.getTableName(lastDate))) {
                    valveRestUtil.createTable(valveRestUtil.getTableName(lastDate));
                }
                List<ValveNew> currentMonth = valvesList.stream()
                        .filter(valve -> first.equals(valve.getProductionDate().substring(0, 7)))
                        .collect(Collectors.toList());
                valveRestUtil.valveRestNewService.batchInsertValveRest(currentMonth, valveRestUtil.getTableName(firstDate));
                List<ValveNew> nextMonth = valvesList.stream()
                        .filter(valve -> last.equals(valve.getProductionDate().substring(0, 7)))
                        .collect(Collectors.toList());
                valveRestUtil.valveRestNewService.batchInsertValveRest(nextMonth, valveRestUtil.getTableName(lastDate));
            }
            log.info("同步角阀数据记录数：" + valvesList.size());
        }
    }

    private Boolean existTable(String tableName) {
        return Boolean.TRUE.equals(jdbcTemplate.execute((ConnectionCallback<Boolean>) connection -> {
            DatabaseMetaData metaData = connection.getMetaData();
            try (ResultSet resultSet = metaData.getTables(null, null, tableName, null)) {
                return resultSet.next();
            }
        }));
    }

    private void createTable(String tableName) {
        String sql = "CREATE TABLE `%s` (\n" +
                "  `id` int(11) AUTO_INCREMENT NOT NULL,\n" +
                "  `certCode` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '电子合格证编号' ,\n" +
                "  `valveNum` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '制造唯一编码',\n" +
                "  `checkBy` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '检验人',\n" +
                "  `checkDate` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '检验日期',\n" +
                "  `productionDate` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '生产时间',\n" +
                "  `updateTime` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '更新时间',\n" +
                "  `productCode` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '产品代码',\n" +
                "  `productName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '产品名称',\n" +
                "  `model` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '产品型号',\n" +
                "  `nominalPressure` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '公称压力',\n" +
                "  `material` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '部件材料',\n" +
                "  `durableYears` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '设计年限',\n" +
                "  `standard` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '制造标准',\n" +
                "  `certExplain` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '产品描述',\n" +
                "  `temperature` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '适用温度',\n" +
                "  `medium` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '适用介质',\n" +
                "  `factoryName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '制造厂商',\n" +
                "  `licenseKey` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '制造许可证编号',\n" +
                "  `licenseUrl` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '制造许可证文件',\n" +
                "  `shortCode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '手轮二维码',\n" +
                "  `certUrl` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '特种设备试验证书',\n" +
                "  `diameter` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '公称通径',\n" +
                "  `weight` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '设计重量',\n" +
                "  `qrcodeType` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT '2' COMMENT '二维码版本',\n" +
                "  `sealUrl` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '检验印章',\n" +
                "  PRIMARY KEY (`id`),\n" +
                "  UNIQUE KEY `uk_valveNum`(`valveNum`), " +
                "  UNIQUE KEY `uk_certCode`(`certCode`), " +
                "  KEY `productionDate` (`productionDate`),\n" +
                "  KEY `shortCode` (`shortCode`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;";
        sql = String.format(sql, tableName);
        jdbcTemplate.execute(sql);
    }

    private String getTableName() {
        String index = DateUtil.today().substring(2, 4) + DateUtil.today().substring(5, 7);
        return "mes_recept_valve_new_" + index;
    }

    private String getTableName(String date) {
        String index = date.substring(2, 4) + date.substring(5, 7);
        return "mes_recept_valve_new_" + index;
    }

    private String getTableNameLast() {
        String sql = "SELECT TABLE_NAME\n" +
                "FROM INFORMATION_SCHEMA.TABLES\n" +
                "WHERE TABLE_NAME REGEXP '^mes_recept_valve_new_[0-9]+$'\n" +
                "AND TABLE_SCHEMA = DATABASE() \n" +
                "ORDER BY TABLE_NAME DESC\n" +
                "LIMIT 1;\n";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql);
        if (ObjectUtil.isEmpty(maps)) {
            return null;
        } else {
            return maps.get(0).get("TABLE_NAME").toString();
        }
    }


}
