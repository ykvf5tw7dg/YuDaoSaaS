package com.ruoyi.mes.task.controller;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.utils.ShiroUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.task.domain.MesTaskLog;
import com.ruoyi.mes.task.service.IMesTaskLogService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 任务日志Controller
 * 
 * @author robin
 * @date 2023-03-27
 */
@Controller
@RequestMapping("/mes/work/task/log")
public class MesTaskLogController extends BaseController
{
    private String prefix = "mes/work/task/log";

    @Autowired
    private IMesTaskLogService mesTaskLogService;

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
    public TableDataInfo list(MesTaskLog mesTaskLog)
    {
        startPage();
        Map<String,Object> params=mesTaskLog.getParams();
        params.put("loginName",getLoginName());
        List<MesTaskLog> list = mesTaskLogService.selectMesTaskLogList(mesTaskLog);
        return getDataTable(list);
    }

    /**
     * 导出任务日志列表
     */
    @Log(title = "任务日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesTaskLog mesTaskLog)
    {
        List<MesTaskLog> list = mesTaskLogService.selectMesTaskLogList(mesTaskLog);
        ExcelUtil<MesTaskLog> util = new ExcelUtil<MesTaskLog>(MesTaskLog.class);
        return util.exportExcel(list, "任务日志数据");
    }

    /**
     * 新增任务日志
     */
    @GetMapping("/add/{taskId}/{equCode}/{orderCode}")
    public String add(@PathVariable("taskId") String taskId,@PathVariable("equCode") String equCode,@PathVariable("orderCode") String orderCode, ModelMap mmap)
    {
        mmap.put("taskId", taskId);
        mmap.put("equCode", equCode);
        mmap.put("orderCode", orderCode);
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
    public AjaxResult addSave(MesTaskLog mesTaskLog)
    {
        return toAjax(mesTaskLogService.insertMesTaskLog(mesTaskLog));
    }

    /**
     * 修改任务日志
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesTaskLog mesTaskLog = mesTaskLogService.selectMesTaskLogById(id);
        mmap.put("mesTaskLog", mesTaskLog);
        return prefix + "/edit";
    }

    /**
     * 修改保存任务日志
     */
    @Log(title = "任务日志", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesTaskLog mesTaskLog)
    {
        return toAjax(mesTaskLogService.updateMesTaskLog(mesTaskLog));
    }

    /**
     * 删除任务日志
     */
    @Log(title = "任务日志", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesTaskLogService.deleteMesTaskLogByIds(ids));
    }
}
