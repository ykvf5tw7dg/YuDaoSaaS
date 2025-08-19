package com.ruoyi.mes.equlog.controller;

import java.util.List;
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
import com.ruoyi.mes.equlog.domain.MesCollectTaskLog;
import com.ruoyi.mes.equlog.service.IMesCollectTaskLogService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采集任务日志Controller
 * 
 * @author robin
 * @date 2023-04-27
 */
@Controller
@RequestMapping("/mes/equlog")
public class MesCollectTaskLogController extends BaseController
{
    private String prefix = "mes/equlog";

    @Autowired
    private IMesCollectTaskLogService mesCollectTaskLogService;

    //@RequiresPermissions("mes:equlog:view")
    @GetMapping()
    public String equlog()
    {
        return prefix + "/view";
    }

    /**
     * 查询采集任务日志列表
     */
    //@RequiresPermissions("mes:equlog:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCollectTaskLog mesCollectTaskLog)
    {
        startPage();
        List<MesCollectTaskLog> list = mesCollectTaskLogService.selectMesCollectTaskLogList(mesCollectTaskLog);
        return getDataTable(list);
    }

    /**
     * 导出采集任务日志列表
     */
    @RequiresPermissions("mes:equlog:export")
    @Log(title = "采集任务日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCollectTaskLog mesCollectTaskLog)
    {
        List<MesCollectTaskLog> list = mesCollectTaskLogService.selectMesCollectTaskLogList(mesCollectTaskLog);
        ExcelUtil<MesCollectTaskLog> util = new ExcelUtil<MesCollectTaskLog>(MesCollectTaskLog.class);
        return util.exportExcel(list, "采集任务日志数据");
    }

    /**
     * 新增采集任务日志
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存采集任务日志
     */
    @RequiresPermissions("mes:equlog:add")
    @Log(title = "采集任务日志", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCollectTaskLog mesCollectTaskLog)
    {
        return toAjax(mesCollectTaskLogService.insertMesCollectTaskLog(mesCollectTaskLog));
    }

    /**
     * 修改采集任务日志
     */
    @RequiresPermissions("mes:equlog:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCollectTaskLog mesCollectTaskLog = mesCollectTaskLogService.selectMesCollectTaskLogById(id);
        mmap.put("mesCollectTaskLog", mesCollectTaskLog);
        return prefix + "/edit";
    }

    /**
     * 修改保存采集任务日志
     */
    @RequiresPermissions("mes:equlog:edit")
    @Log(title = "采集任务日志", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCollectTaskLog mesCollectTaskLog)
    {
        return toAjax(mesCollectTaskLogService.updateMesCollectTaskLog(mesCollectTaskLog));
    }

    /**
     * 删除采集任务日志
     */
    @RequiresPermissions("mes:equlog:remove")
    @Log(title = "采集任务日志", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCollectTaskLogService.deleteMesCollectTaskLogByIds(ids));
    }
}
