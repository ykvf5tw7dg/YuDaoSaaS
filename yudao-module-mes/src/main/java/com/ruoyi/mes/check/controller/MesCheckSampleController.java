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
import com.ruoyi.mes.check.domain.MesCheckSample;
import com.ruoyi.mes.check.service.IMesCheckSampleService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 抽样方案Controller
 * 
 * @author robin
 * @date 2022-12-09
 */
@Controller
@RequestMapping("/mes/check/sample")
public class MesCheckSampleController extends BaseController
{
    private String prefix = "mes/check/sample";

    @Autowired
    private IMesCheckSampleService mesCheckSampleService;

    @RequiresPermissions("mes:check:sample:view")
    @GetMapping()
    public String sample()
    {
        return prefix + "/view";
    }

    /**
     * 查询抽样方案列表
     */
    @RequiresPermissions("mes:check:sample:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckSample mesCheckSample)
    {
        startPage();
        List<MesCheckSample> list = mesCheckSampleService.selectMesCheckSampleList(mesCheckSample);
        return getDataTable(list);
    }

    /**
     * 导出抽样方案列表
     */
    @RequiresPermissions("mes:check:sample:export")
    @Log(title = "抽样方案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCheckSample mesCheckSample)
    {
        List<MesCheckSample> list = mesCheckSampleService.selectMesCheckSampleList(mesCheckSample);
        ExcelUtil<MesCheckSample> util = new ExcelUtil<MesCheckSample>(MesCheckSample.class);
        return util.exportExcel(list, "抽样方案数据");
    }

    /**
     * 新增抽样方案
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存抽样方案
     */
    @RequiresPermissions("mes:check:sample:add")
    @Log(title = "抽样方案", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheckSample mesCheckSample)
    {
        return toAjax(mesCheckSampleService.insertMesCheckSample(mesCheckSample));
    }

    /**
     * 修改抽样方案
     */
    @RequiresPermissions("mes:check:sample:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheckSample mesCheckSample = mesCheckSampleService.selectMesCheckSampleById(id);
        mmap.put("mesCheckSample", mesCheckSample);
        return prefix + "/edit";
    }

    /**
     * 修改保存抽样方案
     */
    @RequiresPermissions("mes:check:sample:edit")
    @Log(title = "抽样方案", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheckSample mesCheckSample)
    {
        return toAjax(mesCheckSampleService.updateMesCheckSample(mesCheckSample));
    }

    /**
     * 删除抽样方案
     */
    @RequiresPermissions("mes:check:sample:remove")
    @Log(title = "抽样方案", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckSampleService.deleteMesCheckSampleByIds(ids));
    }
}
