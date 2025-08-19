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
import com.ruoyi.mes.check.domain.MesCheckMethod;
import com.ruoyi.mes.check.service.IMesCheckMethodService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 检验方法Controller
 * 
 * @author robin
 * @date 2022-12-09
 */
@Controller
@RequestMapping("/mes/check/method")
public class MesCheckMethodController extends BaseController
{
    private String prefix = "mes/check/method";

    @Autowired
    private IMesCheckMethodService mesCheckMethodService;

    @RequiresPermissions("mes:check:method:view")
    @GetMapping()
    public String method()
    {
        return prefix + "/view";
    }

    /**
     * 查询检验方法列表
     */
    @RequiresPermissions("mes:check:method:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckMethod mesCheckMethod)
    {
        startPage();
        List<MesCheckMethod> list = mesCheckMethodService.selectMesCheckMethodList(mesCheckMethod);
        return getDataTable(list);
    }

    /**
     * 导出检验方法列表
     */
    @RequiresPermissions("mes:check:method:export")
    @Log(title = "检验方法", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCheckMethod mesCheckMethod)
    {
        List<MesCheckMethod> list = mesCheckMethodService.selectMesCheckMethodList(mesCheckMethod);
        ExcelUtil<MesCheckMethod> util = new ExcelUtil<MesCheckMethod>(MesCheckMethod.class);
        return util.exportExcel(list, "检验方法数据");
    }

    /**
     * 新增检验方法
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存检验方法
     */
    @RequiresPermissions("mes:check:method:add")
    @Log(title = "检验方法", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheckMethod mesCheckMethod)
    {
        return toAjax(mesCheckMethodService.insertMesCheckMethod(mesCheckMethod));
    }

    /**
     * 修改检验方法
     */
    @RequiresPermissions("mes:check:method:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheckMethod mesCheckMethod = mesCheckMethodService.selectMesCheckMethodById(id);
        mmap.put("mesCheckMethod", mesCheckMethod);
        return prefix + "/edit";
    }

    /**
     * 修改保存检验方法
     */
    @RequiresPermissions("mes:check:method:edit")
    @Log(title = "检验方法", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheckMethod mesCheckMethod)
    {
        return toAjax(mesCheckMethodService.updateMesCheckMethod(mesCheckMethod));
    }

    /**
     * 删除检验方法
     */
    @RequiresPermissions("mes:method:remove")
    @Log(title = "检验方法", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckMethodService.deleteMesCheckMethodByIds(ids));
    }
}
