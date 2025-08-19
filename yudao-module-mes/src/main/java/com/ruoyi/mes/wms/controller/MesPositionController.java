package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesArea;
import com.ruoyi.mes.wms.domain.MesPosition;
import com.ruoyi.mes.wms.domain.MesWarehouse;
import com.ruoyi.mes.wms.service.IMesAreaService;
import com.ruoyi.mes.wms.service.IMesPositionService;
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
@RequestMapping("/mes/wms/position")
public class MesPositionController extends BaseController
{
    private String prefix = "mes/wms/position";

    @Autowired
    private IMesPositionService mesPositionService;

    @Autowired
    private IMesWarehouseService mesWarehouseService;

    @Autowired
    private IMesAreaService mesAreaService;

    @GetMapping()
    public String position()
    {
        return prefix + "/view";
    }

    /**
     * 查询列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesPosition mesPosition)
    {
        startPage();
        List<MesPosition> list = mesPositionService.selectMesPositionList(mesPosition);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "库位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesPosition mesPosition)
    {
        List<MesPosition> list = mesPositionService.selectMesPositionList(mesPosition);
        ExcelUtil<MesPosition> util = new ExcelUtil<MesPosition>(MesPosition.class);
        return util.exportExcel(list, "库位数据");
    }

    /**
     * 新增
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        List<MesArea> areas = mesAreaService.selectMesAreaList(null);
        mmap.put("areas", areas);
        return prefix + "/add";
    }

    /**
     * 新增保存
     */
    @Log(title = "库位", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesPosition mesPosition)
    {
        return toAjax(mesPositionService.insertMesPosition(mesPosition));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesPosition mesPosition = mesPositionService.selectMesPositionById(id);
        mmap.put("mesPosition", mesPosition);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        List<MesArea> areas = mesAreaService.selectMesAreaList(null);
        mmap.put("areas", areas);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "库位", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesPosition mesPosition)
    {
        return toAjax(mesPositionService.updateMesPosition(mesPosition));
    }

    /**
     * 删除
     */
    @Log(title = "库位", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesPositionService.deleteMesPositionByIds(ids));
    }

    @Log(title = "库位管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesPosition> util = new ExcelUtil<MesPosition>(MesPosition.class);
        List<MesPosition> userList = util.importExcel(file.getInputStream());
        String message = mesPositionService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesPosition> util = new ExcelUtil<MesPosition>(MesPosition.class);
        return util.importTemplateExcel("库位数据");
    }
}
