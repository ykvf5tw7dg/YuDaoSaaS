package com.ruoyi.mes.check.controller;

import java.util.List;

import com.ruoyi.mes.task.service.IMesTaskService;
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
import com.ruoyi.mes.check.domain.MesCheckCraft;
import com.ruoyi.mes.check.service.IMesCheckCraftService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 工序巡检Controller
 * 
 * @author robin
 * @date 2022-12-23
 */
@Controller
@RequestMapping("/mes/check/craft")
public class MesCheckCraftController extends BaseController
{
    private String prefix = "mes/check/craft";

    @Autowired
    private IMesCheckCraftService mesCheckCraftService;
    @Autowired
    private IMesTaskService mesTaskService;

    @RequiresPermissions("mes:check:craft:view")
    @GetMapping("/{id}")
    public String craft(@PathVariable("id") String id, ModelMap mmap)
    {
        mmap.put("checkTypeCode", id);
        return prefix + "/view";
    }
    @GetMapping("/editCheckResult")
    public String editCheckResult()
    {
        return prefix + "/editCheckResult";
    }

    /**
     * 查询工序巡检列表
     */
    @RequiresPermissions("mes:check:craft:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckCraft mesCheckCraft)
    {
        startPage();
        List<MesCheckCraft> list = mesCheckCraftService.selectMesCheckCraftList(mesCheckCraft);
        return getDataTable(list);
    }

    /**
     * 导出工序巡检列表
     */
    @RequiresPermissions("mes:check:craft:export")
    @Log(title = "工序巡检", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCheckCraft mesCheckCraft)
    {
        List<MesCheckCraft> list = mesCheckCraftService.selectMesCheckCraftList(mesCheckCraft);
        ExcelUtil<MesCheckCraft> util = new ExcelUtil<MesCheckCraft>(MesCheckCraft.class);
        return util.exportExcel(list, "工序巡检数据");
    }

    /**
     * 新增工序巡检
     */
    @GetMapping("/add/{id}")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存工序巡检
     */
    @RequiresPermissions("mes:check:craft:add")
    @Log(title = "工序巡检", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheckCraft mesCheckCraft)
    {
        return toAjax(mesCheckCraftService.insertMesCheckCraft(mesCheckCraft));
    }

    /**
     * 修改工序巡检
     */
    @RequiresPermissions("mes:check:craft:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheckCraft mesCheckCraft = mesCheckCraftService.selectMesCheckCraftById(id);
        mesCheckCraft.setMesTask(mesTaskService.selectMesTaskById(Long.valueOf(mesCheckCraft.getTaskCode())));
        mmap.put("mesCheckCraft", mesCheckCraft);
        return prefix + "/edit";
    }

    /**
     * 修改保存工序巡检
     */
    @RequiresPermissions("mes:check:craft:edit")
    @Log(title = "工序巡检", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheckCraft mesCheckCraft)
    {
        return toAjax(mesCheckCraftService.updateMesCheckCraft(mesCheckCraft));
    }

    /**
     * 删除工序巡检
     */
    @RequiresPermissions("mes:check:craft:remove")
    @Log(title = "工序巡检", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckCraftService.deleteMesCheckCraftByIds(ids));
    }
}
