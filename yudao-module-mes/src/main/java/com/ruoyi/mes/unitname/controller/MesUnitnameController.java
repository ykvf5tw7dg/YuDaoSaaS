package com.ruoyi.mes.unitname.controller;

import java.util.List;

import com.ruoyi.mes.supplier.domain.Supplier;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.unitname.domain.MesUnitname;
import com.ruoyi.mes.unitname.service.IMesUnitnameService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 计量单位Controller
 *
 * @author ruoyi
 * @date 2022-03-15
 */
@Controller
@RequestMapping("/mes/unitname")
public class MesUnitnameController extends BaseController
{
    private String prefix = "mes/unitname";

    @Autowired
    private IMesUnitnameService mesUnitnameService;

    @GetMapping()
    public String unitname()
    {
        return prefix + "/view";
    }

    /**
     * 查询计量单位列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesUnitname mesUnitname)
    {
        startPage();
        List<MesUnitname> list = mesUnitnameService.selectMesUnitnameList(mesUnitname);
        return getDataTable(list);
    }

    /**
     * 导出计量单位列表
     */
    @Log(title = "计量单位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesUnitname mesUnitname)
    {
        List<MesUnitname> list = mesUnitnameService.selectMesUnitnameList(mesUnitname);
        ExcelUtil<MesUnitname> util = new ExcelUtil<MesUnitname>(MesUnitname.class);
        return util.exportExcel(list, "计量单位数据");
    }

    /**
     * 新增计量单位
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存计量单位
     */
    @Log(title = "计量单位", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesUnitname mesUnitname)
    {
        return toAjax(mesUnitnameService.insertMesUnitname(mesUnitname));
    }

    /**
     * 修改计量单位
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesUnitname mesUnitname = mesUnitnameService.selectMesUnitnameById(id);
        mmap.put("mesUnitname", mesUnitname);
        return prefix + "/edit";
    }

    /**
     * 修改保存计量单位
     */
    @Log(title = "计量单位", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesUnitname mesUnitname)
    {
        return toAjax(mesUnitnameService.updateMesUnitname(mesUnitname));
    }

    /**
     * 删除计量单位
     */
    @Log(title = "计量单位", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesUnitnameService.deleteMesUnitnameByIds(ids));
    }

    @Log(title = "供应商管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesUnitname> util = new ExcelUtil<MesUnitname>(MesUnitname.class);
        List<MesUnitname> userList = util.importExcel(file.getInputStream());
        String message = mesUnitnameService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesUnitname> util = new ExcelUtil<MesUnitname>(MesUnitname.class);
        return util.importTemplateExcel("计量单位数据");
    }
}
