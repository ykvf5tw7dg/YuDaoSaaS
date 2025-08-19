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
import com.ruoyi.mes.check.domain.MesCheckStandard;
import com.ruoyi.mes.check.service.IMesCheckStandardService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 检验标准Controller
 * 
 * @author robin
 * @date 2022-12-09
 */
@Controller
@RequestMapping("/mes/check/standard")
public class MesCheckStandardController extends BaseController
{
    private String prefix = "mes/check/standard";

    @Autowired
    private IMesCheckStandardService mesCheckStandardService;

    @RequiresPermissions("mes:check:standard:view")
    @GetMapping()
    public String standard()
    {
        return prefix + "/view";
    }

    /**
     * 查询检验标准列表
     */
    @RequiresPermissions("mes:check:standard:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckStandard mesCheckStandard)
    {
        startPage();
        List<MesCheckStandard> list = mesCheckStandardService.selectMesCheckStandardList(mesCheckStandard);
        return getDataTable(list);
    }

    /**
     * 导出检验标准列表
     */
    @RequiresPermissions("mes:check:standard:export")
    @Log(title = "检验标准", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCheckStandard mesCheckStandard)
    {
        List<MesCheckStandard> list = mesCheckStandardService.selectMesCheckStandardList(mesCheckStandard);
        ExcelUtil<MesCheckStandard> util = new ExcelUtil<MesCheckStandard>(MesCheckStandard.class);
        return util.exportExcel(list, "检验标准数据");
    }

    /**
     * 新增检验标准
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存检验标准
     */
    @RequiresPermissions("mes:check:standard:add")
    @Log(title = "检验标准", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheckStandard mesCheckStandard)
    {
        return toAjax(mesCheckStandardService.insertMesCheckStandard(mesCheckStandard));
    }

    /**
     * 修改检验标准
     */
    @RequiresPermissions("mes:check:standard:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheckStandard mesCheckStandard = mesCheckStandardService.selectMesCheckStandardById(id);
        mmap.put("mesCheckStandard", mesCheckStandard);
        return prefix + "/edit";
    }

    /**
     * 修改保存检验标准
     */
    @RequiresPermissions("mes:check:standard:edit")
    @Log(title = "检验标准", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheckStandard mesCheckStandard)
    {
        return toAjax(mesCheckStandardService.updateMesCheckStandard(mesCheckStandard));
    }

    /**
     * 删除检验标准
     */
    @RequiresPermissions("mes:check:standard:remove")
    @Log(title = "检验标准", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckStandardService.deleteMesCheckStandardByIds(ids));
    }
}
