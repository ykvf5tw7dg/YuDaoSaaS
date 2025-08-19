package com.ruoyi.mes.wms.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockIn;
import com.ruoyi.mes.wms.domain.MesWarehouse;
import com.ruoyi.mes.wms.service.IMesStockInService;
import com.ruoyi.mes.wms.service.IMesWarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
@Controller
@RequestMapping("/mes/wms/stockin")
public class MesStockInController extends BaseController
{
    private String prefix = "mes/wms/stockin";

    @Autowired
    private DictService dictService;

    @Autowired
    private IMesStockInService mesStockInService;

    @Autowired
    private IMesWarehouseService mesWarehouseService;

    @GetMapping()
    public String stockin()
    {
        return prefix + "/view";
    }
    @GetMapping("/view4order/{orderId}")
    public String view4order(@PathVariable("orderId") String orderId,ModelMap mmap)
    {
        mmap.put("orderId", orderId);
        return prefix + "/view4order";
    }
    /**
     * 查询列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockIn mesStockIn)
    {
        startPage();
        List<MesStockIn> list = mesStockInService.selectMesStockInList(mesStockIn);
        return getDataTable(list);
    }
    /**
     * 查询列表
     */
    @Autowired
    JdbcTemplate jdbcTemplate;
    @PostMapping("/list4order")
    @ResponseBody
    public TableDataInfo list4order(MesStockIn mesStockIn)
    {
        String sql="SELECT a.id AS id, a.stock_in_no AS stockInNo, a.stock_in_status AS stockInStatus, a.stock_in_type AS stockInType,a.create_by as createBy,a.receive_date as receiveDate,a.whse_id as whseId,a.whse_name as whseName,a.supplier,a.item1,b.price," +
                " b.material_name AS materialName, b.material_type AS materialType, b.material_type_code AS materialTypeCode, b.group_name AS groupName, b.group_name_code AS groupNameCode, b.unit_name AS unitName, b.num,b.model,b.material_id as materialId FROM mes_wms_stock_in a " +
                "LEFT JOIN mes_wms_stock_in_material b ON a.id = b.stock_in_id WHERE a.item1 = ?";
        Object[] objects={mesStockIn.getItem1()};
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql,objects);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockIn mesStockIn)
    {
        List<MesStockIn> list = mesStockInService.selectMesStockInList(mesStockIn);
        ExcelUtil<MesStockIn> util = new ExcelUtil<MesStockIn>(MesStockIn.class);
        return util.exportExcel(list, "入库数据");
    }

    /**
     * 新增
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        List<SelectDictData> dictDataList = dictService.getType("mes_stock_in_type");
        mmap.put("stockInTypes", dictDataList);
        List<SelectDictData> dictDataList2 = dictService.getType("mes_stock_in_status");
        mmap.put("stockInStatuss", dictDataList2);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        mmap.put("curDate", DateUtils.getDate());
        return prefix + "/add";
    }

    /**
     * 新增保存
     */
    @Log(title = "入库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockIn mesStockIn)
    {
        return toAjax(mesStockInService.insertMesStockIn(mesStockIn));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockIn mesStockIn = mesStockInService.selectMesStockInById(id);
        mmap.put("mesStockIn", mesStockIn);
        List<SelectDictData> dictDataList = dictService.getType("mes_stock_in_type");
        mmap.put("stockInTypes", dictDataList);
        List<SelectDictData> dictDataList2 = dictService.getType("mes_stock_in_status");
        mmap.put("stockInStatuss", dictDataList2);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        return prefix + "/edit";
    }

    /**
     * 修改保存
     */
    @Log(title = "入库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockIn mesStockIn)
    {
        return toAjax(mesStockInService.updateMesStockIn(mesStockIn));
    }    /**
     * 修改保存
     */
    @Log(title = "入库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit4order")
    @ResponseBody
    public AjaxResult editSave4Order(MesStock mesStock)
    {
        return toAjax(mesStockInService.updateMesStockIn4Order(mesStock));
    }

    /**
     * 打印标签
     */
    @GetMapping("/createLabel/{id}")
    public String createLabel(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockIn mesStockIn = mesStockInService.selectMesStockInById(id);
        mmap.put("mesStockIn", mesStockIn);
        return prefix + "/createLabel";
    }

    /**
     * 删除
     */
    @Log(title = "入库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockInService.deleteMesStockInByIds(ids));
    }

    @Log(title = "入库管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockIn> util = new ExcelUtil<MesStockIn>(MesStockIn.class);
        List<MesStockIn> userList = util.importExcel(file.getInputStream());
        String message = mesStockInService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockIn> util = new ExcelUtil<MesStockIn>(MesStockIn.class);
        return util.importTemplateExcel("入库数据");
    }

    /**
     * 选择物料
     */
    @GetMapping("/selectMaterial")
    public String selectM()
    {
        return prefix + "/selectMaterial";
    }

    /**
     * 初始化箱明细
     * */
    @PostMapping( "/initBoxList")
    @ResponseBody
    public AjaxResult initBoxList(Long id)
    {
        return toAjax(mesStockInService.initBoxList(id));
    }
}
