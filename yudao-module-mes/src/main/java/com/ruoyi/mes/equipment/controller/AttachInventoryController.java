package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.equipment.domain.AttachInventory;
import com.ruoyi.mes.equipment.service.AttachInventoryService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(value = "/mes/equ/attachInventory")
public class AttachInventoryController extends BaseController {

    @Autowired
    private AttachInventoryService attachInventoryService;
    private String prefix = "mes/equipment/attachInventory";


    @GetMapping()
    public String attachInventory() {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:attachInventory:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(AttachInventory attachInventory) {
        startPage();
        List<AttachInventory> list = attachInventoryService.selectAttachInventoryList(attachInventory);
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
    @RequiresPermissions("mes:attachInventory:add")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated AttachInventory attachInventory) {
        attachInventory.setCreateBy(getLoginName());
        attachInventory.setIsDelete(0);
        return toAjax(attachInventoryService.insertSelective(attachInventory));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        AttachInventory attachInventory = attachInventoryService.selectByPrimaryKey(id.intValue());
        mmap.put("attachInventory", attachInventory);
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:attachInventory:edit")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated AttachInventory attachInventory) {
        attachInventory.setUpdateBy(getLoginName());
        if (attachInventory.getIsDelete() == 1){
            int i = attachInventoryService.updAttachInventoryIsDelete(attachInventory);
            if (i<1){
                return new AjaxResult(AjaxResult.Type.SUCCESS,"冲销失败");
            }
        }
        return toAjax(attachInventoryService.updateByPrimaryKeySelective(attachInventory));
    }

    /**
     * 删除公告
     */
    @RequiresPermissions("mes:attachInventory:remove")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(attachInventoryService.deleteByPrimaryKey(ids));
    }


}
