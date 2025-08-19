package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.equipment.service.IEquipmentService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 设备 信息操作处理
 *
 * @author robin
 */
@Controller
@RequestMapping("/mes/equ")
public class EquipmentController extends BaseController
{
    private String prefix = "mes/equipment";

    @Autowired
    private IEquipmentService equipmentService;

    @GetMapping()
    public String equipment()
    {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:equipment:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Equipment equipment)
    {
        startPage();
        List<Equipment> list = equipmentService.selectEquipmentList(equipment);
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
    @RequiresPermissions("mes:equipment:add")
    @Log(title = "设备台账", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated Equipment equipment)
    {
        Equipment equ=equipmentService.selectEquipmentByCode(equipment.getEquCode());
        if(equ!=null){
            return AjaxResult.error("设备编号已存在！");
        }
        equipment.setCreateBy(getLoginName());
        return toAjax(equipmentService.insertEquipment(equipment));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("equipment", equipmentService.selectEquipmentById(id));
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:equipment:edit")
    @Log(title = "设备台账", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated Equipment equipment)
    {
        Equipment equ=equipmentService.selectEquipmentByCode(equipment.getEquCode());
        if(equ!=null){
            if(!equ.getId().equals(equipment.getId())) {
                return AjaxResult.error("设备编号已存在！");
            }
        }
        equipment.setUpdateBy(getLoginName());
        return toAjax(equipmentService.updateEquipment(equipment));
    }

    /**
     * 删除公告
     */
    @RequiresPermissions("mes:equipment:remove")
    @Log(title = "设备台账", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(equipmentService.deleteEquipmentByIds(ids));
    }


    @Log(title = "设备台账", businessType = BusinessType.IMPORT)
    @RequiresPermissions("mes:equipment:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Equipment> util = new ExcelUtil<Equipment>(Equipment.class);
        //System.out.println(file.getInputStream());
        List<Equipment> userList = util.importExcel(file.getInputStream());
        String message = equipmentService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<Equipment> util = new ExcelUtil<Equipment>(Equipment.class);
        return util.importTemplateExcel("设备数据");
    }

    /**
     * 检测设备的唯一性
     */
    @Log(title = "设备台账", businessType = BusinessType.INSERT)
    @PostMapping("/checkCode")
    @ResponseBody
    public AjaxResult checkCode(@Validated String equCode)
    {
        Equipment equipment=equipmentService.selectEquipmentByCode(equCode);
        if(equipment==null){
            return toAjax(0);
        }else{
            return toAjax(1);
        }
    }
}
