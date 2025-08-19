package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.wms.domain.MesWarehouse;
import com.ruoyi.mes.wms.service.IMesWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.text.DecimalFormat;
import java.util.List;
import com.ruoyi.mes.wms.domain.MesWmsPallet;
import com.ruoyi.mes.wms.service.IMesWmsPalletService;

/**
 * (MesWmsPallet)表控制层
 *
 * @author 薛光泽
 * @since 2022-09-02 11:25:35
 */
@Controller
@RequestMapping("/mes/wms/pallet")
public class MesWmsPalletController extends BaseController{

    private String prefix = "mes/wms/pallet";
    
    @Autowired
    private IMesWmsPalletService mesWmsPalletService;

    @Autowired
    private IMesWarehouseService mesWarehouseService;

    @Autowired
    private DictService dictService;

    @GetMapping()
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesWmsPallet 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesWmsPallet mesWmsPallet) {
        startPage();
        List<MesWmsPallet> list = mesWmsPalletService.selectList(mesWmsPallet);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesWmsPallet mesWmsPallet)
    {
        List<MesWmsPallet> list = mesWmsPalletService.selectList(mesWmsPallet);
        ExcelUtil<MesWmsPallet> util = new ExcelUtil<MesWmsPallet>(MesWmsPallet.class);
        return util.exportExcel(list, "模块名称数据");
    }
    
    /**
     * 新增
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        List<SelectDictData> dictDataList = dictService.getType("mes_stock_type");
        mmap.put("palletTypes", dictDataList);
        return prefix + "/add";
    }
    
    /**
     * 新增保存
     */
    @Log(title = "模块名称", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesWmsPallet mesWmsPallet)
    {
        DecimalFormat decimalFormat = new DecimalFormat("000000");
        String maxNo = mesWmsPalletService.getMaxNo();
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        Integer num = mesWmsPallet.getNum();
        if(num>1){
            for (int i = 0; i < num; i++) {
                String numFormat= decimalFormat .format(newNo);
                if(mesWmsPallet.getPalletType()==0){
                    numFormat = "I"+numFormat;
                }else{
                    numFormat = "O"+numFormat;
                }
                mesWmsPallet.setPalletNo(numFormat);
                mesWmsPalletService.insert(mesWmsPallet);
                newNo++;
            }
            return toAjax(num);
        }else{
            String numFormat= decimalFormat .format(newNo);
            if(mesWmsPallet.getPalletType()==0){
                numFormat = "I"+numFormat;
            }else{
                numFormat = "O"+numFormat;
            }
            mesWmsPallet.setPalletNo(numFormat);
            return toAjax(mesWmsPalletService.insert(mesWmsPallet));
        }
    }
    
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesWmsPallet mesWmsPallet = mesWmsPalletService.selectById(id);
        mmap.put("mesWmsPallet", mesWmsPallet);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        List<SelectDictData> dictDataList = dictService.getType("mes_stock_type");
        mmap.put("palletTypes", dictDataList);
        return prefix + "/edit";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesWmsPallet mesWmsPallet)
    {
        return toAjax(mesWmsPalletService.update(mesWmsPallet));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesWmsPalletService.deleteByIds(ids));
    }
    
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesWmsPallet> util = new ExcelUtil<MesWmsPallet>(MesWmsPallet.class);
        List<MesWmsPallet> userList = util.importExcel(file.getInputStream());
        String message = mesWmsPalletService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesWmsPallet> util = new ExcelUtil<MesWmsPallet>(MesWmsPallet.class);
        return util.importTemplateExcel("数据");
    }
    
}

