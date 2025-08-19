package com.ruoyi.mes.sales.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.dbdetail.domain.DbDetail;
import com.ruoyi.mes.dbdetail.service.IDbDetailService;
import com.ruoyi.mes.sales.domain.ProductDetail;
import com.ruoyi.mes.sales.domain.Sales;
import com.ruoyi.mes.sales.service.IMesSalesMaterialService;
import com.ruoyi.mes.sales.service.IProductDetailService;
import com.ruoyi.mes.sales.service.ISalesService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/mes/sales")
public class SalesController extends BaseController{
    private String prefix = "mes/sales";

    @Autowired
    private ISalesService salesService;

    @Autowired
    private IMesSalesMaterialService mesSalesMaterialService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping()
    public String sales()
    {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:sales:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Sales sales)
    {
        startPage();
        List<Sales> list = salesService.selectSalesList(sales);
        if (list != null && list.size() > 0){
            for (Sales s : list){
                if (StringUtils.isNotEmpty(s.getProductCode())){
                    List<Map<String,Object>> mapList = jdbcTemplate
                            .queryForList("select CAST(SUM(quantity) AS CHAR) as 'qty' from mes_sales_products where mo_order_code = '" + s.getMoOrderCode() + "' group by mo_order_code ");
                    if (mapList != null && mapList.size() > 0){
                        s.setQty(mapList.get(0).get("qty") + "");
                    }
                }
            }
        }
        return getDataTable(list);
    }

    /**
     * 销售订单
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增销售订单
     */
    @RequiresPermissions("mes:sales:add")
    @Log(title = "销售订单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated Sales sales)
    {
        Sales equ=salesService.selectSalesByCode(sales.getSalesCode());
        if(equ!=null){
            return AjaxResult.error("销售订单已存在！");
        }
        sales.setCreateBy(getLoginName());
        sales.setStatus("0");
        return toAjax(salesService.insertSales(sales));
    }

    /**
     * 修改销售
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        Sales sales = salesService.selectSalesById(id);
        /*MesSalesMaterial mesSalesMaterial = new MesSalesMaterial();
        mesSalesMaterial.setSalesId(sales.getSalesCode());
        MesSalesMaterial ms = mesSalesMaterialService.selectIndexMaterialInfo(mesSalesMaterial);
        sales.setZongchenCode(ms.getChanpingCode());*/
        mmap.put("sales", sales);
        return prefix + "/edit";
    }

    /**
     * 修改销售
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("sales", salesService.selectSalesById(id));
        return prefix + "/detail";
    }

    /**
     * 修改销售公告
     */
    @RequiresPermissions("mes:sales:edit")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated Sales sales)
    {
        //Sales s = salesService.selectSalesById(sales.getId());
        /*if (s != null && s.getCompleteStatus() != null){
            if (s.getCompleteStatus().equals("1")){
                return error("未调拨完毕，不可以提交");
            }
        }*/
        Object[] objects = new Object[]{sales.getSaleOrderCode(),sales.getMoOrderCode()};
        jdbcTemplate.update("update mes_sales_products set sale_order_code = ? where mo_order_code = ?",objects);
        sales.setUpdateBy(getLoginName());
        return toAjax(salesService.updateSales(sales));
    }



    @RequiresPermissions("mes:sales:batchSubmit")
    @PostMapping("/batchSubmit")
    @ResponseBody
    public AjaxResult batchSubmit(String ids)
    {
        String[] arr = ids.split(",");
        for (String id : arr) {
            Sales sales = salesService.selectSalesById(Long.valueOf(id));
            if (sales.getStatus().equals("0")) {
                Object[] objects = new Object[]{sales.getSaleOrderCode(),sales.getMoOrderCode()};
                jdbcTemplate.update("update mes_sales_products set sale_order_code = ? where mo_order_code = ?",objects);
                sales.setUpdateBy(getLoginName());
                sales.setStatus("1");
                List<JSONObject> list = JSON.parseArray(sales.getMaterialList(), JSONObject.class);
                if (list.size() > 0) {
                    for (JSONObject j : list) {
                        if (j.getBooleanValue("isParent") == true){
                            j.remove("pid");
                        }
                    }
                    sales.setMaterialList(list.toString());
                }
                salesService.updateSales(sales);
            }
        }
        return success();
    }




    /**
     * 删除订单
     */
    @RequiresPermissions("mes:sales:remove")
    @Log(title = "销售订单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(salesService.deleteSalesByIds(ids));
    }

    /**
     * 检测订单的唯一性
     */
    @Log(title = "销售订单", businessType = BusinessType.INSERT)
    @PostMapping("/checkCode")
    @ResponseBody
    public AjaxResult checkCode(@Validated String equCode)
    {
        Sales sales=salesService.selectSalesByCode(equCode);
        if(sales==null){
            return toAjax(0);
        }else{
            return toAjax(1);
        }
    }



    @RequestMapping("/toDiaoboDetail")
    public String toDiaoboDetail(@RequestParam String erpOrder,@RequestParam String sortSeq,
                                 @RequestParam String zongchenCode,@RequestParam String chanpingCode, ModelMap mmap){
        mmap.put("erpOrder", erpOrder);
        mmap.put("sortSeq", sortSeq);
        mmap.put("zongchenCode", zongchenCode);
        mmap.put("chanpingCode", chanpingCode);
        return prefix + "/diaobodetail";
    }


    @Autowired
    private IDbDetailService dbDetailService;

    @PostMapping("/diaoboDetailList")
    @ResponseBody
    public TableDataInfo diaoboDetailList(@RequestParam String erpOrder,@RequestParam String sortSeq,
                                          @RequestParam String zongchenCode,@RequestParam String chanpingCode)
    {
        startPage();
        DbDetail dbDetail = new DbDetail();
        dbDetail.setMoCode(erpOrder);
        dbDetail.setSortSeq(sortSeq);
        dbDetail.setInvCode(zongchenCode);
        dbDetail.setcInvCode(chanpingCode);
        List<DbDetail> list = dbDetailService.selectDbDetailList(dbDetail);

        return getDataTable(list);
    }


    @PostMapping("/queren")
    @ResponseBody
    public AjaxResult queren(String ids)
    {
        return toAjax(salesService.queren(ids));
    }



    @RequestMapping("/toProductDetail")
    public String toProductDetail(@RequestParam String moOrderCode,ModelMap mmap) {
        mmap.put("moOrderCode", moOrderCode);
        return prefix + "/productDetail";
    }


    @Autowired
    private IProductDetailService productDetailService;

    @PostMapping("/productDetailList")
    @ResponseBody
    public TableDataInfo productDetailList(@RequestParam String moOrderCode)
    {
        startPage();
        ProductDetail productDetail = new ProductDetail();
        productDetail.setMoOrderCode(moOrderCode);
        List<ProductDetail> list = productDetailService.selectList(productDetail);
        return getDataTable(list);
    }


}
