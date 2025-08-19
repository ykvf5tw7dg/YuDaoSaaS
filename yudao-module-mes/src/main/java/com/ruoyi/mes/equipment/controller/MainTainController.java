package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.Fitting;
import com.ruoyi.mes.equipment.domain.MainTain;
import com.ruoyi.mes.equipment.domain.Stoppage;
import com.ruoyi.mes.equipment.service.IMainTainService;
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
@RequestMapping("/mes/equ/maintain")
public class MainTainController extends BaseController
{
    private String prefix = "mes/equipment/maintain";

    @Autowired
    private IMainTainService mainTainService;

    @GetMapping()
    public String mainTain()
    {
        return prefix + "/view";
    }

    @GetMapping("/fittings")
    public String fittings(){
        return "mes/equipment/fittings/view";
    }

    @GetMapping("/stoppages")
    public String stoppages(){
        return "mes/equipment/stoppages/view";
    }

    /**
     * 查询设备维修单
     */
    @RequiresPermissions("mes:maintain:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MainTain mainTain)
    {
        startPage();
        Map<String,Object> params=mainTain.getParams();
        params.put("loginName",getLoginName());
        List<MainTain> list = mainTainService.selectMainTainList(mainTain);
        return getDataTable(list);
    }

    /**
     * 查询设备维修单同时查询备件使用记录
     */
    @RequiresPermissions("mes:maintain:list")
    @PostMapping("/listWithfitting")
    @ResponseBody
    public TableDataInfo listWithfitting(MainTain mainTain)
    {
        Map<String,Object> params = mainTain.getParams();
        params.put("loginName",getLoginName());
        List<Fitting> fittingList = mainTainService.selectFittingList(mainTain);
        List<MainTain> list = mainTainService.selectMainTainList(mainTain);
        list.get(0).setFittingsList(fittingList);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(list.size());
        return rspData;
    }

    /**
     * 查询设备维修单同时查询故障现象记录
     */
    @RequiresPermissions("mes:maintain:list")
    @PostMapping("/listWithstoppage")
    @ResponseBody
    public TableDataInfo listWithstoppage(MainTain mainTain)
    {
        Map<String,Object> params = mainTain.getParams();
        params.put("loginName",getLoginName());
        List<Stoppage> stoppageList = mainTainService.selectStoppageList(mainTain);
        List<MainTain> list = mainTainService.selectMainTainList(mainTain);
        list.get(0).setStoppagesList(stoppageList);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(list.size());
        return rspData;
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
    @RequiresPermissions("mes:maintain:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestBody @Validated MainTain mainTain)
    {
        mainTain.setCreateBy(getLoginName());
        return toAjax(mainTainService.insertMainTain(mainTain));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("mainTain", mainTainService.selectMainTainById(id));
        return prefix + "/edit";
    }
    /**
     * 修改公告
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("mainTain", mainTainService.selectMainTainById(id));
        return prefix + "/detail";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:maintain:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestBody @Validated MainTain mainTain)
    {
        mainTain.setUpdateBy(getLoginName());
        return toAjax(mainTainService.updateMainTain(mainTain));
    }

    /**
     * 删除公告
     */
    @RequiresPermissions("mes:maintain:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mainTainService.deleteMainTainByIds(ids));
    }

    /**
     * 一键更新
     * @param ids
     * @return
     */
    @RequiresPermissions("mes:maintain:updStatus")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/updStatus")
    @ResponseBody
    public AjaxResult updStatus(@RequestBody List<Integer> ids){
        return toAjax(mainTainService.updStatus(ids));
    }

    @RequiresPermissions("mes:maintain:updStatus")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @GetMapping("/updOkStatus")
    @ResponseBody
    public AjaxResult updOKStatus(int id){
        return toAjax(mainTainService.updOkStatus(id));
    }


}
