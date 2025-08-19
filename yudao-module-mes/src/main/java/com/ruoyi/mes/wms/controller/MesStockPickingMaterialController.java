package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesStockPickingMaterial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import com.ruoyi.mes.wms.service.IMesStockPickingMaterialService;

/**
 * (MesStockPickingMaterial)表控制层
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:12
 */
@Controller
@RequestMapping("/mes/wms/stockpickingmaterial")
public class MesStockPickingMaterialController extends BaseController{

    private String prefix = "mes/wms/stockpickingmaterial";
    
    @Autowired
    private IMesStockPickingMaterialService mesStockPickingMaterialService;

     @GetMapping()
    public String listView()
    {
        return "mes/wms/stockpicking/viewpicking";
    }
    /**
     * 查询列表
     *
     * @param mesStockPickingMaterial 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockPickingMaterial mesStockPickingMaterial) {
        startPage();
        List<MesStockPickingMaterial> list = mesStockPickingMaterialService.selectList(mesStockPickingMaterial);
        return getDataTable(list);
    }

    @PostMapping("/listPicking")
    @ResponseBody
    public TableDataInfo listPicking(MesStockPickingMaterial mesStockPickingMaterial) {
        startPage();
        mesStockPickingMaterial.setUserNameCode(String.valueOf(ShiroUtils.getSysUser().getUserId()));
        List<MesStockPickingMaterial> list = mesStockPickingMaterialService.selectList(mesStockPickingMaterial);
        return getDataTable(list);
    }
    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockPickingMaterial mesStockPickingMaterial)
    {
        List<MesStockPickingMaterial> list = mesStockPickingMaterialService.selectList(mesStockPickingMaterial);
        ExcelUtil<MesStockPickingMaterial> util = new ExcelUtil<MesStockPickingMaterial>(MesStockPickingMaterial.class);
        return util.exportExcel(list, "模块名称数据");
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
    @Log(title = "模块名称", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockPickingMaterial mesStockPickingMaterial)
    {
        return toAjax(mesStockPickingMaterialService.insert(mesStockPickingMaterial));
    }
    
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockPickingMaterial mesStockPickingMaterial = mesStockPickingMaterialService.selectById(id);
        mmap.put("mesWmsStockPickingMaterial", mesStockPickingMaterial);
        return "mes/wms/stockpicking/picking";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockPickingMaterial mesStockPickingMaterial)
    {
        return toAjax(mesStockPickingMaterialService.update(mesStockPickingMaterial));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockPickingMaterialService.deleteByIds(ids));
    }
    
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockPickingMaterial> util = new ExcelUtil<MesStockPickingMaterial>(MesStockPickingMaterial.class);
        List<MesStockPickingMaterial> userList = util.importExcel(file.getInputStream());
        String message = mesStockPickingMaterialService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockPickingMaterial> util = new ExcelUtil<MesStockPickingMaterial>(MesStockPickingMaterial.class);
        return util.importTemplateExcel("数据");
    }
    
}

