package com.ruoyi.mes.report.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Validator;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ReUtil;
import com.github.pagehelper.PageInfo;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.dataBase.DatabaseUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.common.rest.ImageRest;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.equipment.service.IEquipmentService;
import com.ruoyi.mes.report.domain.dto.CollectOtherDTO;
import com.ruoyi.mes.report.domain.dto.JinYueDTO;
import com.ruoyi.mes.report.domain.dto.ReportDTO;
import com.ruoyi.mes.report.domain.vo.ReportVO;
import com.ruoyi.mes.report.service.CollectService;
import com.ruoyi.mes.report.service.ReportService;
import com.ruoyi.mes.report.util.ReportUtil;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.time.YearMonth;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Created by FanXY on 2024/8/26
 */
@Controller
@RequestMapping("/mes/report")
@RequiredArgsConstructor
public class ReportController extends BaseController {


    private final ReportService reportService;

    private final CollectService collectService;

    private final IEquipmentService equipmentService;

    private final JdbcTemplate jdbcTemplate;

    private String prefix = "mes/report/";

    @GetMapping()
    public String index() {
        return prefix + "view";
    }

    @ResponseBody
    @RequestMapping("/listReportY")
    public TableDataInfo listReportY(ReportVO reportVO) {
        startPage();
        // 跨月查询
        if (!ObjectUtil.isEmpty(reportVO.getStartTime()) && !ObjectUtil.equal(reportVO.getStartTime().substring(0,7), reportVO.getEndTime().substring(0,7))) {
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName1(getTableName(reportVO.getStartTime()));
            reportDTO.setTableName(getTableName(reportVO.getEndTime()));

            String s1 = reportVO.getStartTime().substring(2, 4) + reportVO.getStartTime().substring(5, 7);
            String s = reportVO.getEndTime().substring(2, 4) + reportVO.getEndTime().substring(5, 7);
            reportDTO.setMesOtherTableName("mes_collect_other_" + s);
            reportDTO.setMesOtherTableName1("mes_collect_other_" + s1);
            List<ReportDTO> list = reportService.listReportByTime(reportDTO);
            /* ********** 添加角阀制造编号  ***************/
            Map<Object, Object> valveMap = new HashMap<>();
            String start = String.valueOf(Long.parseLong(s) - 3L);
            // 解析起始和结束YearMonth（数值格式）
            int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
            int startMonth = Integer.parseInt(start.substring(2));
            YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

            int endYear = Integer.parseInt(s.substring(0, 2)) + 2000;
            int endMonth = Integer.parseInt(s.substring(2));
            YearMonth endYearMonth = YearMonth.of(endYear, endMonth);
//                 确保结束月份是包含的（因为isAfter不包括结束月份本身）
//                 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)
            String pre = "http://qf.jsmszg.cn/";
            String vre = "http://";
            for (ReportDTO dto : list) {
                if (ObjectUtil.isNotEmpty(dto.getMesQrCode())) {
                    String sendObj = ReportUtil.sendObj(dto.getMesQrCode());
                    dto.setMesSendObject(sendObj);
                }
                if (ObjectUtil.isEmpty(dto.getSendObject()) && ObjectUtil.isNotEmpty(dto.getQrCode()) && dto.getQrCode().startsWith(vre)) {
                    String sendObj = ReportUtil.sendObj(dto.getQrCode());
                    dto.setSendObject(sendObj);
                }
                if (ObjectUtil.isEmpty(dto.getValveCode()) || !dto.getValveCode().startsWith(pre)) {
                    continue;
                }
                /* 遍历方法 */
                YearMonth currentMonth = startYearMonth;
                while (!currentMonth.isAfter(endYearMonth)) {
                    // 格式化输出为yyMM
                    String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
                    String queryTable = "mes_recept_valve_" + formattedMonth;
                    if (DatabaseUtils.databaseUtils.existsTable(queryTable)) {
                        List<Map<String, Object>> mapList = jdbcTemplate
                                .queryForList("select valveNum from " + queryTable + " where shortCode = '" + dto.getValveCode() + "'");
                        if (ObjectUtil.isNotEmpty(mapList)) {
                            valveMap.put(dto.getValveCode(), mapList.get(0).get("valveNum"));
                            break;
                        }
                    }
                    currentMonth = currentMonth.plusMonths(1);
                }

                if (valveMap.containsKey(dto.getValveCode())) {
                    dto.setValveNum(String.valueOf(valveMap.get(dto.getValveCode())));
                }
            }
            List<ReportVO> listVO = BeanUtil.copyToList(list, ReportVO.class);
            return getDataTable(list, listVO);
        }


        if (isDate(reportVO.getCreateTime())) {
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName(getTableName(reportVO.getCreateTime()));
            String s = reportVO.getCreateTime().substring(2, 4) + reportVO.getCreateTime().substring(5, 7);
            return getTableDataInfo(reportDTO, s);
        } else if (reportVO.getCreateTime() == null || reportVO.getCreateTime().isEmpty()) {
            String today = DateUtil.today();
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName(getTableName(null));
            String s = today.substring(2, 4) + today.substring(5, 7);
            return getTableDataInfo(reportDTO, s);
        } else {
            TableDataInfo rspData = new TableDataInfo();
            rspData.setCode(0);
            rspData.setRows(null);
            rspData.setTotal(0);
            return rspData;
        }
    }

