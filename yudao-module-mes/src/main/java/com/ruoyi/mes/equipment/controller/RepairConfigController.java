package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.RepairConfig;
import com.ruoyi.mes.equipment.service.RepairConfigService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/mes/equ/repairConfig")
public class RepairConfigController extends BaseController {


    private String prefix = "mes/equipment/repairConfig";

    @Autowired
    private RepairConfigService repairConfigService;

    @GetMapping()
    public String repairConfig() {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:repairConfig:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(RepairConfig repairConfig) {
        startPage();
        Map<String, Object> params = repairConfig.getParams();
        params.put("loginName", getLoginName());
        List<RepairConfig> list = repairConfigService.selectRepairConfigList(repairConfig);
        return getDataTable(list);
    }


    /**
     * 新增公告
     */
    @GetMapping("/add")
    public String add(ModelMap mmap) {
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        return prefix + "/add";
    }

    /**
     * 新增保存公告
     */
    @RequiresPermissions("mes:repairConfig:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated RepairConfig repairConfig) {
        repairConfig.setCreateBy(getLoginName());
        return toAjax(repairConfigService.insertSelective(repairConfig));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        RepairConfig repairConfig = repairConfigService.selectByPrimaryKey(id.intValue());
        mmap.put("repairConfig", repairConfig);
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:repairConfig:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated RepairConfig repairConfig)
    {
        repairConfig.setUpdateBy(getLoginName());
        return toAjax(repairConfigService.updateByPrimaryKeySelective(repairConfig));
    }
    /**
     * 公告详情
     */
//    @GetMapping("/detail/{id}")
//    public String detail(@PathVariable("id") Long id, ModelMap mmap)
//    {
//        mmap.put("spotCheck", spotcheckConfigService.deleteByPrimaryKey(id.intValue()));
//        return prefix + "/detail";
//    }

    /**
     * 删除公告
     */
    @RequiresPermissions("mes:repairConfig:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(repairConfigService.deleteByPrimaryKey(ids));
    }
    /**
     * 一键审批
     */

    @RequiresPermissions("mes:repairConfig:updStatus")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/updStatus")
    @ResponseBody
    public AjaxResult updStatus(@RequestBody List<Integer> ids){
        return toAjax(repairConfigService.updStatus(ids));
    }


}
