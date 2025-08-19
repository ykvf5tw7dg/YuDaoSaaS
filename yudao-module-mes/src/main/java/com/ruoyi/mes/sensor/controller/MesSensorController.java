package com.ruoyi.mes.sensor.controller;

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
import com.ruoyi.mes.sensor.domain.MesSensor;
import com.ruoyi.mes.sensor.service.IMesSensorService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 传感器Controller
 * 
 * @author robin
 * @date 2022-04-07
 */
@Controller
@RequestMapping("/mes/sensor")
public class MesSensorController extends BaseController
{
    private String prefix = "mes/sensor";

    @Autowired
    private IMesSensorService mesSensorService;

    @GetMapping()
    public String sensor()
    {
        return prefix + "/view";
    }

    /**
     * 查询传感器列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesSensor mesSensor)
    {
        startPage();
        List<MesSensor> list = mesSensorService.selectMesSensorList(mesSensor);
        return getDataTable(list);
    }

    /**
     * 导出传感器列表
     */
    @Log(title = "传感器", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesSensor mesSensor)
    {
        List<MesSensor> list = mesSensorService.selectMesSensorList(mesSensor);
        ExcelUtil<MesSensor> util = new ExcelUtil<MesSensor>(MesSensor.class);
        return util.exportExcel(list, "传感器数据");
    }

    /**
     * 新增传感器
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存传感器
     */
    @Log(title = "传感器", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesSensor mesSensor)
    {
        return toAjax(mesSensorService.insertMesSensor(mesSensor));
    }

    /**
     * 修改传感器
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesSensor mesSensor = mesSensorService.selectMesSensorById(id);
        mmap.put("mesSensor", mesSensor);
        return prefix + "/edit";
    }

    /**
     * 修改保存传感器
     */
    @Log(title = "传感器", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesSensor mesSensor)
    {
        return toAjax(mesSensorService.updateMesSensor(mesSensor));
    }

    /**
     * 删除传感器
     */
    @Log(title = "传感器", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesSensorService.deleteMesSensorByIds(ids));
    }
}
