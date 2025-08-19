package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.SpotCheck;
import com.ruoyi.mes.equipment.domain.SpotcheckConfig;
import com.ruoyi.mes.equipment.service.SpotcheckConfigService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/mes/equ/spotcheckConfig")
public class SpotCheckConfigController extends BaseController {

    private String prefix = "mes/equipment/spotcheckConfig";

    @Autowired
    private SpotcheckConfigService spotcheckConfigService;

    @GetMapping()
    public String spotCheck() {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:spotcheckConfig:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(SpotcheckConfig spotcheckConfig) {
        startPage();
        Map<String, Object> params = spotcheckConfig.getParams();
        params.put("loginName", getLoginName());
        List<SpotcheckConfig> list = spotcheckConfigService.selectSpotCheckConfigList(spotcheckConfig);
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
    @RequiresPermissions("mes:spotcheckConfig:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated SpotcheckConfig spotcheckConfig) {
        spotcheckConfig.setCreateBy(getLoginName());
        return toAjax(spotcheckConfigService.insertSelective(spotcheckConfig));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        SpotcheckConfig spotcheckConfig = spotcheckConfigService.selectByPrimaryKey(id.intValue());
        mmap.put("spotCheck", spotcheckConfig);
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:spotcheckConfig:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated SpotcheckConfig spotcheckConfig)
    {
        spotcheckConfig.setUpdateBy(getLoginName());
        return toAjax(spotcheckConfigService.updateByPrimaryKeySelective(spotcheckConfig));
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
    @RequiresPermissions("mes:spotcheckConfig:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(spotcheckConfigService.deleteByPrimaryKey(ids));
    }


}
