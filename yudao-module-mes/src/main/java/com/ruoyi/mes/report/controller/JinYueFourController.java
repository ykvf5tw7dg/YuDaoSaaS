package com.ruoyi.mes.report.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.PageDomain;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.dataBase.DatabaseUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.report.domain.dto.JinYueDTO;
import com.ruoyi.mes.report.domain.dto.JinYueFourDTO;
import com.ruoyi.mes.report.domain.dto.JinYueLogDTO;
import com.ruoyi.mes.report.domain.dto.ReportDTO;
import com.ruoyi.mes.report.domain.vo.JinYueVO;
import com.ruoyi.mes.report.domain.vo.ReportVO;
import com.ruoyi.mes.report.service.JinYueService;
import com.ruoyi.mes.report.util.ReportUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

/**
 * Created by FanXY on 2024/9/12
 */
@Controller
@RequestMapping("/mes/report/jinYue/four")
@RequiredArgsConstructor
@Slf4j
public class JinYueFourController extends BaseController {

    private final JinYueService jinYueService;
    private final JdbcTemplate jdbcTemplate;

    private String prefix = "mes/report/jinyue";

    private final String imageTableNamePre = "mes_recept_image_";

    private final String valveTableNamePre1 = "mes_recept_valve_";
    private final String valveTableNamePre2 = "mes_recept_valve_new_";

