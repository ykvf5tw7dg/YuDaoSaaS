package com.ruoyi.mes.wms.controller;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.wms.domain.*;
import com.ruoyi.mes.wms.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

/**
 * 出库预分配明细(MesStockPickingMaterialPicking)表控制层
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:33
 */
@Controller
@RequestMapping("/mes/wms/stockpickingmaterial/picking")
public class MesStockPickingMaterialPickingController extends BaseController{

    private String prefix = "mes/wms/stockpickingmaterial/picking";
    
    @Autowired
    private IMesStockPickingMaterialPickingService mesStockPickingMaterialPickingService;

    @Autowired
    private IMesStockPickingMaterialService mesStockPickingMaterialService;

    @Autowired
    private IMesStockPickingService mesStockPickingService;

    @Autowired
    private IMesStockOutService mesStockOutService;

    @Autowired
    private IMesStockService mesStockService;

     @GetMapping()
    public String listView()
    {
        return prefix + "/view";
    }
    /**
     * 查询列表
     *
     * @param mesStockPickingMaterialPicking 筛选条件
     * @return 查询结果
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesStockPickingMaterialPicking mesStockPickingMaterialPicking) {
        startPage();
        List<MesStockPickingMaterialPicking> list = mesStockPickingMaterialPickingService.selectList(mesStockPickingMaterialPicking);
        return getDataTable(list);
    }

    @PostMapping("/listApi")
    @ResponseBody
    public AjaxResult listApi(MesStockPickingMaterialPicking mesStockPickingMaterialPicking) {
        List<MesStockPickingMaterialPicking> list = mesStockPickingMaterialPickingService.selectList(mesStockPickingMaterialPicking);
        return AjaxResult.success(list);
    }

    /**
     * 导出列表
     */
    @Log(title = "模块名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesStockPickingMaterialPicking mesStockPickingMaterialPicking)
    {
        List<MesStockPickingMaterialPicking> list = mesStockPickingMaterialPickingService.selectList(mesStockPickingMaterialPicking);
        ExcelUtil<MesStockPickingMaterialPicking> util = new ExcelUtil<MesStockPickingMaterialPicking>(MesStockPickingMaterialPicking.class);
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
    public AjaxResult addSave(MesStockPickingMaterialPicking mesStockPickingMaterialPicking)
    {
        return toAjax(mesStockPickingMaterialPickingService.insert(mesStockPickingMaterialPicking));
    }

    /**
     * 拣货保存
     * @param pickingList
     * @return
     */
    @PostMapping("/addSaveBatch")
    @ResponseBody
    public AjaxResult addSaveBatch(String pickingList)
    {
        List<MesStockPickingMaterialPicking> list = JSON.parseArray(pickingList,MesStockPickingMaterialPicking.class);
        BigDecimal pickNum = BigDecimal.ZERO;

        if(list.size()>0){
            for (int i = 0; i < list.size(); i++) {
                MesStockPickingMaterialPicking picking = list.get(i);
                picking.setStatus("1");

                MesStock stock = mesStockService.selectMesStockById(picking.getStockId());
                if(picking.getId()==null){
                    //更新库存表中的拣货数量
                    stock.setStockPicking(stock.getStockPicking().add(picking.getPickNum()));
                    mesStockService.updateMesStock(stock);

                    mesStockPickingMaterialPickingService.insert(picking);
                }else{
                    //更新库存表中的拣货数量,先还原再更新
                    MesStockPickingMaterialPicking oldPicking = mesStockPickingMaterialPickingService.selectById(picking.getId());
                    stock.setStockPicking(stock.getStockPicking().subtract(oldPicking.getPickNum()).add(picking.getPickNum()));
                    mesStockService.updateMesStock(stock);

                    mesStockPickingMaterialPickingService.update(picking);
                }
                pickNum=pickNum.add(picking.getPickNum()); //计算拣货之和，应当与需求数量一致
            }

            //处理库存表中的预分配数据
            //1.先获取拣货明细对应的物料（左侧表）
            MesStockPickingMaterial mesStockPickingMaterial = mesStockPickingMaterialService.selectById(list.get(0).getStockPickingMaterialId());
            //2.获取物料中设置的预分配库存数据，与本次拣货数据可能不一样
            if(mesStockPickingMaterial.getPickNum().compareTo(BigDecimal.ZERO)==0){
                //不等于0时肯定已经处理过了
                String allStockId = mesStockPickingMaterial.getAllStockId();
                String allNum = mesStockPickingMaterial.getAllNum();

                MesStock mesStock = null;
                if(allStockId.indexOf(",")>-1){
                    String[] ids = allStockId.split(",");
                    String[] nums = allNum.split(",");
                    for (int i = 0; i < ids.length; i++) {
                        mesStock = mesStockService.selectMesStockById(Long.valueOf(ids[i]));
                        mesStock.setStockAllotment(mesStock.getStockAllotment().subtract(new BigDecimal(nums[i])));
                        mesStockService.updateMesStock(mesStock);
                    }
                }else{
                    mesStock = mesStockService.selectMesStockById(Long.valueOf(allStockId));
                    mesStock.setStockAllotment(mesStock.getStockAllotment().subtract(new BigDecimal(allNum)));
                    mesStockService.updateMesStock(mesStock);
                }
            }

            //更新拣货明细中（左侧表）的已拣货数量
            mesStockPickingMaterial.setPickNum(pickNum);
            mesStockPickingMaterialService.update(mesStockPickingMaterial);

            //更新拣货单状态，所有明细全部拣货完成，才算完成
            MesStockPicking mesStockPicking = mesStockPickingService.selectById(mesStockPickingMaterial.getStockPickingId());
            MesStockPickingMaterial query = new MesStockPickingMaterial();
            query.setStockPickingId(mesStockPicking.getId());
            //获取所有明细
            List<MesStockPickingMaterial> list1 = mesStockPickingMaterialService.selectList(query);
            String stat = "3"; //拣货完成
            for (int i = 0; i < list1.size(); i++) {
                MesStockPickingMaterial material = list1.get(i);
                //只要有一个拣货数量小于需求数量，拣货中（2）
                if(material.getPickNum().compareTo(material.getNum())<0){
                    stat = "2";
                    break;
                }
            }
            if("3".equals(stat)){
                //拣货完成时间
                mesStockPicking.setFinishDate(DateUtils.getNowDate());
            }
            mesStockPicking.setStockPickingStatus(stat);
            mesStockPickingService.update(mesStockPicking);

            //更新出库单状态
            MesStockOut mesStockOut = mesStockOutService.selectMesStockOutById(mesStockPicking.getStockOutId());
            if("3".equals(stat)){
                //拣货完成
                mesStockOut.setStockOutStatus(stat);
                mesStockOutService.updateMesStockOut(mesStockOut);
            }
        }

        return AjaxResult.success(list.size());
    }

    /**
     * 修改
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesStockPickingMaterialPicking mesStockPickingMaterialPicking = mesStockPickingMaterialPickingService.selectById(id);
        mmap.put("mesWmsStockPickingMaterialPicking", mesStockPickingMaterialPicking);
        return prefix + "/edit";
    }
    
    /**
     * 修改保存
     */
    @Log(title = "模块名称", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesStockPickingMaterialPicking mesStockPickingMaterialPicking)
    {
        return toAjax(mesStockPickingMaterialPickingService.update(mesStockPickingMaterialPicking));
    }
    
    /**
     * 删除
     */
    @Log(title = "模块名称", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesStockPickingMaterialPickingService.deleteByIds(ids));
    }
    
    /**
     * 导入
     */
    @Log(title = "模块名称", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesStockPickingMaterialPicking> util = new ExcelUtil<MesStockPickingMaterialPicking>(MesStockPickingMaterialPicking.class);
        List<MesStockPickingMaterialPicking> userList = util.importExcel(file.getInputStream());
        String message = mesStockPickingMaterialPickingService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }
    
    /**
     * 模板
     */
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesStockPickingMaterialPicking> util = new ExcelUtil<MesStockPickingMaterialPicking>(MesStockPickingMaterialPicking.class);
        return util.importTemplateExcel("数据");
    }
    
}

