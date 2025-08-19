package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesStockMoveMaterial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import com.ruoyi.mes.wms.service.IMesStockMoveMaterialService;

/**
 * (MesStockMoveMaterial)表控制层
 *
 * @author 薛光泽
 * @since 2022-10-18 00:41:44
 */
@Controller
@RequestMapping("/mes/wms/stockmovematerial")
public class MesStockMoveMaterialController extends BaseController{

    private String prefix = "mes/wms/stockmovematerial";
    
    @Autowired
    private IMesStockMoveMaterialService mesStockMoveMaterialService;

     @GetMapping()
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesStockMoveMaterial 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockMoveMaterial mesStockMoveMaterial) {
        startPage();
        List<MesStockMoveMaterial> list = mesStockMoveMaterialService.selectList(mesStockMoveMaterial);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockMoveMaterial mesStockMoveMaterial)
    {
        List<MesStockMoveMaterial> list = mesStockMoveMaterialService.selectList(mesStockMoveMaterial);
        ExcelUtil<MesStockMoveMaterial> util = new ExcelUtil<MesStockMoveMaterial>(MesStockMoveMaterial.class);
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
    public AjaxResult addSave(MesStockMoveMaterial mesStockMoveMaterial)
    {
        return toAjax(mesStockMoveMaterialService.insert(mesStockMoveMaterial));
    }
    
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockMoveMaterial mesStockMoveMaterial = mesStockMoveMaterialService.selectById(id);
        mmap.put("mesStockMoveMaterial", mesStockMoveMaterial);
        return prefix + "/edit";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockMoveMaterial mesStockMoveMaterial)
    {
        return toAjax(mesStockMoveMaterialService.update(mesStockMoveMaterial));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockMoveMaterialService.deleteByIds(ids));
    }
    
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockMoveMaterial> util = new ExcelUtil<MesStockMoveMaterial>(MesStockMoveMaterial.class);
        List<MesStockMoveMaterial> userList = util.importExcel(file.getInputStream());
        String message = mesStockMoveMaterialService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockMoveMaterial> util = new ExcelUtil<MesStockMoveMaterial>(MesStockMoveMaterial.class);
        return util.importTemplateExcel("数据");
    }
    
}

