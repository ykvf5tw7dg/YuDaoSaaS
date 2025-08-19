package com.ruoyi.mes.wms.controller;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.sales.domain.MesSalesMaterial;
import com.ruoyi.mes.sales.service.ISalesService;
import com.ruoyi.mes.wms.domain.*;
import com.ruoyi.mes.wms.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author 薛光泽
 * @date 2022-07-20
 */
@Controller
@RequestMapping("/mes/wms/stockout")
public class MesStockOutController extends BaseController
{
    private String prefix = "mes/wms/stockout";

    @Autowired
    private DictService dictService;

    @Autowired
    private IMesWarehouseService mesWarehouseService;

    @Autowired
    private IMesStockOutService mesStockOutService;

    @Autowired
    private IMesStockOutMaterialService mesStockOutMaterialService;

    @Autowired
    private IMesStockService mesStockService;

    @Autowired
    private IMesStockOutMaterialAllocationService mesStockOutMaterialAllocationService;

    @Autowired
    private IMesPositionService positionService;

    @Autowired
    private IMesStockPickingService mesStockPickingService;

    @Autowired
    private IMesStockPickingMaterialService mesStockPickingMaterialService;

    @GetMapping()
    public String stockout()
    {
        return prefix + "/view";
    }

    @GetMapping("/view4sales/{salesId}")
    public String view4sales(@PathVariable("salesId") String salesId,ModelMap mmap)
    {
        mmap.put("salesId", salesId);
        return prefix + "/view4sales";
    }

