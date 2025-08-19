package com.ruoyi.mes.check.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.check.domain.MesCheckLog;
import com.ruoyi.mes.check.service.IMesCheckLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 任务日志Controller
 * 
 * @author robin
 * @date 2023-03-27
 */
@Controller
@RequestMapping("/mes/work/check/log")
public class MesCheckLogController extends BaseController
{
    private String prefix = "mes/work/task/log";

    @Autowired
    private IMesCheckLogService mesCheckLogService;

    @GetMapping()
    public String log()
    {
        return prefix + "/view";
    }

    /**
     * 查询任务日志列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckLog mesCheckLog)
    {
        startPage();
        List<MesCheckLog> list = mesCheckLogService.selectMesCheckLogList(mesCheckLog);
        return getDataTable(list);
    }

    /**
     * 导出任务日志列表
     */
    @Log(title = "任务日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCheckLog mesCheckLog)
    {
        List<MesCheckLog> list = mesCheckLogService.selectMesCheckLogList(mesCheckLog);
        ExcelUtil<MesCheckLog> util = new ExcelUtil<MesCheckLog>(MesCheckLog.class);
        return util.exportExcel(list, "任务日志数据");
    }

    /**
     * 新增任务日志
     */
    @GetMapping("/add/{taskId}")
    public String add(@PathVariable("taskId") String taskId, ModelMap mmap)
    {
        mmap.put("taskId", taskId);
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        mmap.put("loginName", ShiroUtils.getSysUser().getLoginName());


        return prefix + "/add";
    }

    /**
     * 新增保存任务日志
     */
    @Log(title = "任务日志", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheckLog mesCheckLog)
    {
        return toAjax(mesCheckLogService.insertMesCheckLog(mesCheckLog));
    }

    /**
     * 修改任务日志
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheckLog mesCheckLog = mesCheckLogService.selectMesCheckLogById(id);
        mmap.put("mesCheckLog", mesCheckLog);
        return prefix + "/edit";
    }

    /**
     * 修改保存任务日志
     */
    @Log(title = "任务日志", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheckLog mesCheckLog)
    {
        return toAjax(mesCheckLogService.updateMesCheckLog(mesCheckLog));
    }

    /**
     * 删除任务日志
     */
    @Log(title = "任务日志", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckLogService.deleteMesCheckLogByIds(ids));
    }
}
