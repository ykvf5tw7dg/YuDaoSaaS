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
import com.ruoyi.mes.check.domain.MesCheckScheme;
import com.ruoyi.mes.check.service.IMesCheckSchemeService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 校验方案Controller
 * 
 * @author robin
 * @date 2022-12-09
 */
@Controller
@RequestMapping("/mes/check/scheme")
public class MesCheckSchemeController extends BaseController
{
    private String prefix = "mes/check/scheme";

    @Autowired
    private IMesCheckSchemeService mesCheckSchemeService;

    @RequiresPermissions("mes:check:scheme:view")
    @GetMapping()
    public String scheme()
    {
        return prefix + "/view";
    }

    /**
     * 查询校验方案列表
     */
    @RequiresPermissions("mes:check:scheme:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckScheme mesCheckScheme)
    {
        startPage();
        List<MesCheckScheme> list = mesCheckSchemeService.selectMesCheckSchemeList(mesCheckScheme);
        return getDataTable(list);
    }

    /**
     * 导出校验方案列表
     */
    @RequiresPermissions("mes:check:scheme:export")
    @Log(title = "校验方案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCheckScheme mesCheckScheme)
    {
        List<MesCheckScheme> list = mesCheckSchemeService.selectMesCheckSchemeList(mesCheckScheme);
        ExcelUtil<MesCheckScheme> util = new ExcelUtil<MesCheckScheme>(MesCheckScheme.class);
        return util.exportExcel(list, "校验方案数据");
    }

    /**
     * 新增校验方案
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存校验方案
     */
    @RequiresPermissions("mes:check:scheme:add")
    @Log(title = "校验方案", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheckScheme mesCheckScheme)
    {
        return toAjax(mesCheckSchemeService.insertMesCheckScheme(mesCheckScheme));
    }

    /**
     * 修改校验方案
     */
    @RequiresPermissions("mes:check:scheme:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheckScheme mesCheckScheme = mesCheckSchemeService.selectMesCheckSchemeById(id);
        mmap.put("mesCheckScheme", mesCheckScheme);
        return prefix + "/edit";
    }

    /**
     * 修改保存校验方案
     */
    @RequiresPermissions("mes:check:scheme:edit")
    @Log(title = "校验方案", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheckScheme mesCheckScheme)
    {
        return toAjax(mesCheckSchemeService.updateMesCheckScheme(mesCheckScheme));
    }

    /**
     * 删除校验方案
     */
    @RequiresPermissions("mes:check:scheme:remove")
    @Log(title = "校验方案", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckSchemeService.deleteMesCheckSchemeByIds(ids));
    }
}
