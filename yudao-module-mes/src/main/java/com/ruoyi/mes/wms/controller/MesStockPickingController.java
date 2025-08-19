package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesStockPicking;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import com.ruoyi.mes.wms.service.IMesStockPickingService;

/**
 * 设备台账表(MesStockPicking)表控制层
 *
 * @author 薛光泽
 * @since 2022-09-27 10:47:44
 */
@Controller
@RequestMapping("/mes/wms/stockpicking")
public class MesStockPickingController extends BaseController{

    private String prefix = "mes/wms/stockpicking";
    
    @Autowired
    private IMesStockPickingService mesStockPickingService;

     @GetMapping()
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesStockPicking 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockPicking mesStockPicking) {
        startPage();
        List<MesStockPicking> list = mesStockPickingService.selectList(mesStockPicking);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockPicking mesStockPicking)
    {
        List<MesStockPicking> list = mesStockPickingService.selectList(mesStockPicking);
        ExcelUtil<MesStockPicking> util = new ExcelUtil<MesStockPicking>(MesStockPicking.class);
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
    public AjaxResult addSave(MesStockPicking mesStockPicking)
    {
        return toAjax(mesStockPickingService.insert(mesStockPicking));
    }
    
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockPicking mesStockPicking = mesStockPickingService.selectById(id);
        mmap.put("mesStockPicking", mesStockPicking);
        return prefix + "/edit";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockPicking mesStockPicking)
    {
        return toAjax(mesStockPickingService.update(mesStockPicking));
    }

    /**
     * 拣货
     */
    @GetMapping("/picking/{id}")
    public String picking(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockPicking mesStockPicking = mesStockPickingService.selectById(id);
        mmap.put("mesStockPicking", mesStockPicking);
        return prefix + "/picking";
    }

    /**
     * 拣货
     */
    @GetMapping("/selectStock")
    public String selectStock()
    {
        return prefix + "/selectStock";
    }


    @GetMapping("/selectUser")
    public String selectUser(ModelMap mmap)
    {
        mmap.put("curDeptId", ShiroUtils.getSysUser().getDeptId());
        return prefix + "/selectUser";
    }
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockPickingService.deleteByIds(ids));
    }
    
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockPicking> util = new ExcelUtil<MesStockPicking>(MesStockPicking.class);
        List<MesStockPicking> userList = util.importExcel(file.getInputStream());
        String message = mesStockPickingService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockPicking> util = new ExcelUtil<MesStockPicking>(MesStockPicking.class);
        return util.importTemplateExcel("数据");
    }
    
}

