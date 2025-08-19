package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.MainTainConfig;
import com.ruoyi.mes.equipment.service.IMainTainConfigService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "/mes/equ/maintainConfig")
public class MainTainConfigController extends BaseController {

    @Autowired
    private IMainTainConfigService mainTainConfigService;
    private String prefix = "mes/equipment/maintainConfig";


    @GetMapping()
    public String spotCheck() {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:maintainConfig:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MainTainConfig mainTainConfig) {
        startPage();
        Map<String, Object> params = mainTainConfig.getParams();
        params.put("loginName", getLoginName());
        List<MainTainConfig> list = mainTainConfigService.selectSpotCheckConfigList(mainTainConfig);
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
    @RequiresPermissions("mes:maintainConfig:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated MainTainConfig mainTainConfig) {
        mainTainConfig.setCreateBy(getLoginName());
        return toAjax(mainTainConfigService.insertSelective(mainTainConfig));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        MainTainConfig mainTainConfig = mainTainConfigService.selectByPrimaryKey(id.intValue());
        mmap.put("mainTainConfig", mainTainConfig);
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:maintainConfig:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated MainTainConfig mainTainConfig)
    {
        mainTainConfig.setUpdateBy(getLoginName());
        return toAjax(mainTainConfigService.updateByPrimaryKeySelective(mainTainConfig));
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
    @RequiresPermissions("mes:maintainConfig:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mainTainConfigService.deleteByPrimaryKey(ids));
    }


}
