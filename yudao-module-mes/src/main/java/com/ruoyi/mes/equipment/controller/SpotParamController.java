package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.SpotParam;
import com.ruoyi.mes.equipment.service.SpotParamService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/mes/equ/spotParam")
public class SpotParamController extends BaseController {

    private String prefix = "mes/equipment/spotParam";

    @Autowired
    private SpotParamService spotParamService;

    @GetMapping()
    public String spotParam() {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:spotParam:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(SpotParam spotParam) {
        startPage();
        Map<String, Object> params = spotParam.getParams();
        params.put("loginName", getLoginName());
        List<SpotParam> list = spotParamService.selectSpotParamList(spotParam);
        return getDataTable(list);
    }

    @GetMapping("/getList/{id}")
    @ResponseBody
    public TableDataInfo getListById(@PathVariable("id") Integer id){
        startPage();
        List<SpotParam> spotParams = spotParamService.selectSpotParamListByEquId(id);
        return getDataTable(spotParams);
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
    @RequiresPermissions("mes:spotParam:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated SpotParam spotParam) {
        spotParam.setCreateBy(getLoginName());
        return toAjax(spotParamService.insertSelective(spotParam));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        SpotParam spotParam = spotParamService.selectByPrimaryKey(id.intValue());
        mmap.put("spotParam", spotParam);
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:spotParam:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated SpotParam spotParam)
    {
        spotParam.setUpdateBy(getLoginName());
        return toAjax(spotParamService.updateByPrimaryKeySelective(spotParam));
    }

    /**
     * 删除公告
     */
    @RequiresPermissions("mes:spotParam:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(spotParamService.deleteByPrimaryKey(ids));
    }


}
