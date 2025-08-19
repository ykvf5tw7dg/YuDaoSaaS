package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesStockInInspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import com.ruoyi.mes.wms.service.IMesStockInInspectService;

/**
 * 不合格品表(MesStockInInspect)表控制层
 *
 * @author 薛光泽
 * @since 2022-12-14 04:04:21
 */
@Controller
@RequestMapping("/mes/wms/stockininspect")
public class MesStockInInspectController extends BaseController{

    private String prefix = "mes/wms/stockininspect";
    
    @Autowired
    private IMesStockInInspectService mesStockInInspectService;

     @GetMapping()
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesStockInInspect 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockInInspect mesStockInInspect) {
        startPage();
        List<MesStockInInspect> list = mesStockInInspectService.selectList(mesStockInInspect);
        return getDataTable(list);
    }

    @PostMapping("/listAjax")
    @ResponseBody
    public AjaxResult listAjax(MesStockInInspect mesStockInInspect) {
        List<MesStockInInspect> list = mesStockInInspectService.selectList(mesStockInInspect);
        return AjaxResult.success(list);
    }
    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockInInspect mesStockInInspect)
    {
        List<MesStockInInspect> list = mesStockInInspectService.selectList(mesStockInInspect);
        ExcelUtil<MesStockInInspect> util = new ExcelUtil<MesStockInInspect>(MesStockInInspect.class);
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
    public AjaxResult addSave(MesStockInInspect mesStockInInspect)
    {
        return toAjax(mesStockInInspectService.insert(mesStockInInspect));
    }
    
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockInInspect mesStockInInspect = mesStockInInspectService.selectById(id);
        mmap.put("mesWmsStockInInspect", mesStockInInspect);
        return prefix + "/edit";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockInInspect mesStockInInspect)
    {
        return toAjax(mesStockInInspectService.update(mesStockInInspect));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockInInspectService.deleteByIds(ids));
    }
    
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockInInspect> util = new ExcelUtil<MesStockInInspect>(MesStockInInspect.class);
        List<MesStockInInspect> userList = util.importExcel(file.getInputStream());
        String message = mesStockInInspectService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockInInspect> util = new ExcelUtil<MesStockInInspect>(MesStockInInspect.class);
        return util.importTemplateExcel("数据");
    }
    
}

