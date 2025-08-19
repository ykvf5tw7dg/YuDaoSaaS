package com.ruoyi.mes.quality.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.quality.domain.MesQuality;
import com.ruoyi.mes.quality.service.IMesQualityService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 加工任务Controller
 *
 * @author robin
 * @date 2022-03-21
 */
@Controller
@RequestMapping("/mes/work/qulity")
public class MesQualityController extends BaseController
{
    private String prefix = "mes/work/qulity";

    @Autowired
    private IMesQualityService mesQualityService;

    @GetMapping()
    public String Quality()
    {
        return prefix + "/view";
    }

    /**
     * 查询加工任务列表
     */
    @RequiresPermissions("mes:quality:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesQuality mesQuality)
    {
        startPage();
        Map<String,Object> map=new HashMap<>();
        map.put("loginName",getLoginName());
        mesQuality.setParams(map);
        List<MesQuality> list = mesQualityService.selectMesQualityList(mesQuality);
        return getDataTable(list);
    }

    /**
     * 导出加工任务列表
     */
    @Log(title = "加工任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesQuality mesQuality)
    {
        List<MesQuality> list = mesQualityService.selectMesQualityList(mesQuality);
        ExcelUtil<MesQuality> util = new ExcelUtil<MesQuality>(MesQuality.class);
        return util.exportExcel(list, "加工任务数据");
    }

    /**
     * 新增加工任务
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存加工任务
     */
    @RequiresPermissions("mes:quality:add")
    @Log(title = "加工任务", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesQuality mesQuality)
    {
        return toAjax(mesQualityService.insertMesQuality(mesQuality));
    }

    /**
     * 修改加工任务
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesQuality mesQuality = mesQualityService.selectMesQualityById(id);
        mmap.put("mesQuality", mesQuality);
        return prefix + "/edit";
    }

    /**
     * 修改保存加工任务
     */
    @RequiresPermissions("mes:quality:edit")
    @Log(title = "加工任务", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesQuality mesQuality)
    {
        return toAjax(mesQualityService.updateMesQuality(mesQuality));
    }

    /**
     * 修改加工任务
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesQuality mesQuality = mesQualityService.selectMesQualityById(id);
        mmap.put("mesQuality", mesQuality);
        return prefix + "/detail";
    }

    /**
     * 删除加工任务
     */
    @RequiresPermissions("mes:quality:remove")
    @Log(title = "加工任务", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesQualityService.deleteMesQualityByIds(ids));
    }
}
