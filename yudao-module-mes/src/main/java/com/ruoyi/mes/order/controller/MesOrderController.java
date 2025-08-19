package com.ruoyi.mes.order.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.equipment.domain.Equipment;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.service.IMesOrderService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工单管理Controller
 *
 * @author robin
 * @date 2022-03-20
 */
@Controller
@RequestMapping("/mes/work/order")
public class MesOrderController extends BaseController
{
    private String prefix = "mes/work/order";

    @Autowired
    private IMesOrderService mesOrderService;

    @GetMapping()
    public String order()
    {
        return prefix + "/view";
    }

    /**
     * 查询工单管理列表
     */
    @RequiresPermissions("mes:order:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesOrder mesOrder)
    {
        startPage();
        Map<String,Object> params=mesOrder.getParams();
        params.put("loginName",getLoginName());
        List<MesOrder> list = mesOrderService.selectMesOrderList(mesOrder);
        return getDataTable(list);
    }

    /**
     * 导出工单管理列表
     */
    @Log(title = "工单管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesOrder mesOrder)
    {
        List<MesOrder> list = mesOrderService.selectMesOrderList(mesOrder);
        ExcelUtil<MesOrder> util = new ExcelUtil<MesOrder>(MesOrder.class);
        return util.exportExcel(list, "工单管理数据");
    }

    /**
     * 新增工单管理
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存工单管理
     */
    @Log(title = "工单管理", businessType = BusinessType.INSERT)
    @RequiresPermissions("mes:order:add")
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesOrder mesOrder)
    {
        return toAjax(mesOrderService.insertMesOrder(mesOrder));
    }

    /**
     * 修改工单管理
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesOrder mesOrder = mesOrderService.selectMesOrderById(id);
        mmap.put("mesOrder", mesOrder);
        return prefix + "/edit";
    }
    /**
     * 修改工单管理
     */
    @GetMapping("/editOrder")
    public String editOrder()
    {
        return prefix + "/editOrder";
    }

    /**
     * 修改保存工单管理
     */
    @Log(title = "工单管理", businessType = BusinessType.UPDATE)
    @RequiresPermissions("mes:order:edit")
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesOrder mesOrder)
    {
        return toAjax(mesOrderService.updateMesOrder(mesOrder));
    }



    @RequiresPermissions("mes:order:batchAudit")
    @PostMapping( "/batchAudit")
    @ResponseBody
    public AjaxResult batchAudit(String ids)
    {
        if (StringUtils.isNotEmpty(ids)) {
            String[] arr = ids.split(",");
            for (String id : arr) {
                MesOrder mesOrder = mesOrderService.selectMesOrderById(Long.valueOf(id));
                if (mesOrder.getStatus().equals("10")){
                    mesOrder.setStatus("30");
                } else {
                    continue;
                }
                mesOrderService.updateMesOrder(mesOrder);
            }
        }
        return success();
    }



    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesOrder mesOrder = mesOrderService.selectMesOrderById(id);
        mmap.put("mesOrder", mesOrder);
        return prefix + "/detail";
    }

    /**
     * 删除工单管理
     */
    @Log(title = "工单管理", businessType = BusinessType.DELETE)
    @RequiresPermissions("mes:order:remove")
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesOrderService.deleteMesOrderByIds(ids));
    }


    @Log(title = "生产工单", businessType = BusinessType.IMPORT)
    @RequiresPermissions("mes:order:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesOrder> util = new ExcelUtil<MesOrder>(MesOrder.class);
        //System.out.println(file.getInputStream());
        List<MesOrder> userList = util.importExcel(file.getInputStream());
        String message = mesOrderService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesOrder> util = new ExcelUtil<MesOrder>(MesOrder.class);
        return util.importTemplateExcel("生产工单数据");
    }

    @PostMapping("/checkStatus")
    @ResponseBody
    public AjaxResult checkStatus(MesOrder mesOrder)
    {
        List<MesOrder> orderList=mesOrderService.selectMesOrderList(mesOrder);
        if(orderList.size()>0){
            return toAjax(1);
        }
        return toAjax(0);
    }




}