    @GetMapping("")
    public String index() {
        return prefix + "/viewNew";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(JinYueFourDTO fourDTO) {
        startPage();
        String tableName = "";
        String suffix = "";
        fourDTO.setEquCode("004");

        // 确定主表名
        if (ObjectUtil.isNotEmpty(fourDTO.getStartTime()) && ObjectUtil.isNotEmpty(fourDTO.getEndTime())) {
            suffix = fourDTO.getStartTime().substring(2, 4) + fourDTO.getStartTime().substring(5, 7);
            tableName = imageTableNamePre + suffix;
        } else if (ObjectUtil.isNotEmpty(fourDTO.getCreateTime())) {
            suffix = fourDTO.getCreateTime().substring(2, 4) + fourDTO.getCreateTime().substring(5, 7);
            if (ObjectUtil.equal(suffix, "2506")) {
                fourDTO.setStartTime("2025-06-06 00:00:00");
            }
            tableName = imageTableNamePre + suffix;
        }

        if (ObjectUtil.isEmpty(tableName)) {
            String today = DateUtil.today();
            suffix = today.substring(2, 4) + today.substring(5, 7);
            if (ObjectUtil.equal(suffix, "2506")) {
                fourDTO.setStartTime("2025-06-06 00:00:00");
            }
            tableName = imageTableNamePre + suffix;
        }

        fourDTO.setTableName(tableName);
        List<JinYueFourDTO> list = jinYueService.listJinYueByEquCode(fourDTO);

        if (list.isEmpty()) {
            return getDataTable(Collections.emptyList());
        }

        // 生成需要查询的月份列表
        String startSuffix = String.valueOf(Long.parseLong(suffix) - 3L);
        List<String> monthSuffixes = generateMonthSuffixes(startSuffix, suffix);

        // 收集所有需要查询的valveNumber1
        Set<String> valveNumbers = list.stream()
                .map(JinYueFourDTO::getValveNumber1)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        if (valveNumbers.isEmpty()) {
            return getDataTable(list);
        }

        // 并行批量查询阀门信息
        Map<String, Map<String, Object>> valveInfoMap = parallelBatchQueryValveInfo(
                monthSuffixes, valveNumbers);

        // 处理查询结果
        for (JinYueFourDTO four : list) {
            if (ObjectUtil.isEmpty(four.getValveNumber1())) {
                continue;
            }

            // 从缓存中获取信息
            Map<String, Object> valveInfo = valveInfoMap.get(four.getValveNumber1());
            if (valveInfo != null) {
                four.setValveCode2(valveInfo.get("shortCode").toString());
                four.setValveNumber2(valveInfo.get("valveNum").toString());
                String s = valveInfo.get("dataFrom").toString();
                String dataFrom = "";
                if (s.startsWith(valveTableNamePre2)) {
                    dataFrom = "新-";
                }else {
                    dataFrom = "旧-";
                }
                dataFrom += s.substring(s.length() - 4);
                four.setDataFrom(dataFrom);
            }
        }

        return getDataTable(list);
    }

    // 生成月份后缀列表
    private List<String> generateMonthSuffixes(String startSuffix, String endSuffix) {
        List<String> suffixes = new ArrayList<>();

        int startYear = Integer.parseInt(startSuffix.substring(0, 2)) + 2000;
        int startMonth = Integer.parseInt(startSuffix.substring(2));
        YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

        int endYear = Integer.parseInt(endSuffix.substring(0, 2)) + 2000;
        int endMonth = Integer.parseInt(endSuffix.substring(2));
        YearMonth endYearMonth = YearMonth.of(endYear, endMonth);

        YearMonth currentMonth = startYearMonth;
        while (!currentMonth.isAfter(endYearMonth)) {
            String formattedMonth = String.format("%02d%02d",
                    currentMonth.getYear() - 2000,
                    currentMonth.getMonthValue());
            suffixes.add(formattedMonth);
            currentMonth = currentMonth.plusMonths(1);
        }

        return suffixes;
    }

    // 并行批量查询阀门信息
    private Map<String, Map<String, Object>> parallelBatchQueryValveInfo(
            List<String> monthSuffixes, Set<String> valveNumbers) {

        // 创建线程池，根据CPU核心数调整
        int threadCount = Math.min(monthSuffixes.size(), Runtime.getRuntime().availableProcessors());
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        // 存储每个表的查询结果
        List<Future<Map<String, Map<String, Object>>>> futures = new ArrayList<>();

        // 为每个月的表提交查询任务
        for (String monthSuffix : monthSuffixes) {
            futures.add(executor.submit(() -> {
                Map<String, Map<String, Object>> result = new HashMap<>();

                // 尝试查询第一种表
                String table1 = valveTableNamePre1 + monthSuffix;
                queryValveTable(table1, valveNumbers, result);

                // 如果没找到，尝试查询第二种表
                if (result.size() < valveNumbers.size()) {
                    String table2 = valveTableNamePre2 + monthSuffix;
                    queryValveTable(table2, valveNumbers, result);
                }

                return result;
            }));
        }

        // 合并所有结果
        Map<String, Map<String, Object>> finalResult = new ConcurrentHashMap<>();
        for (Future<Map<String, Map<String, Object>>> future : futures) {
            try {
                Map<String, Map<String, Object>> partialResult = future.get();
                partialResult.forEach(finalResult::putIfAbsent);
            } catch (Exception e) {
                log.error("Error getting query result", e);
            }
        }

        executor.shutdown();
        return finalResult;
    }

    // 查询单个表的阀门信息
    private void queryValveTable(String tableName, Set<String> valveNumbers,
                                 Map<String, Map<String, Object>> resultMap) {
        // 检查是否所有阀门都已找到
        if (resultMap.size() >= valveNumbers.size()) {
            return;
        }

        // 只查询还未找到的阀门
        Set<String> remainingValveNumbers = valveNumbers.stream()
                .filter(v -> !resultMap.containsKey(v))
                .collect(Collectors.toSet());

        if (remainingValveNumbers.isEmpty()) {
            return;
        }

        try {
            // 检查表格是否存在
            if (log.isDebugEnabled() && !DatabaseUtils.databaseUtils.existsTable(tableName)) {
                log.debug("Table {} does not exist", tableName);
                return;
            }

            String inClause = String.join("','", remainingValveNumbers);
            String sql = "SELECT valveNum, shortCode, '" + tableName +"' as dataFrom FROM " + tableName +
                    " WHERE valveNum IN ('" + inClause + "')";

            List<Map<String, Object>> queryResults = jdbcTemplate.queryForList(sql);
            for (Map<String, Object> row : queryResults) {
                String valveNum = row.get("valveNum").toString();
                resultMap.putIfAbsent(valveNum, row);
            }
        } catch (Exception e) {
            // 记录日志但不中断处理
            log.error("Error querying table: {}", tableName, e);
        }
    }

    private boolean isDate(String str) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
        try {
            sdf.parse(str);
            return true;
        } catch (Exception e) {
            try {
                sdf1.parse(str);
                return true;
            } catch (Exception e1) {
                return false;
            }
        }
    }

