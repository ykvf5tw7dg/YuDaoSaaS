package com.ruoyi.mes.sales.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import cn.hutool.core.util.NumberUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.material.domain.Material;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.sales.domain.MesSalesMaterial;
import com.ruoyi.mes.sales.service.IMesSalesMaterialService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售产品清单Controller
 * 
 * @author robin
 * @date 2022-12-13
 */
@Controller
@RequestMapping("/mes/sales/material")
public class MesSalesMaterialController extends BaseController
{
    private String prefix = "mes/sales/material";

    @Autowired
    private IMesSalesMaterialService mesSalesMaterialService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    //@RequiresPermissions("mes:sales:material:view")
    @GetMapping()
    public String salesMaterial()
    {
        return prefix + "/view";
    }
    @GetMapping("/selectSalesMaterial")
    public String selectSalesMaterial()
    {
        return prefix + "/selectSalesMaterial";
    }

    /**
     * 查询销售产品清单列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesSalesMaterial mesSalesMaterial)
    {
        startPage();
        List<MesSalesMaterial> list = mesSalesMaterialService.selectMesSalesMaterialList(mesSalesMaterial);
        return getDataTable(list);
    }

    @PostMapping("select/list")
    @ResponseBody
    public List<Map<String,Object>> listSalesMaterial(String materialCode,String saleOrderCode)
    {
        String sql="SELECT b.cover_type as 'coverType',b.cover_color as 'coverColor',FORMAT(b.pipe, 0) as 'pipe',b.mo_order_code as 'moOrderCode',b.sale_order_code as 'saleOrderCode',DATE_FORMAT(b.pre_start_date, '%Y-%m-%d') AS 'preStartDate',DATE_FORMAT(b.pre_finish_date, '%Y-%m-%d') AS 'preFinishDate',a.id,a.sales_id AS salesId, a.material_name AS material, a.material_code AS materialCode, a.mid AS mid, a.model, a.unit_name AS unitName, b.pay_date as payDate, b.customer,b.customer_code as customerCode, a.sales_num as salesNum, a.unfinish_num as unfinishNum,IFNULL(a.weight,0) as weight FROM mes_sales_material a LEFT JOIN mes_sales b on a.sales_id=b.sales_code WHERE a.status in ('0','1') and isnull(a.pid)";
        if(StringUtils.isNotEmpty(materialCode)){
            sql+=" and a.unfinish_num>0 and a.material_code='"+materialCode+"'";
        }else{
            //sql+=" and 1=0";
        }
        if(StringUtils.isNotEmpty(saleOrderCode)){
            sql+= " and b.sale_order_code like '%" + saleOrderCode + "%'";
        }
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql);
        /*if (list != null && list.size() > 0){
            Iterator<Map<String,Object>> iterator = list.iterator();
            while (iterator.hasNext()){
                Map<String,Object> map = iterator.next();
                String salesId = map.get("salesId") + "";
                List<Map<String,Object>> mapList = jdbcTemplate.queryForList(" select id from mes_sales_material where sales_id = '" + salesId + "' and isnull(pid) and unfinish_num>0 and status = '1'");
                if (mapList != null && mapList.size() > 0){
                    iterator.remove();
                }
            }
        }*/
        return list;
    }
    @PostMapping("select/group")
    @ResponseBody
    public List<Map<String,Object>> listGroup(String groupNameCode)
    {
        String sql="select DISTINCT a.material_name as material,a.material_code as materialCode, a.mid AS mid,a.model,a.unit_name as unitName from mes_sales_material a where a.status in ('0','1') and isnull(a.pid)";
        if(StringUtils.isNotEmpty(groupNameCode)){
            sql+=" and a.group_name_code='"+groupNameCode+"' and a.unfinish_num>0";
        }else{
            sql+=" and a.unfinish_num > 0 ";
        }
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql);
        return list;
    }
    /**
     * 导出销售产品清单列表
     */
    @RequiresPermissions("mes:sales:material:export")
    @Log(title = "销售产品清单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesSalesMaterial mesSalesMaterial)
    {
        List<MesSalesMaterial> list = mesSalesMaterialService.selectMesSalesMaterialList(mesSalesMaterial);
        ExcelUtil<MesSalesMaterial> util = new ExcelUtil<MesSalesMaterial>(MesSalesMaterial.class);
        return util.exportExcel(list, "销售产品清单数据");
    }

    /**
     * 新增销售产品清单
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存销售产品清单
     */
    //@RequiresPermissions("mes:sales:material:add")
    @Log(title = "销售产品清单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesSalesMaterial mesSalesMaterial)
    {
        return toAjax(mesSalesMaterialService.insertMesSalesMaterial(mesSalesMaterial));
    }

    /**
     * 修改销售产品清单
     */
    //@RequiresPermissions("mes:sales:material:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesSalesMaterial mesSalesMaterial = mesSalesMaterialService.selectMesSalesMaterialById(id);
        mmap.put("mesSalesMaterial", mesSalesMaterial);
        return prefix + "/edit";
    }

    /**
     * 修改保存销售产品清单
     */
    //@RequiresPermissions("mes:sales:material:edit")
    @Log(title = "销售产品清单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesSalesMaterial mesSalesMaterial)
    {
        return toAjax(mesSalesMaterialService.updateMesSalesMaterial(mesSalesMaterial));
    }

    @PostMapping("/updateWeight")
    @ResponseBody
    public AjaxResult updateWeight(@RequestBody List<Map<String,Integer>> objectList)
    {
        if(objectList.size()>0) {
            List<Object[]> list=new ArrayList<>();
            for(Map<String,Integer> map:objectList){
                Object[] objects={map.get("weight"),map.get("id")};
                list.add(objects);
            }
            jdbcTemplate.batchUpdate("update mes_sales_material set weight=? where id=?", list);
        }
        return toAjax(1);
    }

    /**
     * 删除销售产品清单
     */
    //@RequiresPermissions("mes:sales:material:remove")
    @Log(title = "销售产品清单", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesSalesMaterialService.deleteMesSalesMaterialByIds(ids));
    }
    /**
     * 删除销售产品清单
     */
    //@RequiresPermissions("mes:sales:material:remove")
    @Log(title = "销售产品清单", businessType = BusinessType.DELETE)
    @PostMapping( "/removeOther")
    @ResponseBody
    public AjaxResult remove(MesSalesMaterial mesSalesMaterial)
    {
        MesSalesMaterial newSales=mesSalesMaterialService.selectMesSalesMaterialByOne(mesSalesMaterial);
        if(newSales==null){
            return toAjax(1);
        }else {
            return toAjax(mesSalesMaterialService.deleteMesSalesMaterialById(newSales.getId()));
        }
    }

    public static void main(String[] args) {
        BigDecimal bg=BigDecimal.valueOf(NumberUtil.add(0.01,0.1050));
        System.out.println(bg);
        BigDecimal s=NumberUtil.round(bg,2);
        System.out.println(s);

        BigDecimal bg1=BigDecimal.valueOf(NumberUtil.add(1000,2000));
        System.out.println(bg1);
        BigDecimal s1=NumberUtil.round(bg1,2);
        System.out.println(s1);

    }
}
