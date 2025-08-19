package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesStockInMaterial;
import com.ruoyi.mes.wms.service.IMesStockInMaterialService;
import com.ruoyi.mes.wms.service.IMesStockInMaterialBoxService;
import com.ruoyi.mes.wms.vo.ReportStockInMaterial;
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
@RequestMapping("/mes/wms/stockinmaterial")
public class MesStockInMaterialController extends BaseController
{
    private String prefix = "mes/wms/stockinmaterial";

    @Autowired
    private IMesStockInMaterialService mesStockInMaterialService;

    @Autowired
    private IMesStockInMaterialBoxService mesStockInMaterialBoxService;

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
    public TableDataInfo list(MesStockInMaterial mesStockInMaterial)
    {
        startPage();
        List<MesStockInMaterial> list = mesStockInMaterialService.selectMesStockInMaterialList(mesStockInMaterial);
        return getDataTable(list);
    }

    @PostMapping("/listAjax")
    @ResponseBody
    public AjaxResult listAjax(MesStockInMaterial mesStockInMaterial)
    {
        List<MesStockInMaterial> list = mesStockInMaterialService.selectMesStockInMaterialList(mesStockInMaterial);
        return AjaxResult.success(list);
    }
    /**
     * 导出列表
     */
    @Log(title = "入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockInMaterial mesStockInMaterial)
    {
        List<MesStockInMaterial> list = mesStockInMaterialService.selectMesStockInMaterialList(mesStockInMaterial);
        ExcelUtil<MesStockInMaterial> util = new ExcelUtil<MesStockInMaterial>(MesStockInMaterial.class);
        return util.exportExcel(list, "入库数据");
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
    @Log(title = "入库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockInMaterial mesStockInMaterial)
    {
        return toAjax(mesStockInMaterialService.insertMesStockInMaterial(mesStockInMaterial));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockInMaterial mesStockInMaterial = mesStockInMaterialService.selectMesStockInMaterialById(id);
        mmap.put("mesStockIn", mesStockInMaterial);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "入库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockInMaterial mesStockInMaterial)
    {
        return toAjax(mesStockInMaterialService.updateMesStockInMaterial(mesStockInMaterial));
    }

    /**
     * 删除
     */
    @Log(title = "入库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        //删除装箱明细
        mesStockInMaterialBoxService.deleteByStockInMaterialIds(ids);
        //删除入库明细
        return toAjax(mesStockInMaterialService.deleteMesStockInMaterialByIds(ids));
    }

    @Log(title = "入库管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockInMaterial> util = new ExcelUtil<MesStockInMaterial>(MesStockInMaterial.class);
        List<MesStockInMaterial> userList = util.importExcel(file.getInputStream());
        String message = mesStockInMaterialService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockInMaterial> util = new ExcelUtil<MesStockInMaterial>(MesStockInMaterial.class);
        return util.importTemplateExcel("入库数据");
    }


    @GetMapping("/reportStockInMaterial")
    public String reportStockInMaterial()
    {
        return "mes/wms/stockin/reportStockInMaterial";
    }


    @PostMapping("/listReportStockInMaterial")
    @ResponseBody
    public TableDataInfo listReportStockInMaterial(ReportStockInMaterial reportStockInMaterial){
        startPage();
        List<ReportStockInMaterial> list = mesStockInMaterialService.listReportStockInMaterial(reportStockInMaterial);
        return getDataTable(list);
    }
}
