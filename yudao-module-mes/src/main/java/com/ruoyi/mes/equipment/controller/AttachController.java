package com.ruoyi.mes.equipment.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.equipment.domain.Attach;
import com.ruoyi.mes.equipment.service.AttachService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/mes/equ/attach")
public class AttachController extends BaseController {

    private String prefix = "mes/equipment/attach";
    @Autowired
    private AttachService attachService;

    @GetMapping()
    public String attach()
    {
        return prefix + "/view";
    }

    @GetMapping(value = "/selectAttach")
    public String selectAttach(){
        return prefix + "/selectAttach";
    }

    /**
     * 查询公告列表
     */
    @RequiresPermissions("mes:attach:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Attach attach)
    {
        startPage();
        List<Attach> list = attachService.selectAttachList(attach);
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
    @RequiresPermissions("mes:attach:add")
    @Log(title = "销售订单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated Attach attach)
    {
        attach.setCreateBy(getLoginName());
        attach.setStatus("0");
        return toAjax(attachService.insertSelective(attach));
    }

    /**
     * 修改销售
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("attach", attachService.selectByPrimaryKey(id.intValue()));
        return prefix + "/edit";
    }

    /**
     * 修改销售公告
     */
    @RequiresPermissions("mes:attach:edit")
    @Log(title = "销售订单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated Attach attach)
    {
        attach.setUpdateBy(getLoginName());
        return toAjax(attachService.updateByPrimaryKeySelective(attach));
    }

    /**
     * 删除订单
     */
    @RequiresPermissions("mes:attach:remove")
    @Log(title = "销售订单", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(attachService.deleteByPrimaryKey(ids));
    }


    /**
     * 文件导入
     * @return
     */

    @Log(title = "备件台账", businessType = BusinessType.IMPORT)
    @RequiresPermissions("mes:attach:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Attach> util = new ExcelUtil<>(Attach.class);
        //System.out.println(file.getInputStream());
        List<Attach> userList = util.importExcel(file.getInputStream());
        String message = attachService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<Attach> util = new ExcelUtil<Attach>(Attach.class);
        return util.importTemplateExcel("备件台账");
    }


}
