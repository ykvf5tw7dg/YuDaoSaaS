package com.ruoyi.mes.factory.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.factory.domain.EquType;
import com.ruoyi.mes.factory.service.EquTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/factory/equType")
public class EquTypeController extends BaseController {

    private String prefix = "mes/factory/equType";

    @Autowired
    private EquTypeService equTypeService;

    @GetMapping()
    public String banzu()
    {
        return prefix + "/view";
    }

    /**
     * 查询设备类型列表
     */
    @PostMapping("/list")
    @ResponseBody
        public TableDataInfo list(EquType equType)
    {
        startPage();
        List<EquType> list = equTypeService.selectEquTypeList(equType);
        return getDataTable(list);
    }

    /**
     * 导出设备类型列表
     */
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(EquType equType)
    {
        List<EquType> list = equTypeService.selectEquTypeList(equType);
        ExcelUtil<EquType> util = new ExcelUtil<EquType>(EquType.class);
        return util.exportExcel(list, "设备类型数据");
    }

    /**
     * 新增设备类型
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存设备类型
     */
    @Log(title = "设备类型", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(EquType equType)
    {
        return toAjax(equTypeService.insertEquType(equType));
    }

    /**
     * 修改设备类型
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        EquType equType = equTypeService.selectEquTypeById(id);
        mmap.put("equType", equType);
        return prefix + "/edit";
    }

    /**
     * 修改保存设备类型
     */
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(EquType equType)
    {
        return toAjax(equTypeService.updateEquType(equType));
    }

    /**
     * 删除设备类型
     */
    @Log(title = "设备类型", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(equTypeService.deleteEquTypeByIds(ids));
    }

}
