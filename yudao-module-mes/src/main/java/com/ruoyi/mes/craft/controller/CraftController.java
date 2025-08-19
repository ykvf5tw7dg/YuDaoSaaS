package com.ruoyi.mes.craft.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.service.ICraftService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工艺管理Controller
 *
 * @author robin
 * @date 2022-03-16
 */
@Controller
@RequestMapping("/mes/craft")
public class CraftController extends BaseController
{
    private String prefix = "mes/craft";

    @Autowired
    private ICraftService craftService;

    @GetMapping()
    public String craft()
    {
        return prefix + "/view";
    }

    /**
     * 查询工艺管理列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Craft craft)
    {
        startPage();
        List<Craft> list = craftService.selectCraftList(craft);
        return getDataTable(list);
    }

    /**
     * 导出工艺管理列表
     */
    @Log(title = "工艺管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Craft craft)
    {
        List<Craft> list = craftService.selectCraftList(craft);
        ExcelUtil<Craft> util = new ExcelUtil<Craft>(Craft.class);
        return util.exportExcel(list, "工艺管理数据");
    }

    /**
     * 新增工艺管理
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存工艺管理
     */
    @Log(title = "工艺管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Craft craft)
    {
        return toAjax(craftService.insertCraft(craft));
    }

    /**
     * 修改工艺管理
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        Craft craft = craftService.selectCraftById(id);
        mmap.put("craft", craft);
        return prefix + "/edit";
    }

    /**
     * 修改保存工艺管理
     */
    @Log(title = "工艺管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Craft craft)
    {
        return toAjax(craftService.updateCraft(craft));
    }

    /**
     * 删除工艺管理
     */
    @Log(title = "工艺管理", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(craftService.deleteCraftByIds(ids));
    }

    @Log(title = "工艺管理", businessType = BusinessType.IMPORT)
    //@RequiresPermissions("system:user:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Craft> util = new ExcelUtil<Craft>(Craft.class);
        //System.out.println(file.getInputStream());
        List<Craft> userList = util.importExcel(file.getInputStream());
        String message = craftService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<Craft> util = new ExcelUtil<Craft>(Craft.class);
        return util.importTemplateExcel("工序数据");
    }



    @GetMapping("/binding/{id}")
    public String binding(@PathVariable("id") Long id, ModelMap mmap)
    {
        Craft craft = craftService.selectCraftById(id);
        mmap.put("craft", craft);
        return prefix + "/binding";
    }


    @PostMapping("/bindingSave")
    @ResponseBody
    public AjaxResult bindingSave(@RequestBody @Validated Craft craft)
    {
        return toAjax(craftService.bindingMaterial(craft));
    }



    @GetMapping("/bindingCraft/{id}")
    public String bindingCraft(@PathVariable("id") Long id, ModelMap mmap)
    {
        Craft craft = craftService.selectCraftById(id);
        mmap.put("craft", craft);
        return prefix + "/bindingCraft";
    }



    @PostMapping("/bindingCraftSave")
    @ResponseBody
    public AjaxResult bindingCraftSave(@Validated Craft craft)
    {
        return toAjax(craftService.updateCraft(craft));
    }


}
