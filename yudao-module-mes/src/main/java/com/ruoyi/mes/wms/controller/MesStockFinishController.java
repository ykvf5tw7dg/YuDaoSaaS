package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.MesStockFinish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import com.ruoyi.mes.wms.service.IMesStockFinishService;

/**
 * 出库交接(MesStockFinish)表控制层
 *
 * @author 薛光泽
 * @since 2022-10-16 00:29:08
 */
@Controller
@RequestMapping("/mes/wms/stockfinish")
public class MesStockFinishController extends BaseController{

    private String prefix = "mes/wms/stockfinish";
    
    @Autowired
    private IMesStockFinishService mesWmsStockFinishService;

     @GetMapping()
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesStockFinish 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockFinish mesStockFinish) {
        startPage();
        List<MesStockFinish> list = mesWmsStockFinishService.selectList(mesStockFinish);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockFinish mesStockFinish)
    {
        List<MesStockFinish> list = mesWmsStockFinishService.selectList(mesStockFinish);
        ExcelUtil<MesStockFinish> util = new ExcelUtil<MesStockFinish>(MesStockFinish.class);
        return util.exportExcel(list, "模块名称数据");
    }
    
    /**
     * 新增
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("curDate", DateUtils.getTime());
        return prefix + "/add";
    }
    
    /**
     * 新增保存
     */
    @Log(title = "模块名称", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockFinish mesStockFinish)
    {
        return toAjax(mesWmsStockFinishService.insert(mesStockFinish));
    }
    
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockFinish mesStockFinish = mesWmsStockFinishService.selectById(id);
        mmap.put("mesStockFinish", mesStockFinish);
        return prefix + "/edit";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockFinish mesStockFinish)
    {
        return toAjax(mesWmsStockFinishService.update(mesStockFinish));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesWmsStockFinishService.deleteByIds(ids));
    }
    
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockFinish> util = new ExcelUtil<MesStockFinish>(MesStockFinish.class);
        List<MesStockFinish> userList = util.importExcel(file.getInputStream());
        String message = mesWmsStockFinishService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockFinish> util = new ExcelUtil<MesStockFinish>(MesStockFinish.class);
        return util.importTemplateExcel("数据");
    }

    /**
     * 选择出库单
     */
    @GetMapping("/selectStockOut")
    public String selectM()
    {
        return prefix + "/selectStockOut";
    }
}

