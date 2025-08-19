package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.SpotScheme;
import com.ruoyi.mes.equipment.service.SpotSchemeService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/mes/equ/spotScheme")
public class SpotSchemeController extends BaseController {

    private String prefix = "mes/equipment/spotScheme";

    @Autowired
    private SpotSchemeService spotSchemeService;

    @GetMapping()
    public String spotScheme() {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:spotScheme:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(SpotScheme spotScheme) {
        startPage();
        Map<String, Object> params = spotScheme.getParams();
        params.put("loginName", getLoginName());
        List<SpotScheme> list = spotSchemeService.selectSpotSchemeList(spotScheme);
        return getDataTable(list);
    }

    @GetMapping("/getList/{id}")
    @ResponseBody
    public TableDataInfo spotSchemeListByEquId(@PathVariable("id") Integer id){
        startPage();
        List<SpotScheme> spotSchemes = spotSchemeService.selectSpotSchemeListByEquId(id);
        return getDataTable(spotSchemes);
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
    @RequiresPermissions("mes:spotScheme:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated SpotScheme spotScheme) {
        spotScheme.setCreateBy(getLoginName());
        return toAjax(spotSchemeService.insertSelective(spotScheme));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        SpotScheme spotScheme = spotSchemeService.selectByPrimaryKey(id.intValue());
        mmap.put("spotScheme", spotScheme);
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:spotScheme:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated SpotScheme spotScheme)
    {
        spotScheme.setUpdateBy(getLoginName());
        return toAjax(spotSchemeService.updateByPrimaryKeySelective(spotScheme));
    }

    /**
     * 删除公告
     */
    @RequiresPermissions("mes:spotScheme:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(spotSchemeService.deleteByPrimaryKey(ids));
    }



}
