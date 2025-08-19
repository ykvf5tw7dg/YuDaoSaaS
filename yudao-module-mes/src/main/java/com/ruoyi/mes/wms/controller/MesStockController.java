package com.ruoyi.mes.wms.controller;

import com.alibaba.fastjson.JSONArray;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.json.JSONObject;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.material.domain.Material;
import com.ruoyi.mes.material.service.IMaterialService;
import com.ruoyi.mes.wms.domain.*;
import com.ruoyi.mes.wms.service.*;
import com.ruoyi.mes.wms.vo.ReportStock;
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
@RequestMapping("/mes/wms/old/stock")
public class MesStockController extends BaseController
{
    private String prefix = "mes/wms/stock";

    @Autowired
    private IMesStockService mesStockService;

    @Autowired
    private IMesStockInService mesStockInService;

    @Autowired
    private IMesStockInMaterialBoxService materialBoxService;

    @Autowired
    private IMesPositionService mesPositionService;

    @Autowired
    private IMesWarehouseService mesWarehouseService;

    @Autowired
    private DictService dictService;

    @Autowired
    private IMaterialService materialService;

    @Autowired
    private IMesStockInMaterialBoxService mesStockInMaterialBoxService;

    @Autowired
    private IMesStockOutMaterialService mesStockOutMaterialService;

    @GetMapping()
    public String stock()
    {
        return prefix + "/view";
    }

    /**
     * 查询列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStock mesStock)
    {
        startPage();
        List<MesStock> list = mesStockService.selectMesStockList(mesStock);
        return getDataTable(list);
    }

    @GetMapping("/reportStock")
    public String reportStockInInspectBar()
    {
        return "mes/wms/stock/reportStock";
    }

    @PostMapping("/listReportStock")
    @ResponseBody
    public TableDataInfo listReportStock(ReportStock reportStock)
    {
        startPage();
        List<ReportStock> list = mesStockService.listReportStock(reportStock);
        return getDataTable(list);
    }
    /**
     * 导出列表
     */
    @Log(title = "库存", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStock mesStock)
    {
        List<MesStock> list = mesStockService.selectMesStockList(mesStock);
        ExcelUtil<MesStock> util = new ExcelUtil<MesStock>(MesStock.class);
        return util.exportExcel(list, "库存数据");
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
    @Log(title = "库存", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStock mesStock)
    {
        return toAjax(mesStockService.insertMesStock(mesStock));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStock mesStock = mesStockService.selectMesStockById(id);
        mmap.put("mesStock", mesStock);
        return prefix + "/edit";
    }

    @GetMapping("/editShelves/{id}")
    public String editShelves(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStock mesStock = mesStockService.selectMesStockById(id);
        mmap.put("mesStock", mesStock);

        MesWarehouse warehouse = mesWarehouseService.selectMesWarehouseById(mesStock.getWhseId());
        MesPosition query=null;
        if(warehouse!=null){
            mmap.put("whseName", warehouse.getWhseName());
            query = new MesPosition();
            query.setWarehouse(warehouse);
            List<MesPosition> list = mesPositionService.selectMesPositionList(query);
            mmap.put("positions", list);
        }else{
            mmap.put("whseName", "");
        }

        return prefix + "/editShelves";
    }

    /**
     * 修改保存
     */
    @Log(title = "库存", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStock mesStock)
    {
        MesStockInMaterialBox box = materialBoxService.selectById(mesStock.getBoxId());
        if(box!=null){
            if("1".equals(mesStock.getStockStatus())){
                //库存状态：0初始、1已收货、2已上架，库存是入库箱明细“打印箱标签”后拷贝而来，少了一个打印箱标签状态
                //入库单箱明细状态：0初始、1已打标签、2已收货、3已上架
                box.setStatus("2");
            }else if("2".equals(mesStock.getStockStatus())){
                box.setStatus("3");
            }
            materialBoxService.update(box);
            //入库单状态
            mesStockInService.updateStockInStatus(mesStock.getStockInId());
        }

        return toAjax(mesStockService.updateMesStock(mesStock));
    }

    /**
     * 删除
     */
    @Log(title = "库存", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockService.deleteMesStockByIds(ids));
    }

