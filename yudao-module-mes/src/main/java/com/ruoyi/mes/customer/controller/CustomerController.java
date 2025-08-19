package com.ruoyi.mes.customer.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.customer.domain.Customer;
import com.ruoyi.mes.customer.service.ICustomerService;
import com.ruoyi.mes.supplier.domain.Supplier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 设备 信息操作处理
 *
 * @author robin
 */
@Controller
@RequestMapping("/mes/customer")
public class CustomerController extends BaseController
{
    private String prefix = "mes/customer";

    @Autowired
    private ICustomerService customerService;

    @GetMapping()
    public String customer()
    {
        return prefix + "/view";
    }

    /**
     * 查询公告列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Customer customer)
    {
        startPage();
        List<Customer> list = customerService.selectCustomerList(customer);
        return getDataTable(list);
    }

    /**
     * 新增公告
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存公告
     */
    @Log(title = "客户", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated Customer customer)
    {
        customer.setCreateBy(getLoginName());
        return toAjax(customerService.insertCustomer(customer));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("customer", customerService.selectCustomerById(id));
        return prefix + "/edit";
    }

    /**
     * 修改保存公告
     */
    @Log(title = "客户", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated Customer customer)
    {
        customer.setUpdateBy(getLoginName());
        return toAjax(customerService.updateCustomer(customer));
    }

    /**
     * 删除公告
     */
    @Log(title = "客户", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(customerService.deleteCustomerByIds(ids));
    }

    @Log(title = "客户管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Customer> util = new ExcelUtil<Customer>(Customer.class);
        //System.out.println(file.getInputStream());
        List<Customer> userList = util.importExcel(file.getInputStream());
        String message = customerService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<Customer> util = new ExcelUtil<Customer>(Customer.class);
        return util.importTemplateExcel("客户数据");
    }
}
