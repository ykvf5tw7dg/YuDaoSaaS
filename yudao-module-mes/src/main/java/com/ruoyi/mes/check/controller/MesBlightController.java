package com.ruoyi.mes.check.controller;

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
import com.ruoyi.mes.check.domain.MesBlight;
import com.ruoyi.mes.check.service.IMesBlightService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 不良影响Controller
 * 
 * @author robin
 * @date 2022-12-08
 */
@Controller
@RequestMapping("/mes/check/blight")
public class MesBlightController extends BaseController
{
    private String prefix = "mes/check/blight";

    @Autowired
    private IMesBlightService mesBlightService;

    @RequiresPermissions("mes:check:blight:view")
    @GetMapping()
    public String blight()
    {
        return prefix + "/view";
    }

    /**
     * 查询不良影响列表
     */
    @RequiresPermissions("mes:check:blight:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesBlight mesBlight)
    {
        startPage();
        List<MesBlight> list = mesBlightService.selectMesBlightList(mesBlight);
        return getDataTable(list);
    }

    /**
     * 导出不良影响列表
     */
    @RequiresPermissions("mes:check:blight:export")
    @Log(title = "不良影响", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesBlight mesBlight)
    {
        List<MesBlight> list = mesBlightService.selectMesBlightList(mesBlight);
        ExcelUtil<MesBlight> util = new ExcelUtil<MesBlight>(MesBlight.class);
        return util.exportExcel(list, "不良影响数据");
    }

    /**
     * 新增不良影响
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存不良影响
     */
    @RequiresPermissions("mes:check:blight:add")
    @Log(title = "不良影响", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesBlight mesBlight)
    {
        MesBlight obj=mesBlightService.selectObjectByCode(mesBlight.getBlightCode());
        if(obj!=null){
            return AjaxResult.error("编号已存在！");
        }
        return toAjax(mesBlightService.insertMesBlight(mesBlight));
    }

    /**
     * 修改不良影响
     */
    @RequiresPermissions("mes:check:blight:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesBlight mesBlight = mesBlightService.selectMesBlightById(id);
        mmap.put("mesBlight", mesBlight);
        return prefix + "/edit";
    }

    /**
     * 修改保存不良影响
     */
    @RequiresPermissions("mes:check:blight:edit")
    @Log(title = "不良影响", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesBlight mesBlight)
    {
        return toAjax(mesBlightService.updateMesBlight(mesBlight));
    }

    /**
     * 删除不良影响
     */
    @RequiresPermissions("mes:check:blight:remove")
    @Log(title = "不良影响", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesBlightService.deleteMesBlightByIds(ids));
    }

}