    @Log(title = "库存管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStock> util = new ExcelUtil<MesStock>(MesStock.class);
        List<MesStock> userList = util.importExcel(file.getInputStream());
        String message = mesStockService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStock> util = new ExcelUtil<MesStock>(MesStock.class);
        return util.importTemplateExcel("库存数据");
    }

    /**
     * 收货
     */
    @GetMapping("/receive")
    public String receive()
    {
        return prefix + "/receive";
    }

    /**
     * 收货列表
     */
    @PostMapping("/listReceive")
    @ResponseBody
    public TableDataInfo listReceive(MesStock mesStock)
    {
        startPage();
        List<MesStock> list = mesStockService.selectMesStockListReceive(mesStock);
        return getDataTable(list);
    }


    /**
     * 上架
     */
    @GetMapping("/shelves")
    public String shelves()
    {
        return prefix + "/shelves";
    }

    /**
     * 收货列表
     */
    @PostMapping("/listShelves")
    @ResponseBody
    public TableDataInfo listShelves(MesStock mesStock)
    {
        startPage();
        List<MesStock> list = mesStockService.selectMesStockListShelves(mesStock);
        return getDataTable(list);
    }

    @GetMapping("/listTree")
    @ResponseBody
    public AjaxResult listTree(){
        List<SelectDictData> dictDataList = dictService.getType("mes_material_group");
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < dictDataList.size(); i++) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("title",dictDataList.get(i).getDictLabel());
            jsonObject.put("id",dictDataList.get(i).getDictValue());
            jsonObject.put("type","1");
            Material query = new Material();
            query.setGroupNameCode(dictDataList.get(i).getDictValue());
            List<Material> materialList = materialService.selectMaterialList(query);
            if(materialList.size()>0){
                JSONArray jsonArray2 = new JSONArray();
                for (int j = 0; j < materialList.size(); j++) {
                    JSONObject jsonObject2 = new JSONObject();
                    jsonObject2.put("title",materialList.get(j).getMaterialName());
                    jsonObject2.put("id",materialList.get(j).getId());
                    jsonObject2.put("type","2");
                    jsonArray2.add(jsonObject2);
                }
                jsonObject.put("children",jsonArray2);
            }
            jsonArray.add(jsonObject);
        }
        return AjaxResult.success(jsonArray);
    }

    @GetMapping("/listStockCurrent")
    public String listStockCurrent(@RequestParam("materialId") Long materialId,ModelMap mmap)
    {
        mmap.put("materialId", materialId);
        return "mes/wms/stock/listStockCurrent";
    }

    @PostMapping("/listStockCurrentAjax")
    @ResponseBody
    public TableDataInfo listStockCurrentAjax(@RequestParam("materialId") Long materialId)
    {
        MesStock mesStock = new MesStock();
        mesStock.setMaterialId(materialId);
        startPage();
        List<MesStock> list = mesStockService.selectMesStockList(mesStock);
        return getDataTable(list);
    }

    @GetMapping("/listTotalIn")
    public String listTotalIn(@RequestParam("materialId") Long materialId,ModelMap mmap)
    {
        mmap.put("materialId", materialId);
        return "mes/wms/stock/listTotalIn";
    }

    @PostMapping("/listTotalInAjax")
    @ResponseBody
    public TableDataInfo listTotalInAjax(@RequestParam("materialId") Long materialId)
    {
        MesStockInMaterialBox mesStockInMaterialBox = new MesStockInMaterialBox();
        mesStockInMaterialBox.setMaterialId(materialId);
        startPage();
        List<MesStockInMaterialBox> list = mesStockInMaterialBoxService.selectList(mesStockInMaterialBox);
        return getDataTable(list);
    }

    @GetMapping("/listTotalOut")
    public String listTotalOut(@RequestParam("materialId") Long materialId,ModelMap mmap)
    {
        mmap.put("materialId", materialId);
        return "mes/wms/stock/listTotalOut";
    }

    @PostMapping("/listTotalOutAjax")
    @ResponseBody
    public TableDataInfo listTotalOutAjax(@RequestParam("materialId") Long materialId)
    {
        MesStockOutMaterial mesStockOutMaterial = new MesStockOutMaterial();
        mesStockOutMaterial.setMaterialId(materialId);
        startPage();
        List<MesStockOutMaterial> list = mesStockOutMaterialService.selectMesStockOutMaterialList(mesStockOutMaterial);
        return getDataTable(list);
    }
}