    @GetMapping("getOne/{id}/createTime/{createTime}")
    @ResponseBody
    public AjaxResult getOne(@PathVariable("id") Long id, @PathVariable("createTime") String createTime) {
        JinYueDTO jinYue = jinYueService.getJinYue(id, getTableName(createTime));
        return AjaxResult.success(jinYue);
    }
//
//    @GetMapping("/add")
//    public String add() {
//        return prefix + "/add";
//    }

//    @GetMapping("/queryRepeat/{emptyCode}")
//    public String queryRepeat(@PathVariable("emptyCode") String emptyCode, ModelMap mmap) {
//        mmap.put("emptyCode", emptyCode);
//        return prefix + "/queryRepeat";
//    }

    @PostMapping("/queryRepeat")
    @ResponseBody
    public TableDataInfo queryRepeat(String emptyCode) {
        return getDataTable(jinYueService.getRepeatList(emptyCode));
    }

//    @PostMapping("/add")
//    @ResponseBody
//    public AjaxResult add(JinYueVO jinYueVO) {
//
//        String sql = "select emptyCode from {} where emptyCode = ?";
//        String time = DateUtil.today();
//        String start = "2409";
//        String end = time.substring(2, 4) + time.substring(5, 7);
//        // 解析起始和结束YearMonth（数值格式）
//        int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
//        int startMonth = Integer.parseInt(start.substring(2));
//        YearMonth startYearMonth = YearMonth.of(startYear, startMonth);
//
//        int endYear = Integer.parseInt(end.substring(0, 2)) + 2000;
//        int endMonth = Integer.parseInt(end.substring(2));
//        YearMonth endYearMonth = YearMonth.of(endYear, endMonth);
//
//        // 确保结束月份是包含的（因为isAfter不包括结束月份本身）
//        // 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)
//        YearMonth currentMonth = startYearMonth;
//        while (!currentMonth.isAfter(endYearMonth)) {
//            // 格式化输出为yyMM
//            String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
//            String queryTable = "mes_recept_image_" + formattedMonth;
//            String format = StringUtils.format(sql, queryTable);
//            if (jdbcTemplate.queryForList(format, jinYueVO.getEmptyCode()).size() > 0) {
//                return AjaxResult.error("镂空码已存在");
//            }
//            currentMonth = currentMonth.plusMonths(1);
//        }
//        JinYueDTO jinYueDTO = BeanUtil.copyProperties(jinYueVO, JinYueDTO.class);
//        jinYueDTO.setTableName(getTableName(null));
//        jinYueDTO.setCreateTime(DateUtil.now());
//        return toAjax(jinYueService.addJinYue(jinYueDTO));
//    }

//    @GetMapping("/edit/{id}/createTime/{createTime}")
//    public String edit(@PathVariable("id") Long id, @PathVariable("createTime") String createTime, ModelMap mmap) {
//        JinYueDTO jinYue = jinYueService.getJinYue(id, getTableName(createTime));
//        mmap.put("jinYue", jinYue);
//        return prefix + "/edit";
//    }

//    @PostMapping("/edit")
//    @ResponseBody
//    public AjaxResult edit(JinYueVO jinYueVO) {
//        JinYueDTO jinYueDTO = BeanUtil.copyProperties(jinYueVO, JinYueDTO.class);
//        jinYueDTO.setTableName(getTableName(jinYueVO.getCreateTime()));
//        return toAjax(jinYueService.updateJinYue(jinYueDTO));
//    }

