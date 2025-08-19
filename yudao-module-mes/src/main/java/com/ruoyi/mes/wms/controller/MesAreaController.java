package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesArea;
import com.ruoyi.mes.wms.domain.MesWarehouse;
import com.ruoyi.mes.wms.service.IMesAreaService;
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
@RequestMapping("/mes/wms/area")
public class MesAreaController extends BaseController
{
    private String prefix = "mes/wms/area";

    @Autowired
    private IMesAreaService mesAreaService;

    @Autowired
    private IMesWarehouseService mesWarehouseService;

    @GetMapping()
    public String area()
    {
        return prefix + "/view";
    }

    /**
     * 查询列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesArea mesArea)
    {
        startPage();
        List<MesArea> list = mesAreaService.selectMesAreaList(mesArea);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "库区", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesArea mesArea)
    {
        List<MesArea> list = mesAreaService.selectMesAreaList(mesArea);
        ExcelUtil<MesArea> util = new ExcelUtil<MesArea>(MesArea.class);
        return util.exportExcel(list, "计量单位数据");
    }

    /**
     * 新增
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        return prefix + "/add";
    }

    /**
     * 新增保存
     */
    @Log(title = "库区", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesArea mesArea)
    {
        return toAjax(mesAreaService.insertMesArea(mesArea));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesArea mesArea = mesAreaService.selectMesAreaById(id);
        mmap.put("mesArea", mesArea);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "库区", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesArea mesArea)
    {
        return toAjax(mesAreaService.updateMesArea(mesArea));
    }

    /**
     * 删除
     */
    @Log(title = "库区", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesAreaService.deleteMesAreaByIds(ids));
    }

    @Log(title = "库区管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesArea> util = new ExcelUtil<MesArea>(MesArea.class);
        List<MesArea> userList = util.importExcel(file.getInputStream());
        String message = mesAreaService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesArea> util = new ExcelUtil<MesArea>(MesArea.class);
        return util.importTemplateExcel("库区数据");
    }
}