    private TableDataInfo getTableDataInfo(ReportDTO reportDTO, String s) {
        if (reportDTO.getCreateTime() == null || reportDTO.getCreateTime().isEmpty()) {
            String today = DateUtil.today();
            String substring = today.substring(0, 7);
            reportDTO.setCreateTime(substring);
            if (ObjectUtil.isEmpty(reportDTO.getStartTime())) {
                reportDTO.setStartTime(today + " 00:00:00");
            }else {
                reportDTO.setStartTime(reportDTO.getStartTime() + " 00:00:00");
            }
            if (ObjectUtil.isEmpty(reportDTO.getEndTime())) {
                reportDTO.setEndTime(today + " 23:59:59");
            }else {
                reportDTO.setEndTime(reportDTO.getEndTime() + " 23:59:59");
            }
        }
        String tableName = "mes_collect_other_" + s;
        /*          --------------------------- 新  -------------------------------------                  */
        reportDTO.setMesOtherTableName(tableName);
        List<ReportDTO> list = reportService.listReportY(reportDTO);
        /* ********** 添加角阀制造编号  ***************/
        Map<Object, Object> valveMap = new HashMap<>();


        String start = String.valueOf(Long.parseLong(s) - 3L);
        // 解析起始和结束YearMonth（数值格式）
        int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
        int startMonth = Integer.parseInt(start.substring(2));
        YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

        int endYear = Integer.parseInt(s.substring(0, 2)) + 2000;
        int endMonth = Integer.parseInt(s.substring(2));
        YearMonth endYearMonth = YearMonth.of(endYear, endMonth);
//                 确保结束月份是包含的（因为isAfter不包括结束月份本身）
//                 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)

        String pre = "http://qf.jsmszg.cn/";
        String vre = "http://";
        for (ReportDTO dto : list) {
            if (ObjectUtil.isNotEmpty(dto.getMesQrCode())) {
                String sendObj = ReportUtil.sendObj(dto.getMesQrCode());
                dto.setMesSendObject(sendObj);
            }
            if (ObjectUtil.isEmpty(dto.getSendObject()) && ObjectUtil.isNotEmpty(dto.getQrCode()) && dto.getQrCode().startsWith(vre)) {
                String sendObj = ReportUtil.sendObj(dto.getQrCode());
                dto.setSendObject(sendObj);
            }
            if (ObjectUtil.isEmpty(dto.getValveCode()) || !dto.getValveCode().startsWith(pre)) {
                continue;
            }
            /* 遍历方法 */
            YearMonth currentMonth = startYearMonth;
            while (!currentMonth.isAfter(endYearMonth)) {
                // 格式化输出为yyMM
                String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
                String queryTable = "mes_recept_valve_" + formattedMonth;
                if (DatabaseUtils.databaseUtils.existsTable(queryTable)) {
                    List<Map<String, Object>> mapList = jdbcTemplate
                            .queryForList("select valveNum from " + queryTable + " where shortCode = '" + dto.getValveCode() + "'");
                    if (ObjectUtil.isNotEmpty(mapList)) {
                        valveMap.put(dto.getValveCode(), mapList.get(0).get("valveNum"));
                        break;
                    }
                }
                currentMonth = currentMonth.plusMonths(1);
            }

            if (valveMap.containsKey(dto.getValveCode())) {
                dto.setValveNum(String.valueOf(valveMap.get(dto.getValveCode())));
            }
        }
        /*          --------------------------- 新  -------------------------------------                  */


        /*          --------------------------- 原  -------------------------------------                  */
//        List<CollectOtherDTO> collectOtherDTOListA1 = collectService.listByA1(tableName);
//        List<CollectOtherDTO> collectOtherDTOListA2 = collectService.listByA2(tableName);
//        Map<String, CollectOtherDTO> a1Map = collectOtherDTOListA1.stream().collect(Collectors.toMap(item -> item.getFieldValue(), item -> item, (k1, k2) -> k1));
//        Map<String, CollectOtherDTO> a2Map = collectOtherDTOListA2.stream().collect(Collectors.toMap(item -> item.getFieldValue(), item -> item, (k1, k2) -> k1));
//        List<Equipment> equipmentList = equipmentService.listEquName();
//        Map<String, Equipment> equMap = equipmentList.stream().collect(Collectors.toMap(item -> item.getEquCode(), item -> item, (k1, k2) -> k1));
//        String valveTableName = "mes_recept_valve_" + s;
//        String sql = "select valveNum, shortCode from " + valveTableName;
//        List<Map<String, Object>> valveList = jdbcTemplate.queryForList(sql);
//        Map<Object, Object> valveMap = valveList.stream().collect(Collectors.toMap(item -> item.get("shortCode"), item -> item.get("valveNum") == null?"":item.get("valveNum"), (k1, k2) -> k1));
//
//
//        list.forEach(item -> {
//            if (a1Map.containsKey(item.getBarCode())) {
//                item.setMesBarCode(a1Map.get(item.getBarCode()).getFieldValue());
//                item.setMesUpdateTime(a1Map.get(item.getBarCode()).getUpdateTime());
//                item.setMesCode(a1Map.get(item.getBarCode()).getMesCode());
//                item.setMesName(equMap.get(item.getMesCode()).getEquName());
//            }
//            if (a2Map.containsKey(item.getQrCode())) {
//                item.setMesQrCode(a2Map.get(item.getQrCode()).getFieldValue());
//                String sendObj = ReportUtil.sendObj(item.getMesQrCode());
//                item.setMesSendObject(sendObj);
//            }
//            if (valveMap.containsKey(item.getValveCode())) {
//                item.setValveNum(String.valueOf(valveMap.get(item.getValveCode())));
//            }
//        });
        /*          --------------------------- 原  -------------------------------------                  */


        List<ReportVO> listVO = BeanUtil.copyToList(list, ReportVO.class);
//        Date eTime = DateUtils.getNowDate();
//        long runMs = eTime.getTime() - sTime.getTime();
//
//        System.out.println(" 总共耗时：" + runMs + "毫秒");
        return getDataTable(list, listVO);
    }

