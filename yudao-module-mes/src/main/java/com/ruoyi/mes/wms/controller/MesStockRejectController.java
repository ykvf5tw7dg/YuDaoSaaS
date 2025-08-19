package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesStockReject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import com.ruoyi.mes.wms.service.IMesStockRejectService;

/**
 * 退货表(MesStockReject)表控制层
 *
 * @author 薛光泽
 * @since 2022-12-14 06:09:37
 */
@Controller
@RequestMapping("/mes/wms/stockreject")
public class MesStockRejectController extends BaseController{

    private String prefix = "mes/wms/stockreject";
    
    @Autowired
    private IMesStockRejectService mesStockRejectService;

    @GetMapping("")
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesStockReject 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockReject mesStockReject) {
        startPage();
        List<MesStockReject> list = mesStockRejectService.selectList(mesStockReject);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockReject mesStockReject)
    {
        List<MesStockReject> list = mesStockRejectService.selectList(mesStockReject);
        ExcelUtil<MesStockReject> util = new ExcelUtil<MesStockReject>(MesStockReject.class);
        return util.exportExcel(list, "模块名称数据");
    }
    
    /**
     * 新增
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        mmap.put("curDate", DateUtils.getDate());
        return prefix + "/add";
    }
    
    /**
     * 新增保存
     */
    @Log(title = "模块名称", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockReject mesStockReject)
    {
        return toAjax(mesStockRejectService.insert(mesStockReject));
    }
    
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockReject mesStockReject = mesStockRejectService.selectById(id);
        mmap.put("mesStockReject", mesStockReject);
        return prefix + "/edit";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockReject mesStockReject)
    {
        return toAjax(mesStockRejectService.update(mesStockReject));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockRejectService.deleteByIds(ids));
    }

    @GetMapping("/selectStockIn")
    public String selectM()
    {
        return prefix + "/selectStockIn";
    }
}

