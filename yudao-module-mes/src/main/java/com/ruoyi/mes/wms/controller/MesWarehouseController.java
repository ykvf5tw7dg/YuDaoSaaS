package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesWarehouse;
import com.ruoyi.mes.wms.service.IMesWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
@Controller
@RequestMapping("/mes/wms/warehouse")
public class MesWarehouseController extends BaseController
{
    private String prefix = "mes/wms/warehouse";

    @Autowired
    private IMesWarehouseService mesWarehouseService;

    @GetMapping()
    public String warehouse()
    {
        return prefix + "/view";
    }

    /**
     * 查询列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesWarehouse mesWarehouse)
    {
        startPage();
        List<MesWarehouse> list = mesWarehouseService.selectMesWarehouseList(mesWarehouse);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "仓库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesWarehouse mesWarehouse)
    {
        List<MesWarehouse> list = mesWarehouseService.selectMesWarehouseList(mesWarehouse);
        ExcelUtil<MesWarehouse> util = new ExcelUtil<MesWarehouse>(MesWarehouse.class);
        return util.exportExcel(list, "仓库数据");
    }

    /**
     * 新增
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存
     */
    @Log(title = "仓库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesWarehouse mesWarehouse)
    {
        return toAjax(mesWarehouseService.insertMesWarehouse(mesWarehouse));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesWarehouse mesWarehouse = mesWarehouseService.selectMesWarehouseById(id);
        mmap.put("mesWarehouse", mesWarehouse);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "仓库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesWarehouse mesWarehouse)
    {
        return toAjax(mesWarehouseService.updateMesWarehouse(mesWarehouse));
    }

    /**
     * 删除
     */
    @Log(title = "仓库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesWarehouseService.deleteMesWarehouseByIds(ids));
    }

    @Log(title = "仓库管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesWarehouse> util = new ExcelUtil<MesWarehouse>(MesWarehouse.class);
        List<MesWarehouse> userList = util.importExcel(file.getInputStream());
        String message = mesWarehouseService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesWarehouse> util = new ExcelUtil<MesWarehouse>(MesWarehouse.class);
        return util.importTemplateExcel("仓库数据");
    }
}
