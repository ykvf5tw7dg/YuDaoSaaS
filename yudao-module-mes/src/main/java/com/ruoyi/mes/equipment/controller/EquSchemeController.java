package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.equipment.domain.EquScheme;
import com.ruoyi.mes.equipment.service.IEquSchemeService;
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
@RequestMapping("/mes/equ/scheme")
public class EquSchemeController extends BaseController
{
    private String prefix = "mes/equipment/scheme";

    @Autowired
    private IEquSchemeService equSchemeService;

    @GetMapping()
    public String equScheme()
    {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:scheme:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(EquScheme equScheme)
    {
        startPage();
        Map<String,Object> params=equScheme.getParams();
        params.put("loginName",getLoginName());
        List<EquScheme> list = equSchemeService.selectEquSchemeList(equScheme);
        return getDataTable(list);
    }

    /**
     * 新增公告
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存公告
     */
    @RequiresPermissions("mes:scheme:add")
    @Log(title = "维护方案", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated EquScheme equScheme)
    {
        equScheme.setCreateBy(getLoginName());
        return toAjax(equSchemeService.insertEquScheme(equScheme));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("equScheme", equSchemeService.selectEquSchemeById(id));
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:scheme:edit")
    @Log(title = "维护方案", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated EquScheme equScheme)
    {
        equScheme.setUpdateBy(getLoginName());
        return toAjax(equSchemeService.updateEquScheme(equScheme));
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("equScheme", equSchemeService.selectEquSchemeById(id));
        return prefix + "/detail";
    }
    /**
     * 删除公告
     */
    @RequiresPermissions("mes:scheme:remove")
    @Log(title = "维护方案", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(equSchemeService.deleteEquSchemeByIds(ids));
    }
}
