package com.ruoyi.mes.report.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.dataBase.DatabaseUtils;
import com.ruoyi.mes.common.domain.Valve;
import com.ruoyi.mes.common.domain.ValveNew;
import com.ruoyi.mes.common.service.ValveRestNewService;
import com.ruoyi.mes.common.service.ValveRestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.sql.ResultSetMetaData;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/mes/report/valveNew")
public class ValveNewController extends BaseController {

    private String prefix = "mes/report/valveNew";

    @Autowired
    private ValveRestNewService valveRestService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final String PRE = "mes_recept_valve_new_";

    @GetMapping()
    public String index() {
        return prefix + "/view";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(ValveNew valve) {
        startPage();
        return getDataTable(valveRestService.listValveRest(valve, Arrays.asList()));
    }

    @GetMapping("/repeat")
    public String repeat() {
        return prefix + "/repeat";
    }

    @PostMapping("/repeatData/list")
    @ResponseBody
    public AjaxResult repeatData(ValveNew valve) {
        startPage();
        List<Map<String, Object>> res = new ArrayList<>();
        if (ObjectUtil.isNotEmpty(valve.getStartDate())) {
            String date = valve.getStartDate();

            Pattern pattern = Pattern.compile("(\\d{4})-(\\d{2})\\s*-\\s*(\\d{4})-(\\d{2})");
            Matcher matcher = pattern.matcher(date);

            if (matcher.find()) {
                try {
                    // 提取年份和月份
                    int startYear = Integer.parseInt(matcher.group(1));
                    int startMonth = Integer.parseInt(matcher.group(2));
                    int endYear = Integer.parseInt(matcher.group(3));
                    int endMonth = Integer.parseInt(matcher.group(4));

                    // 构建 LocalDate 对象并格式化为 YYYY-MM-DD
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                    LocalDate startDate = LocalDate.of(startYear, startMonth, 1);
                    LocalDate endDate = LocalDate.of(endYear, endMonth, 1);
                    List<String> yearMonthRange = getYearMonthRange(formatter.format(startDate), formatter.format(endDate));
                    for (String s : yearMonthRange) {
                        List<Map<String, Object>> duplicateRecords = getDuplicateRecords(s);
                        res.addAll(duplicateRecords);
                    }
                } catch (Exception e) {
                    return AjaxResult.error("日期解析失败，请从2025-06开始查询");
                }
            }

        }else {
            List<String> yearMonthRange = getYearMonthRange(DateUtil.today(), DateUtil.today());
            for (String s : yearMonthRange) {
                List<Map<String, Object>> duplicateRecords = getDuplicateRecords(s);
                res.addAll(duplicateRecords);
            }
        }
        return AjaxResult.success(res);
    }

    /**
     * 获取时间 如 2503
     * @param startDate
     * @param endDate
     * @return
     */
    public List<String> getYearMonthRange(String startDate, String endDate) {
        List<String> result = new ArrayList<>();
// 定义包含空格的格式模式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // 解析日期字符串
        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);

        // 获取开始和结束的年月
        YearMonth startYm = YearMonth.from(start);
        YearMonth endYm = YearMonth.from(end);

        // 计算月份差
        long monthsBetween = ChronoUnit.MONTHS.between(startYm, endYm);

        // 生成每个月的字符串
        for (int i = 0; i <= monthsBetween; i++) {
            YearMonth current = startYm.plusMonths(i);
            // 格式化为 "2503" 形式（后两位年份+两位月份）
            String yearPart = String.valueOf(current.getYear()).substring(2);
            String monthPart = String.format("%02d", current.getMonthValue());
            result.add(PRE + yearPart + monthPart);
        }

        return result;
    }

    /**
     * 获取重复shortCode中valveNum不一致的记录
     * @param tableName 表名
     * @return 格式：List<Map<String, Object>>，仅包含valveNum不一致的记录
     */
    public List<Map<String, Object>> getDuplicateRecords(String tableName) {
        if (!DatabaseUtils.databaseUtils.existsTable(tableName)) {
            return Collections.emptyList();
        }
        // 1. 查找重复的shortCode
        List<String> duplicateCodes = findDuplicateShortCodes(tableName);
        if (duplicateCodes.isEmpty()) {
            return Collections.emptyList();
        }

        // 2. 构建查询SQL
        String placeholders = String.join(",", Collections.nCopies(duplicateCodes.size(), "?"));
        String sql = "SELECT * FROM " + tableName + " WHERE shortCode IN (" + placeholders + ")";


        // 3. 查询所有重复记录
        List<Map<String, Object>> allRecords = jdbcTemplate.query(
                sql, duplicateCodes.toArray(),
                (rs, rowNum) -> {
                    Map<String, Object> record = new HashMap<>();
                    ResultSetMetaData meta = rs.getMetaData();
                    for (int i = 1; i <= meta.getColumnCount(); i++) {
                        record.put(meta.getColumnName(i), rs.getObject(i));
                    }
                    return record;
                }
        );

        // 4. 按shortCode分组并过滤出valveNum不一致的记录
        return allRecords.stream()
                .collect(Collectors.groupingBy(r -> (String) r.get("shortCode")))
                .entrySet().stream()
                .filter(entry -> {
                    List<Map<String, Object>> records = entry.getValue();
                    if (records.size() < 2) return false; // 不足2条记录无需比对

                    // 提取第一个记录的valveNum作为基准
                    String firstValveNum = (String) records.get(0).get("valveNum");
                    // 检查是否存在valveNum不同的记录
                    return records.stream()
                            .anyMatch(r -> !firstValveNum.equals(r.get("valveNum")));
                })
                .flatMap(entry -> entry.getValue().stream()) // 将分组结果展平为记录流
                .collect(Collectors.toList());
    }

    /**
     * 查找表中重复的 shortCode 及其数量
     * @param tableName 表名
     * @return 重复的 shortCode 及其对应的记录数
     */
    public List<String> findDuplicateShortCodes(String tableName) {
        String sql = "SELECT shortCode, COUNT(*) as cnt " +
                "FROM " + tableName + " " +
                "GROUP BY shortCode " +  // 使用 BINARY 强制区分大小写
                "HAVING cnt > 1";

        return new ArrayList<>(jdbcTemplate.query(sql, (rs, rowNum) -> {
            return rs.getString("shortCode");
        }));
    }

    /**
     * 查看明细
     */
    @GetMapping("/edit/{id}/{productionDate}")
    public String edit(@PathVariable("id") Long id,@PathVariable("productionDate") String productionDate, ModelMap mmap)
    {
        ValveNew valve = new ValveNew();
        valve.setId(id);
        valve.setProductionDate(productionDate);
        List<ValveNew> valveList = valveRestService.listValveRest(valve, Arrays.asList());
        mmap.put("valve", valveList.get(0));
        return prefix + "/edit";
    }

}