    private List<ReportVO> getTableDataInfoList(ReportDTO reportDTO, String s) {
        if (reportDTO.getCreateTime() == null || reportDTO.getCreateTime().isEmpty()) {
            String today = DateUtil.today();
            String substring = today.substring(0, 7);
            reportDTO.setCreateTime(substring);
            if (ObjectUtil.isEmpty(reportDTO.getStartTime())) {
                reportDTO.setStartTime(today + " 00:00:00");
            }else {
                reportDTO.setStartTime(reportDTO.getStartTime() + " 00:00:00");
            }
            if (ObjectUtil.isEmpty(reportDTO.getEndTime())) {
                reportDTO.setEndTime(today + " 23:59:59");
            }else {
                reportDTO.setEndTime(reportDTO.getEndTime() + " 23:59:59");
            }
        }
        String tableName = "mes_collect_other_" + s;
        /*          --------------------------- 新  -------------------------------------                  */
        reportDTO.setMesOtherTableName(tableName);
        List<ReportDTO> list = reportService.listReportY(reportDTO);
        /* ********** 添加角阀制造编号  ***************/
        Map<Object, Object> valveMap = new HashMap<>();


        String start = String.valueOf(Long.parseLong(s) - 3L);
        // 解析起始和结束YearMonth（数值格式）
        int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
        int startMonth = Integer.parseInt(start.substring(2));
        YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

        int endYear = Integer.parseInt(s.substring(0, 2)) + 2000;
        int endMonth = Integer.parseInt(s.substring(2));
        YearMonth endYearMonth = YearMonth.of(endYear, endMonth);
//                 确保结束月份是包含的（因为isAfter不包括结束月份本身）
//                 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)

        String pre = "http://qf.jsmszg.cn/";
        String vre = "http://";
        for (ReportDTO dto : list) {
            if (ObjectUtil.isNotEmpty(dto.getMesQrCode())) {
                String sendObj = ReportUtil.sendObj(dto.getMesQrCode());
                dto.setMesSendObject(sendObj);
            }
            if (ObjectUtil.isEmpty(dto.getSendObject()) && ObjectUtil.isNotEmpty(dto.getQrCode()) && dto.getQrCode().startsWith(vre)) {
                String sendObj = ReportUtil.sendObj(dto.getQrCode());
                dto.setSendObject(sendObj);
            }
            if (ObjectUtil.isEmpty(dto.getValveCode()) || !dto.getValveCode().startsWith(pre)) {
                continue;
            }
            /* 遍历方法 */
            YearMonth currentMonth = startYearMonth;
            while (!currentMonth.isAfter(endYearMonth)) {
                // 格式化输出为yyMM
                String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
                String queryTable = "mes_recept_valve_" + formattedMonth;
                if (DatabaseUtils.databaseUtils.existsTable(queryTable)) {
                    List<Map<String, Object>> mapList = jdbcTemplate
                            .queryForList("select valveNum from " + queryTable + " where shortCode = '" + dto.getValveCode() + "'");
                    if (ObjectUtil.isNotEmpty(mapList)) {
                        valveMap.put(dto.getValveCode(), mapList.get(0).get("valveNum"));
                        break;
                    }
                }
                currentMonth = currentMonth.plusMonths(1);
            }

            if (valveMap.containsKey(dto.getValveCode())) {
                dto.setValveNum(String.valueOf(valveMap.get(dto.getValveCode())));
            }
        }
        /*          --------------------------- 新  -------------------------------------                  */


        /*          --------------------------- 原  -------------------------------------                  */
//        List<CollectOtherDTO> collectOtherDTOListA1 = collectService.listByA1(tableName);
//        List<CollectOtherDTO> collectOtherDTOListA2 = collectService.listByA2(tableName);
//        Map<String, CollectOtherDTO> a1Map = collectOtherDTOListA1.stream().collect(Collectors.toMap(item -> item.getFieldValue(), item -> item, (k1, k2) -> k1));
//        Map<String, CollectOtherDTO> a2Map = collectOtherDTOListA2.stream().collect(Collectors.toMap(item -> item.getFieldValue(), item -> item, (k1, k2) -> k1));
//        List<Equipment> equipmentList = equipmentService.listEquName();
//        Map<String, Equipment> equMap = equipmentList.stream().collect(Collectors.toMap(item -> item.getEquCode(), item -> item, (k1, k2) -> k1));
//        String valveTableName = "mes_recept_valve_" + s;
//        String sql = "select valveNum, shortCode from " + valveTableName;
//        List<Map<String, Object>> valveList = jdbcTemplate.queryForList(sql);
//        Map<Object, Object> valveMap = valveList.stream().collect(Collectors.toMap(item -> item.get("shortCode"), item -> item.get("valveNum") == null?"":item.get("valveNum"), (k1, k2) -> k1));
//
//
//        list.forEach(item -> {
//            if (a1Map.containsKey(item.getBarCode())) {
//                item.setMesBarCode(a1Map.get(item.getBarCode()).getFieldValue());
//                item.setMesUpdateTime(a1Map.get(item.getBarCode()).getUpdateTime());
//                item.setMesCode(a1Map.get(item.getBarCode()).getMesCode());
//                item.setMesName(equMap.get(item.getMesCode()).getEquName());
//            }
//            if (a2Map.containsKey(item.getQrCode())) {
//                item.setMesQrCode(a2Map.get(item.getQrCode()).getFieldValue());
//                String sendObj = ReportUtil.sendObj(item.getMesQrCode());
//                item.setMesSendObject(sendObj);
//            }
//            if (valveMap.containsKey(item.getValveCode())) {
//                item.setValveNum(String.valueOf(valveMap.get(item.getValveCode())));
//            }
//        });
        /*          --------------------------- 原  -------------------------------------                  */


        List<ReportVO> listVO = BeanUtil.copyToList(list, ReportVO.class);
//        Date eTime = DateUtils.getNowDate();
//        long runMs = eTime.getTime() - sTime.getTime();
//
//        System.out.println(" 总共耗时：" + runMs + "毫秒");
        return listVO;
    }

