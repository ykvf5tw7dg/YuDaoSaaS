package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.service.IMesStockOutMaterialService;
import com.ruoyi.mes.wms.vo.ReportStockOutMaterial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author 薛光泽
 * @date 2022-08-06
 */
@Controller
@RequestMapping("/mes/wms/stockoutmaterial")
public class MesStockOutMaterialController extends BaseController
{
    private String prefix = "mes/wms/stockoutmaterial";

    @Autowired
    private IMesStockOutMaterialService mesStockOutMaterialService;

    @GetMapping()
    public String stockin()
    {
        return prefix + "/view";
    }

    /**
     * 查询列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockOutMaterial mesStockOutMaterial)
    {
        startPage();
        List<MesStockOutMaterial> list = mesStockOutMaterialService.selectMesStockOutMaterialList(mesStockOutMaterial);
        return getDataTable(list);
    }
    @PostMapping("/listAjax")
    @ResponseBody
    public AjaxResult listAjax(MesStockOutMaterial mesStockOutMaterial)
    {
        List<MesStockOutMaterial> list = mesStockOutMaterialService.selectMesStockOutMaterialList(mesStockOutMaterial);
        return AjaxResult.success(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockOutMaterial mesStockOutMaterial)
    {
        List<MesStockOutMaterial> list = mesStockOutMaterialService.selectMesStockOutMaterialList(mesStockOutMaterial);
        ExcelUtil<MesStockOutMaterial> util = new ExcelUtil<MesStockOutMaterial>(MesStockOutMaterial.class);
        return util.exportExcel(list, "出库数据");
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
    @Log(title = "出库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockOutMaterial mesStockOutMaterial)
    {
        return toAjax(mesStockOutMaterialService.insertMesStockOutMaterial(mesStockOutMaterial));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockOutMaterial mesStockOutMaterial = mesStockOutMaterialService.selectMesStockOutMaterialById(id);
        mmap.put("mesStockOut", mesStockOutMaterial);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "出库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockOutMaterial mesStockOutMaterial)
    {
        return toAjax(mesStockOutMaterialService.updateMesStockOutMaterial(mesStockOutMaterial));
    }

    /**
     * 删除
     */
    @Log(title = "出库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockOutMaterialService.deleteMesStockOutMaterialByIds(ids));
    }

    @Log(title = "出库管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockOutMaterial> util = new ExcelUtil<MesStockOutMaterial>(MesStockOutMaterial.class);
        List<MesStockOutMaterial> userList = util.importExcel(file.getInputStream());
        String message = mesStockOutMaterialService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockOutMaterial> util = new ExcelUtil<MesStockOutMaterial>(MesStockOutMaterial.class);
        return util.importTemplateExcel("出库数据");
    }

    @GetMapping("/reportStockOutMaterial")
    public String reportStockOutMaterial()
    {
        return "mes/wms/stockout/reportStockOutMaterial";
    }

    @PostMapping("/listReportStockOutMaterial")
    @ResponseBody
    public TableDataInfo listReportStockOutMaterial(ReportStockOutMaterial reportStockOutMaterial){
        startPage();
        List<ReportStockOutMaterial> list = mesStockOutMaterialService.listReportStockOutMaterial(reportStockOutMaterial);
        return getDataTable(list);
    }
}
