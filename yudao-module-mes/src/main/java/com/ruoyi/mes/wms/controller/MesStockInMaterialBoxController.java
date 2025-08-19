package com.ruoyi.mes.wms.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.Arith;
import com.ruoyi.common.utils.QRCodeUtil;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.*;
import com.ruoyi.mes.wms.service.*;
import com.ruoyi.mes.wms.vo.ReportStockInInspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Map;

/**
 * (MesStockInMaterialBox)表控制层
 *
 * @author 薛光泽
 * @since 2022-08-21 21:37:45
 */
@Controller
@RequestMapping("/mes/wms/stockinmaterial/box")
public class MesStockInMaterialBoxController extends BaseController{

    private String prefix = "mes/wms/stockinmaterial/box";
    
    @Autowired
    private IMesStockInMaterialBoxService mesStockInMaterialBoxService;

    @Autowired
    private IMesStockInMaterialService mesStockInMaterialService;

    @Autowired
    private IMesStockInService mesStockInService;

    @Autowired
    private IMesStockService mesStockService;

    @Autowired
    private IMesWarehouseService mesWarehouseService;

    @Autowired
    private IMesPositionService mesPositionService;

     @GetMapping()
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesStockInMaterialBox 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockInMaterialBox mesStockInMaterialBox) {
        startPage();
        List<MesStockInMaterialBox> list = mesStockInMaterialBoxService.selectList(mesStockInMaterialBox);
        return getDataTable(list);
    }

    @PostMapping("/listAjax")
    @ResponseBody
    public AjaxResult listAjax(MesStockInMaterialBox mesStockInMaterialBox) {
        List<MesStockInMaterialBox> list = mesStockInMaterialBoxService.selectList(mesStockInMaterialBox);
        return AjaxResult.success(list);
    }

    @GetMapping("/viewInspect")
    public String viewInspect()
    {
        return "mes/wms/stockin/viewInspect";
    }

    @PostMapping("/listInspect")
    @ResponseBody
    public TableDataInfo listInspect(MesStockInMaterialBox mesStockInMaterialBox) {
        startPage();
        List<MesStockInMaterialBox> list = mesStockInMaterialBoxService.selectListInspect(mesStockInMaterialBox);
        return getDataTable(list);
    }
    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockInMaterialBox mesStockInMaterialBox)
    {
        List<MesStockInMaterialBox> list = mesStockInMaterialBoxService.selectList(mesStockInMaterialBox);
        ExcelUtil<MesStockInMaterialBox> util = new ExcelUtil<MesStockInMaterialBox>(MesStockInMaterialBox.class);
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
    @Log(title = "物料装箱", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockInMaterialBox mesStockInMaterialBox)
    {
        return toAjax(mesStockInMaterialBoxService.insert(mesStockInMaterialBox));
    }

    @Log(title = "物料装箱批量保存", businessType = BusinessType.INSERT)
    @PostMapping("/addSaveBatch")
    @ResponseBody
    public AjaxResult addSaveBatch(String boxList)
    {
        List<MesStockInMaterialBox> list = JSON.parseArray(boxList,MesStockInMaterialBox.class);
        if(list.size()>0){
            MesStockInMaterial material = mesStockInMaterialService.selectMesStockInMaterialById(list.get(0).getStockInMaterialId());
            //验证是否超出入库数量
            BigDecimal boxNum = BigDecimal.ZERO;
            for (int i = 0; i < list.size(); i++) {
                MesStockInMaterialBox box = list.get(i);
                boxNum = boxNum.add(box.getBoxNum()) ;
            }
            if(boxNum.compareTo(material.getNum())>0){
                return AjaxResult.error("超出入库数量");
            }
            material.setBoxNum(boxNum);
            mesStockInMaterialService.updateMesStockInMaterial(material);
        }

        return toAjax(mesStockInMaterialBoxService.insertBatch(list));
    }
    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockInMaterialBox mesStockInMaterialBox = mesStockInMaterialBoxService.selectById(id);
        mmap.put("mesStockInMaterialBox", mesStockInMaterialBox);
        return prefix + "/edit";
    }
    @GetMapping("/editInspect/{id}")
    public String editInspect(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockInMaterialBox mesStockInMaterialBox = mesStockInMaterialBoxService.selectById(id);
        mmap.put("mesStockInMaterialBox", mesStockInMaterialBox);
        return "mes/wms/stockin/editInspect";
    }


    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockInMaterialBox mesStockInMaterialBox)
    {
        return toAjax(mesStockInMaterialBoxService.update(mesStockInMaterialBox));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockInMaterialBoxService.deleteByIds(ids));
    }

    /**
     * 批量删除
     */
    @Log(title = "物料装箱批量删除", businessType = BusinessType.INSERT)
    @PostMapping("/removeBatch")
    @ResponseBody
    public AjaxResult removeBatch(String boxList)
    {
        List<MesStockInMaterialBox> list = JSON.parseArray(boxList,MesStockInMaterialBox.class);
        int row = 0;
        for (int i = 0; i < list.size(); i++) {
            MesStockInMaterialBox box = list.get(i);
            if(box.getId()!=null && !"".equals(box.getId())){
                mesStockInMaterialBoxService.deleteById(box.getId());
                row++;
            }
        }
        return toAjax(row);
    }
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockInMaterialBox> util = new ExcelUtil<MesStockInMaterialBox>(MesStockInMaterialBox.class);
        List<MesStockInMaterialBox> userList = util.importExcel(file.getInputStream());
        String message = mesStockInMaterialBoxService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockInMaterialBox> util = new ExcelUtil<MesStockInMaterialBox>(MesStockInMaterialBox.class);
        return util.importTemplateExcel("数据");
    }
    /**
     * 打印标签
     */
    @Log(title = "打印标签", businessType = BusinessType.INSERT)
    @PostMapping("/printLabel")
    @ResponseBody
    public AjaxResult printLabel(String ids)
    {
        Long stockInId = null;
        MesStockIn mesStockIn = null;
        String[] idArray = Convert.toStrArray(ids);
        int row = 0;
        for (int i = 0; i < idArray.length; i++) {
            MesStockInMaterialBox materialBox = mesStockInMaterialBoxService.selectById(Long.valueOf(idArray[i]));
            if(materialBox != null && "0".equals(materialBox.getStatus())){
                //获取入库单
                if(stockInId == null || mesStockIn == null){
                    stockInId = materialBox.getStockInId();
                    mesStockIn = mesStockInService.selectMesStockInById(stockInId);
                }

                //生成箱号,箱号规则待定
                String boxNo = System.currentTimeMillis()+String.valueOf(materialBox.getId());
                materialBox.setBoxNo(boxNo);
                materialBox.setStatus("1"); //状态：1已打标签

                //不需要质检
                if(!"1".equals(materialBox.getNeedInspect())){
                    materialBox.setInspectResult("1"); //默认质检通过
                    //创建库存，状态为待收货
                    MesStock mesStock = mesStockInMaterialBoxService.addMesStock(materialBox);
                    //创建二维码
                    try {
                        QRCodeUtil.encode(JSON.toJSONString(mesStock), RuoYiConfig.getUploadPath()+"/"+mesStock.getBoxNo()+".jpg");
                        //打印二维码，连接驱动

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }else{
                    //需要质检
                    MesWarehouse warehouse = mesWarehouseService.selectMesWarehouseById(mesStockIn.getWhseId());
                    if(warehouse!=null){
                        materialBox.setInspector(warehouse.getInspector());
                        materialBox.setInspectorCode(warehouse.getInspectorCode());
                    }
                }

                mesStockInMaterialBoxService.update(materialBox);
            }
            row = row + 1;
        }
        if(stockInId!=null){
            //更新入库单状态
            mesStockInService.updateStockInStatus(stockInId);
        }

        return toAjax(row);
    }
    /**
     * 取消打印标签
     */
    @Log(title = "取消打印标签", businessType = BusinessType.INSERT)
    @PostMapping("/cancelPrint")
    @ResponseBody
    public AjaxResult cancelPrint(String ids)
    {
        Long stockInId = null;
        String[] idArray = Convert.toStrArray(ids);
        int row = 0;
        for (int i = 0; i < idArray.length; i++) {
            MesStockInMaterialBox materialBox = mesStockInMaterialBoxService.selectById(Long.valueOf(idArray[i]));
            if(materialBox != null && "1".equals(materialBox.getStatus())){
                materialBox.setStatus("0"); //状态：0初始
                materialBox.setInspectStatus("0"); //质检状态：0未质检
                materialBox.setInspectResult(""); //置空质检结果
                mesStockInMaterialBoxService.update(materialBox);
                //删除库存
                MesStock mesStock = mesStockService.selectMesStockByBoxId(materialBox.getId());
                if(mesStock!=null){
                    mesStockService.deleteMesStockById(mesStock.getId());
                }
                row = row + 1;
                stockInId = materialBox.getStockInId();
            }
        }
        if(stockInId!=null){
            //更新入库单状态
            mesStockInService.updateStockInStatus(stockInId);
        }

        return toAjax(row);
    }

    @GetMapping("/reportStockInInspect")
    public String reportStockInInspect()
    {
        return "mes/wms/stockin/reportStockInInspect";
    }

    @PostMapping("/listReportStockInInspect")
    @ResponseBody
    public TableDataInfo listReportStockInInspect(ReportStockInInspect reportStockInInspect){
        startPage();
        List<ReportStockInInspect> list = mesStockInMaterialBoxService.listReportStockInInspect(reportStockInInspect);
        return getDataTable(list);
    }


    @GetMapping("/reportStockInInspectBar")
    public String reportStockInInspectBar()
    {
        return "mes/wms/stockin/reportStockInInspectBar";
    }

    @PostMapping("/listReportStockInInspectBar")
    @ResponseBody
    public AjaxResult listReportStockInInspectBar(ReportStockInInspect reportStockInInspect){
        List<ReportStockInInspect> list = mesStockInMaterialBoxService.listReportStockInInspect(reportStockInInspect);

        String[] aData = new String[list.size()];
        String[] bData = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            ReportStockInInspect inspect = list.get(i);
            aData[i] = inspect.getMaterialName();
            if(inspect.getBoxNum()!=0 && inspect.getInspectNum()!=0){
                bData[i] = String.valueOf(Math.round(inspect.getInspectNum()*100/inspect.getBoxNum()));
            }else{
                bData[i] = "0";
            }
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("aData",aData);
        jsonObject.put("bData",bData);
        return AjaxResult.success(jsonObject);
    }
    public static String calPercent(double numerator, double denominator){
        double percent = numerator / denominator;
        NumberFormat nt = NumberFormat.getPercentInstance();
        nt.setMinimumFractionDigits(2); // 设置百分数精确度2即保留两位小数
        return nt.format(percent);
    }

    @GetMapping("/selectPos")
    public String selectPos(@RequestParam("shelvesIds") String shelvesIds,
                            @RequestParam("whseId") Long whseId,ModelMap mmap)
    {
        mmap.put("shelvesIds", shelvesIds);
        mmap.put("whseId", whseId);
        return "mes/wms/stockin/selectPos";
    }

    /**
     * 批量上架
     */
    @Log(title = "批量上架", businessType = BusinessType.INSERT)
    @PostMapping("/shelves")
    @ResponseBody
    public AjaxResult shelves(@RequestParam("ids") String shelvesIds,
                              @RequestParam("posId") String posId)
    {
        MesPosition pos = mesPositionService.selectMesPositionById(Long.valueOf(posId));
        Long stockInId = null;
        String[] idArray = Convert.toStrArray(shelvesIds);
        int row = 0;
        for (int i = 0; i < idArray.length; i++) {
            MesStockInMaterialBox materialBox = mesStockInMaterialBoxService.selectById(Long.valueOf(idArray[i]));
            if(materialBox != null && "1".equals(materialBox.getStatus())){
                materialBox.setStatus("3"); //状态：0初始1已打标签2已收货3已上架
                materialBox.setInspectStatus("1"); //质检状态：0未质检1已质检
                materialBox.setInspectResult("1"); //质检结果0未通过1通过
                mesStockInMaterialBoxService.update(materialBox);
                //创建库存，状态为已上架
                MesStock mesStock = mesStockService.selectMesStockByBoxId(materialBox.getId());
                if(mesStock==null){
                    mesStock = mesStockInMaterialBoxService.addMesStock(materialBox);
                }
                mesStock.setStockStatus("2");//库存状态：0待收货1已收货2已上架
                mesStock.setAreaId(pos.getArea().getId());
                mesStock.setPosId(pos.getId());
                mesStock.setPosNo(pos.getPosNo());
                mesStockService.updateMesStock(mesStock);
                row = row + 1;
                stockInId = materialBox.getStockInId();
            }
        }
        if(stockInId!=null){
            //更新入库单状态
            mesStockInService.updateStockInStatus(stockInId);
        }
        return toAjax(row);
    }
    /**
     * 取消上架
     */
    @Log(title = "取消上架", businessType = BusinessType.INSERT)
    @PostMapping("/cancelShelves")
    @ResponseBody
    public AjaxResult cancelShelves(String ids)
    {
        Long stockInId = null;
        String[] idArray = Convert.toStrArray(ids);
        int row = 0;
        for (int i = 0; i < idArray.length; i++) {
            MesStockInMaterialBox materialBox = mesStockInMaterialBoxService.selectById(Long.valueOf(idArray[i]));
            if(materialBox != null && "3".equals(materialBox.getStatus())){
                materialBox.setStatus("1"); //状态：0初始1已打标签2已收货3已上架
                mesStockInMaterialBoxService.update(materialBox);
                //删除库存
                MesStock mesStock = mesStockService.selectMesStockByBoxId(materialBox.getId());
                if(mesStock!=null){
                    mesStockService.deleteMesStockById(mesStock.getId());
                }
                row = row + 1;
                stockInId = materialBox.getStockInId();
            }
        }
        if(stockInId!=null){
            //更新入库单状态
            mesStockInService.updateStockInStatus(stockInId);
        }
        return toAjax(row);
    }
}