    @ResponseBody
    @RequestMapping("/listReportN")
    public TableDataInfo listReportN(ReportVO reportVO) {
        startPage();
        if (isDate(reportVO.getCreateTime())) {
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName(getTableName(reportVO.getCreateTime()));
            return getDataTable(BeanUtil.copyToList(reportService.listReportN(reportDTO), ReportVO.class));
        } else if (reportVO.getCreateTime() == null || reportVO.getCreateTime().isEmpty()) {
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName(getTableName(null));
            return getDataTable(BeanUtil.copyToList(reportService.listReportN(reportDTO), ReportVO.class));
        } else {
            TableDataInfo rspData = new TableDataInfo();
            rspData.setCode(0);
            rspData.setRows(null);
            rspData.setTotal(0);
            return rspData;
        }
    }

    @ResponseBody
    @RequestMapping("/listReportIsRepeat")
    public TableDataInfo listReportIsRepeat(ReportVO reportVO) {
        startPage();
        if (isDate(reportVO.getCreateTime())) {
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName(getTableName(reportVO.getCreateTime()));
            return getDataTable(BeanUtil.copyToList(reportService.listReportIsRepeat(reportDTO), ReportVO.class));
        } else if (reportVO.getCreateTime() == null || reportVO.getCreateTime().isEmpty()) {
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName(getTableName(null));
            return getDataTable(BeanUtil.copyToList(reportService.listReportIsRepeat(reportDTO), ReportVO.class));
        } else {
            TableDataInfo rspData = new TableDataInfo();
            rspData.setCode(0);
            rspData.setRows(null);
            rspData.setTotal(0);
            return rspData;
        }
    }

