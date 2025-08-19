package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.Repair;
import com.ruoyi.mes.equipment.service.IRepairService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 设备 信息操作处理
 *
 * @author robin
 */
@Controller
@RequestMapping("/mes/equ/repair")
public class EquRepairController extends BaseController
{
    private String prefix = "mes/equipment/repair";

    @Autowired
    private IRepairService repairService;

    @GetMapping()
    public String repair()
    {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:repair:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Repair repair)
    {
        startPage();
        Map<String,Object> params=repair.getParams();
        params.put("loginName",getLoginName());
        List<Repair> list = repairService.selectRepairList(repair);
        return getDataTable(list);
    }

    /**
     * 新增公告
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        return prefix + "/add";
    }

    /**
     * 新增保存公告
     */
    @RequiresPermissions("mes:repair:add")
    @Log(title = "设备保养", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated Repair repair)
    {
        repair.setCreateBy(getLoginName());
        return toAjax(repairService.insertRepair(repair));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("repair", repairService.selectRepairById(id));
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:repair:edit")
    @Log(title = "设备保养", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated Repair repair)
    {
        repair.setUpdateBy(getLoginName());
        return toAjax(repairService.updateRepair(repair));
    }
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("repair", repairService.selectRepairById(id));
        return prefix + "/detail";
    }
    /**
     * 删除公告
     */
    @RequiresPermissions("mes:repair:remove")
    @Log(title = "设备保养", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(repairService.deleteRepairByIds(ids));
    }
}