    /**
     * 查询列表
     */
    @Autowired
    JdbcTemplate jdbcTemplate;
    @PostMapping("/list4sales")
    @ResponseBody
    public TableDataInfo list4sales(MesSalesMaterial mesSalesMaterial)
    {
        String sql="select a.id as id,a.stock_out_no as stockOutNo,a.stock_out_status as stockOutStatus,a.stock_out_type as stockOutType,a.destination,a.out_date as outDate,a.receiver,a.receiver_phone as receiverPhone,b.material_name as materialName,b.material_id as materialId,b.material_type as materialType,b.group_name as groupName,b.unit_name as unitName,a.item1,b.whse_id as whseId,b.num from mes_wms_stock_out a LEFT JOIN mes_wms_stock_out_material b on a.id=b.stock_out_id where a.item1=? and b.material_id=?";
        Object[] objects={mesSalesMaterial.getSalesId(),mesSalesMaterial.getMaterialCode()};
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql,objects);
        return getDataTable(list);
    }
    /**
     * 查询列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockOut mesStockOut)
    {
        startPage();
        List<MesStockOut> list = mesStockOutService.selectMesStockOutList(mesStockOut);
        return getDataTable(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockOut mesStockOut)
    {
        List<MesStockOut> list = mesStockOutService.selectMesStockOutList(mesStockOut);
        ExcelUtil<MesStockOut> util = new ExcelUtil<MesStockOut>(MesStockOut.class);
        return util.exportExcel(list, "出库数据");
    }


    /**
     * 新增
     */
    @GetMapping("/add")
    public String add(ModelMap mmap)
    {
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        List<SelectDictData> dictDataList = dictService.getType("mes_stock_out_type");
        mmap.put("stockOutTypes", dictDataList);
        List<SelectDictData> dictDataList2 = dictService.getType("mes_stock_out_status");
        mmap.put("stockOutStatuss", dictDataList2);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        return prefix + "/add";
    }
    /**
     * 新增
     */
    @GetMapping("/add4sales/{salesId}")
    public String add4sales(@PathVariable("salesId") String salesId,ModelMap mmap)
    {
        mmap.put("userName", ShiroUtils.getSysUser().getUserName());
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        mmap.put("item1", salesId);
        return prefix + "/add4sales";
    }

    /**
     * 新增保存
     */
    @Autowired
    private ISalesService salesService;
    @Log(title = "出库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesStockOut mesStockOut)
    {
        if(mesStockOutService.insertMesStockOut(mesStockOut)>0){
            String strMaterial=mesStockOut.getMaterialList();
            if(StringUtils.startsWith(strMaterial,"[") && StringUtils.endsWith(strMaterial,"]")){
                List<MesStockOutMaterial> list= JSON.parseArray(strMaterial,MesStockOutMaterial.class);
                if(list.size()>0) {
                    for (MesStockOutMaterial salesMaterial : list) {
                        salesService.updateStock(mesStockOut.getItem1(),salesMaterial.getMaterialId(),salesMaterial.getNum());
                    }
                }
            }
            return toAjax(1);
        }else{
            return toAjax(0);
        }
        //return toAjax(mesStockOutService.insertMesStockOut(mesStockOut));
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockOut mesStockOut = mesStockOutService.selectMesStockOutById(id);
        mmap.put("mesStockOut", mesStockOut);
        List<SelectDictData> dictDataList = dictService.getType("mes_stock_out_type");
        mmap.put("stockOutTypes", dictDataList);
        List<SelectDictData> dictDataList2 = dictService.getType("mes_stock_out_status");
        mmap.put("stockOutStatuss", dictDataList2);
        List<MesWarehouse> warehouses = mesWarehouseService.selectMesWarehouseList(null);
        mmap.put("warehouses", warehouses);
        return prefix + "/edit";
    }
    /**
     * 修改
     */
    @GetMapping("/edit4sales/{id}")
    public String edit4sales(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockOut mesStockOut = mesStockOutService.selectMesStockOutById(id);
        mmap.put("mesStockOut", mesStockOut);
        return prefix + "/edit4sales";
    }
    /**
     * 修改保存
     */
    @Log(title = "出库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockOut mesStockOut)
    {
        return toAjax(mesStockOutService.updateMesStockOut(mesStockOut));
    }
    /**
     * 修改保存
     */
    @Log(title = "出库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit4Sales")
    @ResponseBody
    public AjaxResult editSave4Sales(MesStockOut mesStockOut)
    {
        return toAjax(mesStockOutService.updateMesStockOut4Sales(mesStockOut));
    }

    /**
     * 删除
     */
    @Log(title = "出库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockOutService.deleteMesStockOutByIds(ids));
    }

    @Log(title = "出库管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockOut> util = new ExcelUtil<MesStockOut>(MesStockOut.class);
        List<MesStockOut> userList = util.importExcel(file.getInputStream());
        String message = mesStockOutService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockOut> util = new ExcelUtil<MesStockOut>(MesStockOut.class);
        return util.importTemplateExcel("出库数据");
    }

    /**
     * 选择物料
     */
    @GetMapping("/selectMaterial")
    public String selectM()
    {
        return prefix + "/selectMaterial";
    }

    @GetMapping("/selectStock")
    public String selectS()
    {
        return prefix + "/selectStock";
    }
    /**
     * 库存预分配
     * @param id
     * @return
     */
    @PostMapping( "/allocation")
    @ResponseBody
    public AjaxResult allocation(String id)
    {
        MesStockOut mesStockOut = mesStockOutService.selectMesStockOutById(Long.valueOf(id));
        //获取物料列表
        MesStockOutMaterial query = new MesStockOutMaterial();
        query.setStockOutId(Long.valueOf(id)); //根据出库单id，获取物料列表
        List<MesStockOutMaterial> list = mesStockOutMaterialService.selectMesStockOutMaterialList(query);
        if(list.size()==0){
            return AjaxResult.error("没有清单需要分配");
        }
        //循环判断库存是否充足
        String res = "";
        for (int i = 0; i < list.size(); i++) {
            MesStockOutMaterial material = list.get(i);
            if(material.getNum().compareTo(BigDecimal.valueOf(0))==0){
                return AjaxResult.error("无效数据，需求数量不能为0");
            }
            //获取该物料当前库存数量，排除预分配、拣货、锁定数量
            MesStock mesStock = mesStockService.getStockSumByOutMaterial(material);
            if(mesStock==null || mesStock.getStockCurrent().compareTo(material.getNum())<0){
                if("".equals(res)){
                    res = material.getMaterialName()+"库存不足";
                }else{
                    res += ","+material.getMaterialName()+"库存不足";
                }
            }
        }
        if(!"".equals(res)){
            return AjaxResult.error(res);
        }
        //库存充足，执行预分配
        for (int i = 0; i < list.size(); i++) {
            MesStockOutMaterial material = list.get(i);
            BigDecimal needNum = material.getNum(); //需求数量
            BigDecimal allocationNum = BigDecimal.valueOf(0); //已分配数量
            //获取库存中所有此物料列表,执行预分配
            List<MesStock> stockList = mesStockService.selectMesStockListByOutMaterial(material);
            for (int k = 0; k < stockList.size(); k++) {
                MesStock stock = stockList.get(k);
                //剩余未分配数量
                BigDecimal remainNum = needNum.subtract(allocationNum);
                //计算该箱可分配数量，库存数-分配数-拣货数-冻结数
                BigDecimal stockNum = stock.getStockCurrent().subtract(stock.getStockAllotment()).subtract(stock.getStockPicking()).subtract(stock.getStockFrozen());

                //创建预分配清单
                MesStockOutMaterialAllocation materialAllocation = new MesStockOutMaterialAllocation();
                materialAllocation.setStockOutId(Long.valueOf(id)); //出库单id
                materialAllocation.setStockOutMaterialId(material.getId()); //出库物料清单id
                materialAllocation.setMaterialId(material.getMaterialId()); //物料id
                materialAllocation.setMaterialName(material.getMaterialName());
                materialAllocation.setStockId(stock.getId()); //库存id
                materialAllocation.setBoxNo(stock.getBoxNo()); //箱号
                MesPosition pos = positionService.selectMesPositionById(stock.getPosId());
                materialAllocation.setPosNo(pos.getPosNo()); //库位号

                if(stockNum.compareTo(remainNum)>-1){
                    //该箱可分配数量满足所需
                    stock.setStockAllotment(stock.getStockAllotment().add(remainNum));
                    allocationNum = allocationNum.add(remainNum);

                    materialAllocation.setAllocationNum(remainNum);
                }else{
                    //该箱可分配数量不够需求
                    stock.setStockAllotment(stock.getStockAllotment().add(stockNum));
                    allocationNum = allocationNum.add(stockNum);
                    materialAllocation.setAllocationNum(stockNum);
                }
                mesStockOutMaterialAllocationService.insert(materialAllocation);
                mesStockService.updateMesStock(stock);
                if (allocationNum == needNum){
                    //分配完毕,下一个物料
                    break;
                }
            }
        }
        MesStockOut stockOut = mesStockOutService.selectMesStockOutById(Long.valueOf(id));
        stockOut.setStockOutStatus("1"); //已分配库存
        mesStockOutService.updateMesStockOut(stockOut);
        return AjaxResult.success("操作成功");
    }

    /**
     * 激活拣货
     * @param id
     * @return
     */
    @PostMapping( "/picking")
    @ResponseBody
    public AjaxResult picking(String id)
    {
        MesStockOut stockOut = mesStockOutService.selectMesStockOutById(Long.valueOf(id));
        stockOut.setStockOutStatus("2"); //激活拣货
        mesStockOutService.updateMesStockOut(stockOut);

        //自动计算编号
        String datetime = DateUtils.dateTime();
        String maxNo = mesStockPickingService.getMaxNo(datetime);
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        String no = getCodeOfSix(datetime,newNo);

        //创建拣货单
        MesStockPicking stockPicking = new MesStockPicking();
        stockPicking.setStockPickingNo(no);
        stockPicking.setStockPickingStatus("0");
        stockPicking.setStockOutId(stockOut.getId());
        stockPicking.setStockOutNo(stockOut.getStockOutNo());
        stockPicking.setOutDate(stockOut.getOutDate());
        stockPicking.setReceiver(stockOut.getReceiver());
        stockPicking.setReceiverPhone(stockOut.getReceiverPhone());
        stockPicking.setCreateTime(DateUtils.getNowDate());
        stockPicking.setCreateBy(ShiroUtils.getSysUser().getUserName());
        mesStockPickingService.insert(stockPicking);

        //创建拣货清单
        MesStockOutMaterial query = new MesStockOutMaterial();
        query.setStockOutId(stockOut.getId());
        List<MesStockOutMaterial> list = mesStockOutMaterialService.selectMesStockOutMaterialList(query);
        for (int i = 0; i < list.size(); i++) {
            MesStockOutMaterial material = list.get(i);

            //创建清单
            MesStockPickingMaterial  pickingMaterial = new MesStockPickingMaterial();
            pickingMaterial.setStockPickingId(stockPicking.getId());
            pickingMaterial.setMaterialId(material.getMaterialId());
            pickingMaterial.setMaterialName(material.getMaterialName());
            pickingMaterial.setMaterialType(material.getMaterialType());
            pickingMaterial.setMaterialTypeCode(material.getMaterialTypeCode());
            pickingMaterial.setGroupName(material.getGroupName());
            pickingMaterial.setGroupNameCode(material.getGroupNameCode());
            pickingMaterial.setNum(material.getNum());
            pickingMaterial.setUnitName(material.getUnitName());
            pickingMaterial.setBatchId(material.getBatchId());
            pickingMaterial.setSupplierCode(material.getSupplierCode());
            pickingMaterial.setOutDate(stockPicking.getOutDate());
            //获取预分配数据
            MesStockOutMaterialAllocation query1 = new MesStockOutMaterialAllocation();
            query1.setStockOutMaterialId(material.getId());
            List<MesStockOutMaterialAllocation> list1 = mesStockOutMaterialAllocationService.selectList(query1);
            String allStockId = "";
            String allPosNo = "";
            String allNum = "";
            for (int j = 0; j < list1.size(); j++) {
                if("".equals(allStockId)){
                    allStockId += list1.get(j).getStockId();
                }else{
                    allStockId += "," + list1.get(j).getStockId();
                }
                if("".equals(allPosNo)){
                    allPosNo += list1.get(j).getPosNo();
                }else{
                    allPosNo += "," + list1.get(j).getPosNo();
                }
                if("".equals(allNum)){
                    allNum += list1.get(j).getAllocationNum();
                }else{
                    allNum += "," + list1.get(j).getAllocationNum();
                }
            }
            pickingMaterial.setAllStockId(allStockId);
            pickingMaterial.setAllPosNo(allPosNo);
            pickingMaterial.setAllNum(allNum);

            mesStockPickingMaterialService.insert(pickingMaterial);
        }

        return AjaxResult.success("操作成功");
    }

    /**
     * 将数值拼接成对应的位数
     * @param prefix  前缀："LSH"+yyyyMMdd
     * @param nowNum  当前要生成的数字
     * @return 拼接好的流水号
     */
    public static String getCodeOfSix(String prefix,int nowNum ) {
        //需要返回的code
        StringBuilder codeSb = new StringBuilder();
        //需要拼接的数字
        StringBuilder numSb = new StringBuilder();
        //封装的数字对象，里面 value 加了 volatile关键字，保证了线程安全
        AtomicInteger count = new AtomicInteger(nowNum);

        //将数值补足为3位字符串
        if (count.get() < 10) {
            numSb.append("00").append(count.get());
        } else if(count.get() < 100){
            numSb.append("0").append(count.get());
        }else if (count.get() >= 100) {
            numSb.append(count.get());
        }

        //先拼接前缀
        codeSb.append(prefix);
        //再拼接数字
        codeSb.append(numSb);
        return codeSb.toString();
    }
}
