package com.ruoyi.mes.product.controller;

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
import com.ruoyi.mes.product.domain.MesProduct;
import com.ruoyi.mes.product.service.IMesProductService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品管理Controller
 * 
 * @author robin
 * @date 2023-01-02
 */
@Controller
@RequestMapping("/mes/product")
public class MesProductController extends BaseController
{
    private String prefix = "mes/product";

    @Autowired
    private IMesProductService mesProductService;

    @RequiresPermissions("mes:product:view")
    @GetMapping()
    public String product()
    {
        return prefix + "/view";
    }

    /**
     * 查询产品管理列表
     */
    @RequiresPermissions("mes:product:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesProduct mesProduct)
    {
        startPage();
        List<MesProduct> list = mesProductService.selectMesProductList(mesProduct);
        return getDataTable(list);
    }

    /**
     * 导出产品管理列表
     */
    @RequiresPermissions("mes:product:export")
    @Log(title = "产品管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesProduct mesProduct)
    {
        List<MesProduct> list = mesProductService.selectMesProductList(mesProduct);
        ExcelUtil<MesProduct> util = new ExcelUtil<MesProduct>(MesProduct.class);
        return util.exportExcel(list, "产品管理数据");
    }

    /**
     * 新增产品管理
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存产品管理
     */
    @RequiresPermissions("mes:product:add")
    @Log(title = "产品管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesProduct mesProduct)
    {
        return toAjax(mesProductService.insertMesProduct(mesProduct));
    }

    /**
     * 修改产品管理
     */
    @RequiresPermissions("mes:product:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesProduct mesProduct = mesProductService.selectMesProductById(id);
        mmap.put("mesProduct", mesProduct);
        return prefix + "/edit";
    }

    /**
     * 修改保存产品管理
     */
    @RequiresPermissions("mes:product:edit")
    @Log(title = "产品管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesProduct mesProduct)
    {
        return toAjax(mesProductService.updateMesProduct(mesProduct));
    }

    /**
     * 删除产品管理
     */
    @RequiresPermissions("mes:product:remove")
    @Log(title = "产品管理", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesProductService.deleteMesProductByIds(ids));
    }
}
