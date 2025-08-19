package com.ruoyi.mes.common.rest;


import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.mes.common.domain.Valve;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.YearMonth;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

/**
 * 同步给帆软数据接口
 */
@RestController
@RequestMapping("/valve/api")
@Slf4j
public class ValveApi {

    private static final String PRE = "mes_recept_valve_new_";

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // TODO 后面要加token 编写时间 2025-06-14

    /**
     * 对接帆软接口
     *
     * @param valve
     * @return
     */
    @PostMapping("/getValve")
    public AjaxResult getValve(@RequestBody Valve valve) {
        if (ObjectUtil.isEmpty(valve.getShortCode())) {
            return AjaxResult.error("角阀二维码为空");
        }
        List<String> tableNames = generateFormattedDates();
        if (ObjectUtil.isEmpty(tableNames)) {
            return AjaxResult.error("系统发生未知错误请联系管理员");
        }

        // 创建固定大小线程池
        ExecutorService executor = Executors.newFixedThreadPool(Math.min(tableNames.size(), 10));

        // 提交所有查询任务，每个任务都单独处理异常
        List<CompletableFuture<Map<String, Object>>> futures = tableNames.stream()
                .map(tableName -> CompletableFuture.supplyAsync(() -> {
                    String sql = "select valveNum, productionDate, model from %s where shortCode = ?";
                    try {
                        List<Map<String, Object>> maps = jdbcTemplate.queryForList(
                                String.format(sql, tableName), valve.getShortCode());
                        if (ObjectUtil.isNotEmpty(maps)) {
                            return maps.get(0);
                        }
                    } catch (Exception e) {
                        // 记录单个查询失败，但不中断其他查询
                        log.error("查询表 {} 失败: {}", tableName, e.getMessage());
                    }
                    return null; // 查询失败或未找到记录返回null
                }, executor))
                .collect(Collectors.toList());

        // 等待所有任务完成，并过滤出非空结果
        List<Map<String, Object>> results = futures.stream()
                .map(future -> future.join()) // 获取每个任务的结果（忽略异常）
                .filter(Objects::nonNull)     // 过滤掉null结果
                .collect(Collectors.toList());

        // 关闭线程池
        executor.shutdown();

        // 返回第一个结果或错误
        if (!results.isEmpty()) {
            return AjaxResult.success(results.get(0));
        }

        return AjaxResult.error("未找到记录");
    }


    public static List<String> generateFormattedDates() {
        // 获取当前日期
        YearMonth current = YearMonth.now();
        // 起始日期：2025年4月
        YearMonth start = YearMonth.of(2025, 6);

        // 计算总月数
        int totalMonths = (current.getYear() - start.getYear()) * 12 +
                (current.getMonthValue() - start.getMonthValue()) + 1;

        // 预先分配足够大小的列表
        List<String> result = new ArrayList<>(totalMonths);

        // 循环生成年月字符串
        YearMonth currentMonth = start;
        for (int i = 0; i < totalMonths; i++) {

            int year = currentMonth.getYear();
            int month = currentMonth.getMonthValue();

            StringBuilder sb = new StringBuilder(4);
            sb.append((year % 100) / 10);
            sb.append(year % 10);
            sb.append(month / 10);
            sb.append(month % 10);

            result.add(PRE + sb.toString());
            currentMonth = currentMonth.plusMonths(1);
        }

        return result;
    }

}