    private String getTableName(String createTime) {
        if (createTime == null || createTime.isEmpty()) {
            String today = DateUtil.today();
            return "mes_recept_image_" + today.substring(2, 4) + today.substring(5, 7);
        } else {
            return "mes_recept_image_" + createTime.substring(2, 4) + createTime.substring(5, 7);
        }
    }

    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate() {
        ExcelUtil<JinYueDTO> util = new ExcelUtil<JinYueDTO>(JinYueDTO.class);
        return util.importTemplateExcel("上传设备数据修改导入模板");
    }

    @Log(title = "上传设备修改数据导入", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<JinYueDTO> util = new ExcelUtil<JinYueDTO>(JinYueDTO.class);
        List<JinYueDTO> userList = util.importExcel(file.getInputStream());
        userList.forEach(item -> item.setTableName(getTableName(DateUtil.today())));
        String message = jinYueService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    @Log(title = "上传设备数据导出", businessType = BusinessType.EXPORT)
    @GetMapping("/exportData")
    @ResponseBody
    public AjaxResult exportData(String sendObject, String createTime) {
        JinYueDTO jinYueDTO = new JinYueDTO();
        jinYueDTO.setSendObject(sendObject);
        jinYueDTO.setCreateTime(createTime);
        jinYueDTO.setTableName(getTableName(createTime));
        List<JinYueDTO> list = jinYueService.listJinYue(jinYueDTO);
        ExcelUtil<JinYueDTO> util = new ExcelUtil<JinYueDTO>(JinYueDTO.class);
        return util.exportExcel(list, "上传设备数据导出");
    }

    /**
     * 导出当前数据
     * @param fourDTO
     * @return
     */
    @GetMapping("/exportCurrentData")
    @ResponseBody
    public AjaxResult exportCurrentData(JinYueFourDTO fourDTO) {
        String tableName = "";
        String suffix = "";
        fourDTO.setEquCode("004");

        // 确定主表名
        if (ObjectUtil.isNotEmpty(fourDTO.getStartTime()) && ObjectUtil.isNotEmpty(fourDTO.getEndTime())) {
            suffix = fourDTO.getStartTime().substring(2, 4) + fourDTO.getStartTime().substring(5, 7);
            tableName = imageTableNamePre + suffix;
        } else if (ObjectUtil.isNotEmpty(fourDTO.getCreateTime())) {
            suffix = fourDTO.getCreateTime().substring(2, 4) + fourDTO.getCreateTime().substring(5, 7);
            if (ObjectUtil.equal(suffix, "2506")) {
                fourDTO.setStartTime("2025-06-06 00:00:00");
            }
            tableName = imageTableNamePre + suffix;
        }

        if (ObjectUtil.isEmpty(tableName)) {
            String today = DateUtil.today();
            suffix = today.substring(2, 4) + today.substring(5, 7);
            if (ObjectUtil.equal(suffix, "2506")) {
                fourDTO.setStartTime("2025-06-06 00:00:00");
            }
            tableName = imageTableNamePre + suffix;
        }

        fourDTO.setTableName(tableName);
        List<JinYueFourDTO> list = jinYueService.listJinYueByEquCode(fourDTO);

//        if (list.isEmpty()) {
//            return getDataTable(Collections.emptyList());
//        }

        // 生成需要查询的月份列表
        String startSuffix = String.valueOf(Long.parseLong(suffix) - 3L);
        List<String> monthSuffixes = generateMonthSuffixes(startSuffix, suffix);

        // 收集所有需要查询的valveNumber1
        Set<String> valveNumbers = list.stream()
                .map(JinYueFourDTO::getValveNumber1)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

//        if (valveNumbers.isEmpty()) {
//            return getDataTable(list);
//        }

        // 并行批量查询阀门信息
        Map<String, Map<String, Object>> valveInfoMap = parallelBatchQueryValveInfo(
                monthSuffixes, valveNumbers);

        // 处理查询结果
        for (JinYueFourDTO four : list) {
            if (ObjectUtil.isEmpty(four.getValveNumber1())) {
                continue;
            }

            // 从缓存中获取信息
            Map<String, Object> valveInfo = valveInfoMap.get(four.getValveNumber1());
            if (valveInfo != null) {
                four.setValveCode2(valveInfo.get("shortCode").toString());
                four.setValveNumber2(valveInfo.get("valveNum").toString());
                String s = valveInfo.get("dataFrom").toString();
                String dataFrom = "";
                if (s.startsWith(valveTableNamePre2)) {
                    dataFrom = "新-";
                }else {
                    dataFrom = "旧-";
                }
                dataFrom += s.substring(s.length() - 4);
                four.setDataFrom(dataFrom);
            }
        }

        ExcelUtil<JinYueFourDTO> util = new ExcelUtil<JinYueFourDTO>(JinYueFourDTO.class);
        return util.exportExcel(list, "004采码机数据");
    }

    @Log(title = "修改数据导出", businessType = BusinessType.EXPORT)
    @GetMapping("/exportUpdateData")
    @ResponseBody
    public AjaxResult exportUpdateData(JinYueLogDTO jinYueLogDTO) {
        List<JinYueLogDTO> list = jinYueService.listJinYueLog(jinYueLogDTO);
        List<JinYueLogDTO> collect = list.stream().map(item -> {
            JinYueDTO oldData = JSON.parseObject(item.getOldData(), JinYueDTO.class);
            JinYueDTO newData = JSON.parseObject(item.getNewData(), JinYueDTO.class);
            if (oldData != null && newData != null) {
                String[] args = new String[]{
                        oldData.getEmptyCode() == null ? "" : oldData.getEmptyCode(),
                        oldData.getBarCode() == null ? "" : oldData.getBarCode(),
                        oldData.getQrCode() == null ? "" : oldData.getQrCode(),
                        oldData.getValveCode() == null ? "" : oldData.getValveCode(),
                        oldData.getSendObject() == null ? "" : oldData.getSendObject(),
                        newData.getEmptyCode() == null ? "" : newData.getEmptyCode(),
                        newData.getBarCode() == null ? "" : newData.getBarCode(),
                        newData.getQrCode() == null ? "" : newData.getQrCode(),
                        newData.getValveCode() == null ? "" : newData.getValveCode(),
                        newData.getSendObject() == null ? "" : newData.getSendObject(),
                        item.getTitle(),
                        item.getUpdateTime(),
                        item.getUpdateBy()
                };
                return new JinYueLogDTO(args);
            } else if (newData != null) {
                String[] args = new String[]{
                        "",
                        "",
                        "",
                        "",
                        "",
                        newData.getEmptyCode() == null ? "" : newData.getEmptyCode(),
                        newData.getBarCode() == null ? "" : newData.getBarCode(),
                        newData.getQrCode() == null ? "" : newData.getQrCode(),
                        newData.getValveCode() == null ? "" : newData.getValveCode(),
                        newData.getSendObject() == null ? "" : newData.getSendObject(),
                        item.getTitle(),
                        item.getUpdateTime(),
                        item.getUpdateBy()
                };
                return new JinYueLogDTO(args);
            } else {
                throw new RuntimeException("数据为空");
            }
        }).collect(Collectors.toList());
        ExcelUtil<JinYueLogDTO> util = new ExcelUtil<>(JinYueLogDTO.class);
        return util.exportExcel(collect, "数据修改记录导出");
    }

    @GetMapping("/sendObj")
    @ResponseBody
    public AjaxResult sendObj() {
        String sql = "select name from {}";
        String format = StringUtils.format(sql, "mes_recept_verify_url");
        return AjaxResult.success(jdbcTemplate.queryForList(format));
    }

    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(Long id, String createTime) {
        return toAjax(jinYueService.deleteJinYue(id, getTableName(createTime)));
    }

    @GetMapping("image/{id}/createTime/{createTime}")
    public String image(@PathVariable("id") Long id, @PathVariable("createTime") String createTime, ModelMap mmap) {
        JinYueDTO jinYueDTO = jinYueService.getJinYue(id, getTableName(createTime));
        mmap.put("jinYue", jinYueDTO);
        return prefix + "/image";
    }

}
