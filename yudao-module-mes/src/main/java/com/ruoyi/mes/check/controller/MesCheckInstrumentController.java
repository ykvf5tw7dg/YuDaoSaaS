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
import com.ruoyi.mes.check.domain.MesCheckInstrument;
import com.ruoyi.mes.check.service.IMesCheckInstrumentService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 检验仪器Controller
 * 
 * @author robin
 * @date 2022-12-09
 */
@Controller
@RequestMapping("/mes/check/instrument")
public class MesCheckInstrumentController extends BaseController
{
    private String prefix = "mes/check/instrument";

    @Autowired
    private IMesCheckInstrumentService mesCheckInstrumentService;

    @RequiresPermissions("mes:check:instrument:view")
    @GetMapping()
    public String instrument()
    {
        return prefix + "/view";
    }

    /**
     * 查询检验仪器列表
     */
    @RequiresPermissions("mes:check:instrument:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckInstrument mesCheckInstrument)
    {
        startPage();
        List<MesCheckInstrument> list = mesCheckInstrumentService.selectMesCheckInstrumentList(mesCheckInstrument);
        return getDataTable(list);
    }

    /**
     * 导出检验仪器列表
     */
    @RequiresPermissions("mes:check:instrument:export")
    @Log(title = "检验仪器", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCheckInstrument mesCheckInstrument)
    {
        List<MesCheckInstrument> list = mesCheckInstrumentService.selectMesCheckInstrumentList(mesCheckInstrument);
        ExcelUtil<MesCheckInstrument> util = new ExcelUtil<MesCheckInstrument>(MesCheckInstrument.class);
        return util.exportExcel(list, "检验仪器数据");
    }

    /**
     * 新增检验仪器
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存检验仪器
     */
    @RequiresPermissions("mes:check:instrument:add")
    @Log(title = "检验仪器", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheckInstrument mesCheckInstrument)
    {
        return toAjax(mesCheckInstrumentService.insertMesCheckInstrument(mesCheckInstrument));
    }

    /**
     * 修改检验仪器
     */
    @RequiresPermissions("mes:check:instrument:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheckInstrument mesCheckInstrument = mesCheckInstrumentService.selectMesCheckInstrumentById(id);
        mmap.put("mesCheckInstrument", mesCheckInstrument);
        return prefix + "/edit";
    }

    /**
     * 修改保存检验仪器
     */
    @RequiresPermissions("mes:check:instrument:edit")
    @Log(title = "检验仪器", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheckInstrument mesCheckInstrument)
    {
        return toAjax(mesCheckInstrumentService.updateMesCheckInstrument(mesCheckInstrument));
    }

    /**
     * 删除检验仪器
     */
    @RequiresPermissions("mes:check:instrument:remove")
    @Log(title = "检验仪器", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckInstrumentService.deleteMesCheckInstrumentByIds(ids));
    }
}