    @Log(title = "上传设备数据导出", businessType = BusinessType.EXPORT)
    @GetMapping("/exportData")
    @ResponseBody
    public AjaxResult exportData(String sendObject, String startTime, String endTime) {
        ReportDTO reportDTO = new ReportDTO();
        if (startTime == null || startTime.isEmpty()) {
            startTime = DateUtil.today();
        }
        reportDTO.setTableName(getTableName(startTime));
        reportDTO.setMesTableName("mes_collect_base_" + startTime.substring(2, 4) + startTime.substring(5, 7));
        reportDTO.setMesOtherTableName("mes_collect_other_" + startTime.substring(2, 4) + startTime.substring(5, 7));
        if (sendObject != null && !sendObject.isEmpty()) {
            String sql = "select verify_url as url from mes_recept_verify_url where name = ?";
            List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql, sendObject);
            reportDTO.setSendObject(maps.get(0).get("url").toString());
        }
        if (startTime != null && !startTime.isEmpty()) {
            reportDTO.setStartTime(startTime);
            reportDTO.setEndTime(endTime);
        }
        List<ReportDTO> list = reportService.exportList(reportDTO);
        list.forEach(item -> {
            if (ObjectUtil.isNotEmpty(item.getMesQrCode())) {
                String sendObj = ReportUtil.sendObj(item.getMesQrCode());
                item.setMesSendObject(sendObj);
            }
        });
        ExcelUtil<ReportDTO> util = new ExcelUtil<ReportDTO>(ReportDTO.class);
        return util.exportExcel(list, "匹配数据导出");
    }



    @PostMapping("/exportDataNew")
    @ResponseBody
    public AjaxResult exportDataNew(ReportVO reportVO) {
        // 跨月查询
        if (!ObjectUtil.isEmpty(reportVO.getStartTime()) && !ObjectUtil.equal(reportVO.getStartTime().substring(0,7), reportVO.getEndTime().substring(0,7))) {
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName1(getTableName(reportVO.getStartTime()));
            reportDTO.setTableName(getTableName(reportVO.getEndTime()));

            String s1 = reportVO.getStartTime().substring(2, 4) + reportVO.getStartTime().substring(5, 7);
            String s = reportVO.getEndTime().substring(2, 4) + reportVO.getEndTime().substring(5, 7);
            reportDTO.setMesOtherTableName("mes_collect_other_" + s);
            reportDTO.setMesOtherTableName1("mes_collect_other_" + s1);
            List<ReportDTO> list = reportService.listReportByTime(reportDTO);
            /* ********** 添加角阀制造编号  ***************/
            Map<Object, Object> valveMap = new HashMap<>();
            String start = String.valueOf(Long.parseLong(s) - 3L);
            // 解析起始和结束YearMonth（数值格式）
            int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
            int startMonth = Integer.parseInt(start.substring(2));
            YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

            int endYear = Integer.parseInt(s.substring(0, 2)) + 2000;
            int endMonth = Integer.parseInt(s.substring(2));
            YearMonth endYearMonth = YearMonth.of(endYear, endMonth);
//                 确保结束月份是包含的（因为isAfter不包括结束月份本身）
//                 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)
            String pre = "http://qf.jsmszg.cn/";
            String vre = "http://";
            for (ReportDTO dto : list) {
                if (ObjectUtil.isNotEmpty(dto.getMesQrCode())) {
                    String sendObj = ReportUtil.sendObj(dto.getMesQrCode());
                    dto.setMesSendObject(sendObj);
                }
                if (ObjectUtil.isEmpty(dto.getSendObject()) && ObjectUtil.isNotEmpty(dto.getQrCode()) && dto.getQrCode().startsWith(vre)) {
                    String sendObj = ReportUtil.sendObj(dto.getQrCode());
                    dto.setSendObject(sendObj);
                }
                if (ObjectUtil.isEmpty(dto.getValveCode()) || !dto.getValveCode().startsWith(pre)) {
                    continue;
                }
                /* 遍历方法 */
                YearMonth currentMonth = startYearMonth;
                while (!currentMonth.isAfter(endYearMonth)) {
                    // 格式化输出为yyMM
                    String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
                    String queryTable = "mes_recept_valve_" + formattedMonth;
                    if (DatabaseUtils.databaseUtils.existsTable(queryTable)) {
                        List<Map<String, Object>> mapList = jdbcTemplate
                                .queryForList("select valveNum from " + queryTable + " where shortCode = '" + dto.getValveCode() + "'");
                        if (ObjectUtil.isNotEmpty(mapList)) {
                            valveMap.put(dto.getValveCode(), mapList.get(0).get("valveNum"));
                            break;
                        }
                    }
                    currentMonth = currentMonth.plusMonths(1);
                }

                if (valveMap.containsKey(dto.getValveCode())) {
                    dto.setValveNum(String.valueOf(valveMap.get(dto.getValveCode())));
                }
            }
            List<ReportVO> listVO = BeanUtil.copyToList(list, ReportVO.class);
            ExcelUtil<ReportVO> util = new ExcelUtil<ReportVO>(ReportVO.class);
            return util.exportExcel(listVO, "匹配数据导出");
        }
        if (isDate(reportVO.getCreateTime())) {
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName(getTableName(reportVO.getCreateTime()));
            String s = reportVO.getCreateTime().substring(2, 4) + reportVO.getCreateTime().substring(5, 7);
            List<ReportVO> tableDataInfoList = this.getTableDataInfoList(reportDTO, s);
            ExcelUtil<ReportVO> util = new ExcelUtil<ReportVO>(ReportVO.class);
            return util.exportExcel(tableDataInfoList, "匹配数据导出");
        } else if (reportVO.getCreateTime() == null || reportVO.getCreateTime().isEmpty()) {
            String today = DateUtil.today();
            ReportDTO reportDTO = BeanUtil.copyProperties(reportVO, ReportDTO.class);
            reportDTO.setTableName(getTableName(null));
            String s = today.substring(2, 4) + today.substring(5, 7);
            List<ReportVO> tableDataInfoList = this.getTableDataInfoList(reportDTO, s);
            ExcelUtil<ReportVO> util = new ExcelUtil<ReportVO>(ReportVO.class);
            return util.exportExcel(tableDataInfoList, "匹配数据导出");
        } else {
            TableDataInfo rspData = new TableDataInfo();
            rspData.setCode(0);
            rspData.setRows(null);
            rspData.setTotal(0);
            ExcelUtil<ReportVO> util = new ExcelUtil<ReportVO>(ReportVO.class);
            return util.exportExcel(null, "匹配数据导出");
        }

    }

    private String getTableName(String createTime) {
        if (createTime != null && !createTime.isEmpty()) {
            return "mes_recept_image_" + createTime.substring(2, 4) + createTime.substring(5, 7);
        } else {
            String today = DateUtil.today();
            return "mes_recept_image_" + today.substring(2, 4) + today.substring(5, 7);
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


}
