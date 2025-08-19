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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import javax.annotation.PostConstruct;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 新格式二维码 根据生产时间查询
 */
@Component
@Slf4j
public class ValveRestUtilNew {

    private static final Logger logger = LoggerFactory.getLogger(ValveRestUtilNew.class);

    @Autowired
    private ValveRest valveRest;
    @Autowired
    private ValveRestService valveRestService;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    public static ValveRestUtilNew valveRestUtil;

    @Autowired
    private ValveRestNew valveRestNew;
    @Autowired
    private ValveRestNewService valveRestNewService;

    public ValveRestUtilNew() {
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
        String productionDate = "";
        if (valveRestUtil.existTable(valveRestUtil.getTableName())) {
            Valve lastValve = valveRestUtil.valveRestService.getLastValve(valveRestUtil.getTableName());
            if (lastValve == null || lastValve.getProductionDate() == null || lastValve.getProductionDate().isEmpty()) {
                String now = DateUtil.now();
                if (now.startsWith("2025-06")) {
                    productionDate = "2025-06-02 00:00:00";
                } else {
                    productionDate = DateUtils.getFirstDayOfCurrentMonth();
                }
            } else {
                productionDate = lastValve.getProductionDate();
            }
            Flux<ApiResponse> valveRestResponse = valveRestUtil.valveRest.getValveRestResponse(productionDate, pageSize, "2");
            dataHandl(valveRestResponse);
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
                    String monthStr = String.format("%02d",month);
                    productionDate = "20" + year + "-" + monthStr + "-01" + " 00:00:00";
                } else {
                    productionDate = "2025-06-02 00:00:00";
                }
                Flux<ApiResponse> valveRestResponse = valveRestUtil.valveRest.getValveRestResponse(productionDate, pageSize, "2");
                dataHandl(valveRestResponse);
                return;
            }
            Valve lastValve = valveRestUtil.valveRestService.getLastValve(tableName);
            if (lastValve != null && !lastValve.getProductionDate().isEmpty()) {
                productionDate = lastValve.getProductionDate();
//                productionDate = "2025-06-25 14:37:53";
            } else { // 如果上个月也没记录， 默认从当前表开始查询
                if (ObjectUtil.isNotEmpty(tableName)) {
                    String year = tableName.substring(0, 2);
                    String month = tableName.substring(2, 4);
                    productionDate = "20" + year + "-" + month + "-01" + " 00:00:00";
                } else {
                    productionDate = "2025-06-02 00:00:00";
                }
            }
            Flux<ApiResponse> valveRestResponse = valveRestUtil.valveRest.getValveRestResponse(productionDate, pageSize, "2");
            dataHandl(valveRestResponse);
        }

        // 休眠2秒 按照更细时间查询
        try {
            // 休眠2000毫秒（2秒）
            Thread.sleep(2000);
            // 此处添加休眠后需要执行的其他逻辑
            Flux<ApiResponseNew> valveRestResponse = valveRestUtil.valveRestNew.getValveRestResponse(productionDate, pageSize, "2");
            valveRestResponse.subscribe(response -> {
                if ("0".equals(response.getErrcode()) && !response.getData().isEmpty()) {
                    List<ValveNew> valves = response.getData();
                    if (valves.size() > 1) {
                        List<ValveNew> collect = valves.stream().filter(item -> ObjectUtil.isEmpty(item.getBatchCertUrl())).collect(Collectors.toList());
                        if (ObjectUtil.isEmpty(collect)) {
                            return;
                        }
                        /* 判断返回数据是否为同一月份数据 */
                        String firstDate = collect.get(0).getProductionDate();
                        String lastDate = collect.get(collect.size() - 1).getProductionDate();
                        String first = firstDate.substring(0, 7);
                        String last = lastDate.substring(0, 7);
                        if (first.equals(last)) {
                            if (!valveRestUtil.existTable(valveRestUtil.getTableName(lastDate))) {
                                return;
                            } else {
                                valveRestUtil.valveRestNewService.batchInsertValveRest(collect, valveRestUtil.getTableName(lastDate));
                            }
                        } else {
                            if (!valveRestUtil.existTable(valveRestUtil.getTableName(lastDate))) {
                                return;
                            }else {
                                List<ValveNew> currentMonth = collect.stream()
                                        .filter(valve -> first.equals(valve.getProductionDate().substring(0, 7)))
                                        .collect(Collectors.toList());
                                valveRestUtil.valveRestNewService.batchInsertValveRest(currentMonth, valveRestUtil.getTableName(firstDate));
                                List<ValveNew> nextMonth = collect.stream()
                                        .filter(valve -> last.equals(valve.getProductionDate().substring(0, 7)))
                                        .collect(Collectors.toList());
                                valveRestUtil.valveRestNewService.batchInsertValveRest(nextMonth, valveRestUtil.getTableName(lastDate));
                            }
                        }
                        log.info("同步更新角阀数据记录数：" + collect.size());
                    } else {
                        log.info("同步角阀数据记录数：0，角阀数据未更新");
                    }
                } else {
                    logger.info(response.getMessage());
                }
            });

        } catch (InterruptedException e) {
            // 处理中断异常
            Thread.currentThread().interrupt(); // 恢复中断状态
             log.error("线程休眠被中断", e);
        }

    }

    private static void dataHandl(Flux<ApiResponse> valveRestResponse) {
        valveRestResponse.subscribe(response -> {
            if ("0".equals(response.getErrcode()) && !response.getData().isEmpty()) {
                List<Valve> valves = response.getData();
                if (valves.size() > 1) {
                    /* 判断返回数据是否为同一月份数据 */
                    String firstDate = valves.get(0).getProductionDate();
                    String lastDate = valves.get(valves.size() - 1).getProductionDate();
                    String first = firstDate.substring(0, 7);
                    String last = lastDate.substring(0, 7);
                    if (first.equals(last)) {
                        if (!valveRestUtil.existTable(valveRestUtil.getTableName(lastDate))){
                            valveRestUtil.createTable(valveRestUtil.getTableName(lastDate));
                        }
                        valveRestUtil.valveRestService.batchInsertValveRest(valves, valveRestUtil.getTableName(lastDate));
                    } else {
                        if (!valveRestUtil.existTable(valveRestUtil.getTableName(lastDate))) {
                            valveRestUtil.createTable(valveRestUtil.getTableName(lastDate));
                        }
                        List<Valve> currentMonth = valves.stream()
                                .filter(valve -> first.equals(valve.getProductionDate().substring(0, 7)))
                                .collect(Collectors.toList());
                        valveRestUtil.valveRestService.batchInsertValveRest(currentMonth, valveRestUtil.getTableName(firstDate));
                        List<Valve> nextMonth = valves.stream()
                                .filter(valve -> last.equals(valve.getProductionDate().substring(0, 7)))
                                .collect(Collectors.toList());
                        valveRestUtil.valveRestService.batchInsertValveRest(nextMonth, valveRestUtil.getTableName(lastDate));
                    }
                    log.info("同步角阀数据记录数：" + valves.size());
                } else {
                    log.info("同步角阀数据记录数：0，角阀数据未更新");
                }
            } else {
                logger.info(response.getMessage());
            }
        });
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
        }else {
            return maps.get(0).get("TABLE_NAME").toString();
        }
    }



}
