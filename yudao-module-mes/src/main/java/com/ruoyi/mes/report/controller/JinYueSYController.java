package com.ruoyi.mes.report.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.PageDomain;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.report.domain.dto.JinYueSYDTO;
import com.ruoyi.mes.report.domain.po.QREqu;
import com.ruoyi.mes.report.domain.vo.JinYueVO;
import com.ruoyi.mes.report.service.JinYueSYService;
import com.ruoyi.mes.report.service.QREquService;
import com.ruoyi.mes.report.util.ReportUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Created by FanXY on 2024/9/12
 */
@Controller
@RequestMapping("/mes/report/jinYueSY")
@RequiredArgsConstructor
public class JinYueSYController extends BaseController {

    private final JinYueSYService syService;
    private final JdbcTemplate jdbcTemplate;
    private final QREquService qrEquService;

    private String prefix = "mes/report/jinyueSY";

    @GetMapping("")
    public String index() {
        return prefix + "/view";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(JinYueSYDTO syDTO) {
        startPage();
        if (!"1".equals(syDTO.getIsRepeat())) {
            JinYueSYDTO jinYueDTO = new JinYueSYDTO();
            BeanUtil.copyProperties(syDTO, jinYueDTO);
            if (syDTO.getStartTime() != null && syDTO.getEndTime() != null
                    && !syDTO.getStartTime().isEmpty() && !syDTO.getEndTime().isEmpty()
                    && !syDTO.getStartTime().substring(0, 7).equals(syDTO.getEndTime().substring(0, 7))) {
                List<JinYueSYDTO> list = new ArrayList<>();
                String startTime = syDTO.getStartTime();
                String endTime = syDTO.getEndTime();
                String start = startTime.substring(2, 4) + startTime.substring(5, 7);
                String end = endTime.substring(2, 4) + endTime.substring(5, 7);
                // 解析起始和结束YearMonth（数值格式）
                int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
                int startMonth = Integer.parseInt(start.substring(2));
                YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

                int endYear = Integer.parseInt(end.substring(0, 2)) + 2000;
                int endMonth = Integer.parseInt(end.substring(2));

                // 确保结束月份是包含的（因为isAfter不包括结束月份本身）
                // 如果需要不包含结束月份，可将条件改为
                YearMonth currentMonth = YearMonth.of(endYear, endMonth);
                YearMonth endYearMonth = YearMonth.of(endYear, endMonth);
                List<JinYueSYDTO> dtoList = new ArrayList<>();
                while (!currentMonth.isBefore(startYearMonth)) {
                    JinYueSYDTO newJYDto = new JinYueSYDTO();
                    BeanUtil.copyProperties(syDTO, newJYDto);
                    // 格式化输出为yyMM
                    String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
                    String queryTable = "mes_recept_image_sy_" + formattedMonth;
                    if (currentMonth.toString().equals(startYearMonth.toString())) {// 开始月份
                        Date parse = DateUtil.parse(startTime, "yyyy-MM-dd HH:mm:ss");
                        newJYDto.setEndTime(String.valueOf(DateUtil.endOfMonth(parse)));
                    }else if (currentMonth.toString().equals(endYearMonth.toString())) { // 结束月份
                        Date parse = DateUtil.parse(endTime, "yyyy-MM-dd HH:mm:ss");
                        newJYDto.setStartTime(String.valueOf(DateUtil.beginOfMonth(parse)));
                    }else {// 中间月份
                        LocalDate localDate = currentMonth.atDay(1);
                        Date from = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
                        DateTime st = DateUtil.beginOfMonth(from);
                        newJYDto.setStartTime(String.valueOf(st));
                        DateTime et = DateUtil.endOfMonth(from);
                        newJYDto.setEndTime(String.valueOf(et));
                    }
                    newJYDto.setTableName(queryTable);
                    dtoList.add(newJYDto);
                    currentMonth = currentMonth.minusMonths(1);// 倒序，减一
                }

                List<JinYueSYDTO> dtoList1 = syService.listJinYueNextMonth(dtoList);
                ReportUtil.convertEquCode(dtoList1);
                return getDataTable(dtoList1);
            } else {
                if (!ObjectUtil.isEmpty(jinYueDTO.getCreateTime())) {
                    if (!ObjectUtil.isEmpty(jinYueDTO.getStartTime()) && !ObjectUtil.isEmpty(jinYueDTO.getEndTime())) {
                        jinYueDTO.setStartTime("");
                        jinYueDTO.setEndTime("");
                    }
                    jinYueDTO.setTableName(getTableName(jinYueDTO.getCreateTime()));
                    List<JinYueSYDTO> list = syService.listJinYueDESC(jinYueDTO);
                    ReportUtil.convertEquCode(list);
                    return getDataTable(list);
                }
                if (jinYueDTO.getStartTime() == null || jinYueDTO.getEndTime() == null || jinYueDTO.getStartTime().isEmpty() || jinYueDTO.getEndTime().isEmpty()) {
                    DateTime date = DateUtil.date();
                    String startTime = DateUtil.format(DateUtil.beginOfMonth(date), "yyyy-MM-dd " + "00:00:00");
                    String endTime = DateUtil.format(date, "yyyy-MM-dd " + "23:59:59");
                    jinYueDTO.setStartTime(startTime);
                    jinYueDTO.setEndTime(endTime);
                }
                jinYueDTO.setTableName(getTableName(syDTO.getStartTime()));
                List<JinYueSYDTO> list = syService.listJinYueDESC(jinYueDTO);
                ReportUtil.convertEquCode(list);
                return getDataTable(list);
            }
        } else {
            JinYueSYDTO jinYueDTO = new JinYueSYDTO();
            BeanUtil.copyProperties(syDTO, jinYueDTO);
            if (syDTO.getStartTime() != null && syDTO.getEndTime() != null
                    && !syDTO.getStartTime().isEmpty() && !syDTO.getEndTime().isEmpty()
                    && !syDTO.getStartTime().substring(0, 7).equals(syDTO.getEndTime().substring(0, 7))) {
                List<JinYueSYDTO> list = new ArrayList<>();
                String startTime = syDTO.getStartTime();
                String endTime = syDTO.getEndTime();
                String start = startTime.substring(2, 4) + startTime.substring(5, 7);
                String end = endTime.substring(2, 4) + endTime.substring(5, 7);
                // 解析起始和结束YearMonth（数值格式）
                int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
                int startMonth = Integer.parseInt(start.substring(2));
                YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

                int endYear = Integer.parseInt(end.substring(0, 2)) + 2000;
                int endMonth = Integer.parseInt(end.substring(2));

                // 确保结束月份是包含的（因为isAfter不包括结束月份本身）
                // 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)
                YearMonth currentMonth = YearMonth.of(endYear, endMonth);
                while (!currentMonth.isBefore(startYearMonth)) {
                    // 格式化输出为yyMM
                    String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
                    String queryTable = "mes_recept_image_sy_" + formattedMonth;
                    jinYueDTO.setTableName(queryTable);
                    list.addAll(syService.listJinYue(jinYueDTO));
                    currentMonth = currentMonth.minusMonths(1);
                }


                /*分页处理*/
                PageDomain pageDomain = TableSupport.buildPageRequest();
                Integer pageNum = pageDomain.getPageNum();
                Integer pageSize = pageDomain.getPageSize();
                int total = list.size();
                int startIndex = (pageNum - 1) * pageSize;
                int endIndex = Math.min(startIndex + pageSize, list.size());
                List<JinYueSYDTO> pageData = list.subList(startIndex, endIndex);
                ReportUtil.convertEquCode(pageData);
                TableDataInfo tableDataInfo = new TableDataInfo();
                tableDataInfo.setCode(0);
                tableDataInfo.setRows(pageData);
                tableDataInfo.setTotal(total);
                return tableDataInfo;
            } else {
                jinYueDTO.setTableName(getTableName(syDTO.getStartTime()));
                List<JinYueSYDTO> list = syService.listJinYue(jinYueDTO);
                ReportUtil.convertEquCode(list);
                return getDataTable(list);
            }
        }
    }




    @GetMapping("getOne/{id}/createTime/{createTime}")
    @ResponseBody
    public AjaxResult getOne(@PathVariable("id") Long id, @PathVariable("createTime") String createTime) {
        JinYueSYDTO jinYue = syService.getJinYue(id, getTableName(createTime));
        return AjaxResult.success(jinYue);
    }

    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    @GetMapping("/queryRepeat/{emptyCode}")
    public String queryRepeat(@PathVariable("emptyCode") String emptyCode, ModelMap mmap) {
        mmap.put("emptyCode", emptyCode);
        return prefix + "/queryRepeat";
    }

    @PostMapping("/queryRepeat")
    @ResponseBody
    public TableDataInfo queryRepeat(String emptyCode) {
        return getDataTable(syService.getRepeatList(emptyCode));
    }

    @PostMapping("/add")
    @ResponseBody
    public AjaxResult add(JinYueVO jinYueVO) {

        String sql = "select emptyCode from {} where emptyCode = ?";
        String time = DateUtil.today();
        String start = "2409";
        String end = time.substring(2, 4) + time.substring(5, 7);
        // 解析起始和结束YearMonth（数值格式）
        int startYear = Integer.parseInt(start.substring(0, 2)) + 2000;
        int startMonth = Integer.parseInt(start.substring(2));
        YearMonth startYearMonth = YearMonth.of(startYear, startMonth);

        int endYear = Integer.parseInt(end.substring(0, 2)) + 2000;
        int endMonth = Integer.parseInt(end.substring(2));
        YearMonth endYearMonth = YearMonth.of(endYear, endMonth);

        // 确保结束月份是包含的（因为isAfter不包括结束月份本身）
        // 如果需要不包含结束月份，可以将条件改为 !currentMonth.isEqual(endYearMonth)
        YearMonth currentMonth = startYearMonth;
        while (!currentMonth.isAfter(endYearMonth)) {
            // 格式化输出为yyMM
            String formattedMonth = String.format("%02d%02d", currentMonth.getYear() - 2000, currentMonth.getMonthValue());
            String queryTable = "mes_recept_image_sy_" + formattedMonth;
            String format = StringUtils.format(sql, queryTable);
            if (jdbcTemplate.queryForList(format, jinYueVO.getEmptyCode()).size() > 0) {
                return AjaxResult.error("镂空码已存在");
            }
            currentMonth = currentMonth.plusMonths(1);
        }
        JinYueSYDTO jinYueDTO = BeanUtil.copyProperties(jinYueVO, JinYueSYDTO.class);
        jinYueDTO.setTableName(getTableName(null));
        jinYueDTO.setCreateTime(DateUtil.now());
        return toAjax(syService.addJinYue(jinYueDTO));
    }

    @GetMapping("/edit/{id}/createTime/{createTime}")
    public String edit(@PathVariable("id") Long id, @PathVariable("createTime") String createTime, ModelMap mmap) {
        JinYueSYDTO jinYue = syService.getJinYue(id, getTableName(createTime));
        mmap.put("jinYue", jinYue);
        return prefix + "/edit";
    }

    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult edit(JinYueVO jinYueVO) {
        JinYueSYDTO jinYueDTO = BeanUtil.copyProperties(jinYueVO, JinYueSYDTO.class);
        jinYueDTO.setTableName(getTableName(jinYueVO.getCreateTime()));
        return toAjax(syService.updateJinYue(jinYueDTO));
    }

    private String getTableName(String createTime) {
        if (createTime == null || createTime.isEmpty()) {
            String today = DateUtil.today();
            return "mes_recept_image_sy_" + today.substring(2, 4) + today.substring(5, 7);
        } else {
            return "mes_recept_image_sy_" + createTime.substring(2, 4) + createTime.substring(5, 7);
        }
    }

    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate() {
        ExcelUtil<JinYueSYDTO> util = new ExcelUtil<JinYueSYDTO>(JinYueSYDTO.class);
        return util.importTemplateExcel("上传设备数据修改导入模板");
    }

    @Log(title = "上传设备修改数据导入", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<JinYueSYDTO> util = new ExcelUtil<JinYueSYDTO>(JinYueSYDTO.class);
        List<JinYueSYDTO> userList = util.importExcel(file.getInputStream());
        userList.forEach(item -> item.setTableName(getTableName(DateUtil.today())));
        String message = syService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    @Log(title = "上传设备数据导出", businessType = BusinessType.EXPORT)
    @GetMapping("/exportData")
    @ResponseBody
    public AjaxResult exportData(String createTime) {
        JinYueSYDTO jinYueDTO = new JinYueSYDTO();
        jinYueDTO.setCreateTime(createTime);
        jinYueDTO.setTableName(getTableName(createTime));
        List<JinYueSYDTO> list = syService.listJinYue(jinYueDTO);
        ExcelUtil<JinYueSYDTO> util = new ExcelUtil<JinYueSYDTO>(JinYueSYDTO.class);
        return util.exportExcel(list, "上传水压设备数据导出");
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
        return toAjax(syService.deleteJinYue(id, getTableName(createTime)));
    }

    @GetMapping("image/{id}/createTime/{createTime}")
    public String image(@PathVariable("id") Long id, @PathVariable("createTime") String createTime, ModelMap mmap) {
        JinYueSYDTO jinYueDTO = syService.getJinYue(id, getTableName(createTime));
        mmap.put("jinYue", jinYueDTO);
        return prefix + "/image";
    }

}
