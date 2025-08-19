package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.SpotcheckRepairReport;
import com.ruoyi.mes.equipment.service.SpotcheckRepairReportService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@Controller
@RequestMapping("/mes/equ/spotcheckRepairReport")
public class SpotcheckRepairReportController extends BaseController {

    private String prefix = "mes/equipment/spotcheckRepairReport";

    @Autowired
    private SpotcheckRepairReportService spotcheckRepairReportService;

    @GetMapping()
    public String spotcheckRepairReport() {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:spotcheckRepairReport:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(SpotcheckRepairReport spotcheckRepairReport) {
        startPage();
        Map<String, Object> params = spotcheckRepairReport.getParams();
        params.put("loginName", getLoginName());
        List<SpotcheckRepairReport> list = spotcheckRepairReportService.selectSpotcheckRepairReportList(spotcheckRepairReport);
        return getDataTable(list);
    }


    /**
     * 新增公告
     */
    @GetMapping("/add")
    public String add(ModelMap mmap) {
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        return prefix + "/add";
    }

    /**
     * 新增保存公告
     */
    @RequiresPermissions("mes:spotcheckRepairReport:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated SpotcheckRepairReport spotcheckRepairReport) {
        spotcheckRepairReport.setCreateBy(getLoginName());
        return toAjax(spotcheckRepairReportService.insertSelective(spotcheckRepairReport));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        SpotcheckRepairReport spotcheckRepairReport = spotcheckRepairReportService.selectByPrimaryKey(id);
        mmap.put("spotcheckRepairReport", spotcheckRepairReport);
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:spotcheckRepairReport:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated SpotcheckRepairReport spotcheckRepairReport)
    {
        spotcheckRepairReport.setUpdateBy(getLoginName());
        return toAjax(spotcheckRepairReportService.updateByPrimaryKeySelective(spotcheckRepairReport));
    }
    /**
     * 公告详情
     */
//    @GetMapping("/detail/{id}")
//    public String detail(@PathVariable("id") Long id, ModelMap mmap)
//    {
//        mmap.put("spotCheck", spotcheckConfigService.deleteByPrimaryKey(id.intValue()));
//        return prefix + "/detail";
//    }

    /**
     * 删除公告
     */
    @RequiresPermissions("mes:spotcheckRepairReport:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(spotcheckRepairReportService.deleteByPrimaryKey(ids));
    }



}
