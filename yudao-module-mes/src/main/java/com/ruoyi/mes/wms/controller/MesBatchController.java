package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesBatch;
import com.ruoyi.mes.wms.service.IMesBatchService;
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
@RequestMapping("/mes/batch")
public class MesBatchController extends BaseController
{
    private String prefix = "mes/batch";

    @Autowired
    private IMesBatchService mesBatchService;

    @GetMapping()
    public String area()
    {
        return prefix + "/view";
    }

    /**
     * 查询列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesBatch mesBatch)
    {
        startPage();
        List<MesBatch> list = mesBatchService.selectMesBatchList(mesBatch);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "批号", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesBatch mesBatch)
    {
        List<MesBatch> list = mesBatchService.selectMesBatchList(mesBatch);
        ExcelUtil<MesBatch> util = new ExcelUtil<MesBatch>(MesBatch.class);
        return util.exportExcel(list, "批号数据");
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
    @Log(title = "批号", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesBatch mesBatch)
    {
        return toAjax(mesBatchService.insertMesBatch(mesBatch));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesBatch mesBatch = mesBatchService.selectMesBatchById(id);
        mmap.put("mesBatch", mesBatch);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "批号", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesBatch mesBatch)
    {
        return toAjax(mesBatchService.updateMesBatch(mesBatch));
    }

    /**
     * 删除
     */
    @Log(title = "批号", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesBatchService.deleteMesBatchByIds(ids));
    }

    @Log(title = "批号管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesBatch> util = new ExcelUtil<MesBatch>(MesBatch.class);
        List<MesBatch> userList = util.importExcel(file.getInputStream());
        String message = mesBatchService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesBatch> util = new ExcelUtil<MesBatch>(MesBatch.class);
        return util.importTemplateExcel("批号数据");
    }
}
