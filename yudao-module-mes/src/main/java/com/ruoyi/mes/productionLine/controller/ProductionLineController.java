package com.ruoyi.mes.productionLine.controller;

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
import com.ruoyi.mes.productionLine.domain.ProductionLine;
import com.ruoyi.mes.productionLine.service.IProductionLineService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产线Controller
 * 
 * @author machi
 * @date 2025-01-02
 */
@Controller
@RequestMapping("/mes/productionLine")
public class ProductionLineController extends BaseController
{
    private String prefix = "mes/productionLine";

    @Autowired
    private IProductionLineService productionLineService;

    @RequiresPermissions("productionLine:productionLine:view")
    @GetMapping()
    public String productionLine()
    {
        return prefix + "/view";
    }

    /**
     * 查询产线列表
     */
    @RequiresPermissions("productionLine:productionLine:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(ProductionLine productionLine)
    {
        startPage();
        List<ProductionLine> list = productionLineService.selectProductionLineList(productionLine);
        return getDataTable(list);
    }

    /**
     * 导出产线列表
     */
    @RequiresPermissions("productionLine:productionLine:export")
    @Log(title = "产线", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(ProductionLine productionLine)
    {
        List<ProductionLine> list = productionLineService.selectProductionLineList(productionLine);
        ExcelUtil<ProductionLine> util = new ExcelUtil<ProductionLine>(ProductionLine.class);
        return util.exportExcel(list, "产线数据");
    }

    /**
     * 新增产线
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存产线
     */
    @RequiresPermissions("productionLine:productionLine:add")
    @Log(title = "产线", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(ProductionLine productionLine)
    {
        return toAjax(productionLineService.insertProductionLine(productionLine));
    }

    /**
     * 修改产线
     */
    @RequiresPermissions("productionLine:productionLine:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        ProductionLine productionLine = productionLineService.selectProductionLineById(id);
        mmap.put("productionLine", productionLine);
        return prefix + "/edit";
    }

    /**
     * 修改保存产线
     */
    @RequiresPermissions("productionLine:productionLine:edit")
    @Log(title = "产线", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(ProductionLine productionLine)
    {
        return toAjax(productionLineService.updateProductionLine(productionLine));
    }

    /**
     * 删除产线
     */
    @RequiresPermissions("productionLine:productionLine:remove")
    @Log(title = "产线", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(productionLineService.deleteProductionLineByIds(ids));
    }
}
