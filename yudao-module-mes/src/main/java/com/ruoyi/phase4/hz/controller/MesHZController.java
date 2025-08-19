package com.ruoyi.phase4.hz.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.phase4.hz.domain.MesHZ;
import com.ruoyi.phase4.hz.service.MesHZService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/phase4/hz")
public class MesHZController extends BaseController {

    private String prefix = "phase4/hz";

    @Autowired
    private MesHZService mesHZService;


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
    public TableDataInfo list()
    {
        startPage();
        List<MesHZ> list = mesHZService.getAll();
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
    public AjaxResult addSave(MesHZ mesHZ)
    {
        MesHZ hz=mesHZService.getById(mesHZ.getId());
        mesHZ.setCreateBy(getLoginName());
        return toAjax(mesHZService.save(mesHZ));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("mesHZ", mesHZService.getById(id));
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:equipment:edit")
    @Log(title = "设备台账", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesHZ mesHZ)
    {
        mesHZ.setUpdateBy(getLoginName());
        return toAjax(mesHZService.update(mesHZ));
    }

    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesHZ> util = new ExcelUtil<MesHZ>(MesHZ.class);
        List<MesHZ> hzList = util.importExcel(file.getInputStream());
        String message = mesHZService.importData(hzList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesHZ> util = new ExcelUtil<MesHZ>(MesHZ.class);
        return util.importTemplateExcel("护罩生产计划");
    }


}
