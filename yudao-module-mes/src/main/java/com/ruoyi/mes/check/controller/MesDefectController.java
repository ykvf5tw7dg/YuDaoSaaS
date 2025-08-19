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
import com.ruoyi.mes.check.domain.MesDefect;
import com.ruoyi.mes.check.service.IMesDefectService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 缺陷类型Controller
 * 
 * @author robin
 * @date 2022-12-08
 */
@Controller
@RequestMapping("/mes/check/defect")
public class MesDefectController extends BaseController
{
    private String prefix = "mes/check/defect";

    @Autowired
    private IMesDefectService mesDefectService;

    @RequiresPermissions("mes:defect:view")
    @GetMapping()
    public String defect()
    {
        return prefix + "/view";
    }

    /**
     * 查询缺陷类型列表
     */
    @RequiresPermissions("mes:check:defect:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesDefect mesDefect)
    {
        startPage();
        List<MesDefect> list = mesDefectService.selectMesDefectList(mesDefect);
        return getDataTable(list);
    }

    /**
     * 导出缺陷类型列表
     */
    @RequiresPermissions("mes:check:defect:export")
    @Log(title = "缺陷类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesDefect mesDefect)
    {
        List<MesDefect> list = mesDefectService.selectMesDefectList(mesDefect);
        ExcelUtil<MesDefect> util = new ExcelUtil<MesDefect>(MesDefect.class);
        return util.exportExcel(list, "缺陷类型数据");
    }

    /**
     * 新增缺陷类型
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存缺陷类型
     */
    @RequiresPermissions("mes:check:defect:add")
    @Log(title = "缺陷类型", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesDefect mesDefect)
    {
        MesDefect obj=mesDefectService.selectObjectByCode(mesDefect.getDefectCode());
        if(obj!=null){
            return AjaxResult.error("编号已存在！");
        }
        return toAjax(mesDefectService.insertMesDefect(mesDefect));
    }

    /**
     * 修改缺陷类型
     */
    @RequiresPermissions("mes:check:defect:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesDefect mesDefect = mesDefectService.selectMesDefectById(id);
        mmap.put("mesDefect", mesDefect);
        return prefix + "/edit";
    }

    /**
     * 修改保存缺陷类型
     */
    @RequiresPermissions("mes:check:defect:edit")
    @Log(title = "缺陷类型", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesDefect mesDefect)
    {
        return toAjax(mesDefectService.updateMesDefect(mesDefect));
    }

    /**
     * 删除缺陷类型
     */
    @RequiresPermissions("mes:check:defect:remove")
    @Log(title = "缺陷类型", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesDefectService.deleteMesDefectByIds(ids));
    }
}
