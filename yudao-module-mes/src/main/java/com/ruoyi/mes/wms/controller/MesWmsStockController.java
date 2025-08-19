package com.ruoyi.mes.wms.controller;

import java.util.List;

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
import com.ruoyi.mes.wms.domain.MesWmsStock;
import com.ruoyi.mes.wms.service.IMesWmsStockService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库Controller
 *
 * @author ruoyi
 * @date 2024-12-16
 */
@Controller
@RequestMapping("mes/wms/stock")
public class MesWmsStockController extends BaseController {
    private String prefix = "mes/wms/stock";

    @Autowired
    private IMesWmsStockService mesWmsStockService;

    @RequiresPermissions("wms:stock:view")
    @GetMapping()
    public String stock() {
        return prefix + "/view";
    }

    /**
     * 查询入库列表
     */
    @RequiresPermissions("wms:stock:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesWmsStock mesWmsStock) {
        startPage();
        List<MesWmsStock> list = mesWmsStockService.selectMesWmsStockList(mesWmsStock);
        return getDataTable(list);
    }

    /**
     * 导出入库列表
     */
    @RequiresPermissions("wms:stock:export")
    @Log(title = "入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesWmsStock mesWmsStock) {
        List<MesWmsStock> list = mesWmsStockService.selectMesWmsStockList(mesWmsStock);
        ExcelUtil<MesWmsStock> util = new ExcelUtil<MesWmsStock>(MesWmsStock.class);
        return util.exportExcel(list, "入库数据");
    }

    /**
     * 新增入库
     */
    @GetMapping("/add")
    public String add() {
        return prefix + "/add";
    }

    /**
     * 新增保存入库
     */
    @RequiresPermissions("wms:stock:add")
    @Log(title = "入库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesWmsStock mesWmsStock) {
        return toAjax(mesWmsStockService.insertMesWmsStock(mesWmsStock));
    }

    /**
     * 修改入库
     */
    @RequiresPermissions("wms:stock:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap) {
        MesWmsStock mesWmsStock = mesWmsStockService.selectMesWmsStockById(id);
        mmap.put("mesWmsStock", mesWmsStock);
        return prefix + "/edit";
    }

    /**
     * 修改保存入库
     */
    @RequiresPermissions("wms:stock:edit")
    @Log(title = "入库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesWmsStock mesWmsStock) {
        return toAjax(mesWmsStockService.updateMesWmsStock(mesWmsStock));
    }

    /**
     * 删除入库
     */
    @RequiresPermissions("wms:stock:remove")
    @Log(title = "入库", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids) {
        return toAjax(mesWmsStockService.deleteMesWmsStockByIds(ids));
    }

    @PostMapping("/batchInsertMesWmsStock")
    @ResponseBody
    public AjaxResult batchInsertMesWmsStock(String code) {
        return toAjax(mesWmsStockService.batchInsertMesWmsStock(code));
    }
}
