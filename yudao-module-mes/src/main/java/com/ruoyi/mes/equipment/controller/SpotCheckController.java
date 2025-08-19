package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.SpotCheck;
import com.ruoyi.mes.equipment.service.ISpotCheckService;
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
@RequestMapping("/mes/equ/spotcheck")
public class SpotCheckController extends BaseController
{
    private String prefix = "mes/equipment/spotcheck";

    @Autowired
    private ISpotCheckService spotCheckService;

    @GetMapping()
    public String spotCheck()
    {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:spotcheck:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(SpotCheck spotCheck)
    {
        startPage();
        Map<String,Object> params=spotCheck.getParams();
        params.put("loginName",getLoginName());
        List<SpotCheck> list = spotCheckService.selectSpotCheckList(spotCheck);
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
    @RequiresPermissions("mes:spotcheck:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestBody @Validated SpotCheck spotCheck)
    {
        spotCheck.setCreateBy(getLoginName());
        return toAjax(spotCheckService.insertSpotCheck(spotCheck));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("spotCheck", spotCheckService.selectSpotCheckById(id));
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:spotcheck:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestBody @Validated SpotCheck spotCheck)
    {
        spotCheck.setUpdateBy(getLoginName());
        return toAjax(spotCheckService.updateSpotCheck(spotCheck));
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("spotCheck", spotCheckService.selectSpotCheckById(id));
        return prefix + "/detail";
    }
    /**
     * 删除公告
     */
    @RequiresPermissions("mes:spotcheck:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(spotCheckService.deleteSpotCheckByIds(ids));
    }

    /**
     * 一键审批
     */

    @RequiresPermissions("mes:spotcheck:updStatus")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/updStatus")
    @ResponseBody
    public AjaxResult updStatus(@RequestBody List<Integer> ids){
        return toAjax(spotCheckService.updStatus(ids));
    }
}
