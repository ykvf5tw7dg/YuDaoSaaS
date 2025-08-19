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
import com.ruoyi.mes.wms.domain.MesWmsStockOut;
import com.ruoyi.mes.wms.service.IMesWmsStockOutService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 领料出库Controller
 * 
 * @author machi
 * @date 2024-12-25
 */
@Controller
@RequestMapping("/wms/stockOut")
public class MesWmsStockOutController extends BaseController
{
    private String prefix = "wms/stockOut";

    @Autowired
    private IMesWmsStockOutService mesWmsStockOutService;

    @RequiresPermissions("wms:stockOut:view")
    @GetMapping()
    public String stockOut()
    {
        return "mes/wms/stockout/view";
    }

    /**
     * 查询领料出库列表
     */
    @RequiresPermissions("wms:stockOut:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesWmsStockOut mesWmsStockOut)
    {
        startPage();
        List<MesWmsStockOut> list = mesWmsStockOutService.selectMesWmsStockOutList(mesWmsStockOut);
        return getDataTable(list);
    }

    /**
     * 导出领料出库列表
     */
    @RequiresPermissions("wms:stockOut:export")
    @Log(title = "领料出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesWmsStockOut mesWmsStockOut)
    {
        List<MesWmsStockOut> list = mesWmsStockOutService.selectMesWmsStockOutList(mesWmsStockOut);
        ExcelUtil<MesWmsStockOut> util = new ExcelUtil<MesWmsStockOut>(MesWmsStockOut.class);
        return util.exportExcel(list, "领料出库数据");
    }

    /**
     * 新增领料出库
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存领料出库
     */
    @RequiresPermissions("wms:stockOut:add")
    @Log(title = "领料出库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesWmsStockOut mesWmsStockOut)
    {
        return toAjax(mesWmsStockOutService.insertMesWmsStockOut(mesWmsStockOut));
    }

    /**
     * 修改领料出库
     */
    @RequiresPermissions("wms:stockOut:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesWmsStockOut mesWmsStockOut = mesWmsStockOutService.selectMesWmsStockOutById(id);
        mmap.put("mesWmsStockOut", mesWmsStockOut);
        return prefix + "/edit";
    }

    /**
     * 修改保存领料出库
     */
    @RequiresPermissions("wms:stockOut:edit")
    @Log(title = "领料出库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesWmsStockOut mesWmsStockOut)
    {
        return toAjax(mesWmsStockOutService.updateMesWmsStockOut(mesWmsStockOut));
    }

    /**
     * 删除领料出库
     */
    @RequiresPermissions("wms:stockOut:remove")
    @Log(title = "领料出库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesWmsStockOutService.deleteMesWmsStockOutByIds(ids));
    }

    /**
     * 扫码批次入库
     * @param code
     * @return
     */
    @PostMapping("/batchInsertMesWmsStockOut")
    @ResponseBody
    public AjaxResult batchInsertMesWmsStock(String code) {
        return toAjax(mesWmsStockOutService.batchInsertMesWmsStockOut(code));
    }
}
