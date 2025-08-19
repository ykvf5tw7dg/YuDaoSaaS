package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.wms.domain.MesStockMove;
import com.ruoyi.mes.wms.domain.MesWarehouse;
import com.ruoyi.mes.wms.service.IMesWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import com.ruoyi.mes.wms.service.IMesStockMoveService;

/**
 * 调拨表(MesStockMove)表控制层
 *
 * @author 薛光泽
 * @since 2022-10-18 00:41:19
 */
@Controller
@RequestMapping("/mes/wms/stockmove")
public class MesStockMoveController extends BaseController{

    private String prefix = "mes/wms/stockmove";
    
    @Autowired
    private IMesStockMoveService mesStockMoveService;

    @Autowired
    private DictService dictService;

    @Autowired
    private IMesWarehouseService mesWarehouseService;

     @GetMapping()
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesStockMove 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockMove mesStockMove) {
        startPage();
        List<MesStockMove> list = mesStockMoveService.selectList(mesStockMove);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockMove mesStockMove)
    {
        List<MesStockMove> list = mesStockMoveService.selectList(mesStockMove);
        ExcelUtil<MesStockMove> util = new ExcelUtil<MesStockMove>(MesStockMove.class);
        return util.exportExcel(list, "模块名称数据");
    }
    
    /**
     * 新增
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        List<SelectDictData> dictDataList = dictService.getType("mes_stock_move_status");
        mmap.put("stockMoveStatuss", dictDataList);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        return prefix + "/add";
    }
    
    /**
     * 新增保存
     */
    @Log(title = "模块名称", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockMove mesStockMove)
    {
        return toAjax(mesStockMoveService.insert(mesStockMove));
    }
    
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockMove mesStockMove = mesStockMoveService.selectById(id);
        mmap.put("mesStockMove", mesStockMove);
        List<SelectDictData> dictDataList = dictService.getType("mes_stock_move_status");
        mmap.put("stockMoveStatuss", dictDataList);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        return prefix + "/edit";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockMove mesStockMove)
    {
        return toAjax(mesStockMoveService.update(mesStockMove));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockMoveService.deleteByIds(ids));
    }
    
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockMove> util = new ExcelUtil<MesStockMove>(MesStockMove.class);
        List<MesStockMove> userList = util.importExcel(file.getInputStream());
        String message = mesStockMoveService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockMove> util = new ExcelUtil<MesStockMove>(MesStockMove.class);
        return util.importTemplateExcel("数据");
    }

    /**
     * 选择物料
     */
    @GetMapping("/selectMaterial")
    public String selectM()
    {
        return prefix + "/selectMaterial";
    }


    @PostMapping("/activeThis")
    @ResponseBody
    public AjaxResult activeThis(String ids){
        return toAjax(mesStockMoveService.activeThis(ids));
    }
}

