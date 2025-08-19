package com.ruoyi.mes.check.controller;

import java.util.List;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.check.domain.MesCheckItem;
import com.ruoyi.mes.check.service.IMesCheckItemService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 检验项目Controller
 * 
 * @author robin
 * @date 2022-12-09
 */
@Controller
@RequestMapping("/mes/check/item")
public class MesCheckItemController extends BaseController
{
    private String prefix = "mes/check/item";

    @Autowired
    private IMesCheckItemService mesCheckItemService;

    @RequiresPermissions("mes:check:item:view")
    @GetMapping()
    public String checkitem()
    {
        return prefix + "/view";
    }

    @GetMapping("/selectItem")
    public String selectItem()
    {
        return prefix + "/selectItem";
    }
    @GetMapping("/editItem")
    public String editItem()
    {
        return prefix + "/editItem";
    }

    /**
     * 查询检验项目列表
     */
    @RequiresPermissions("mes:check:item:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCheckItem mesCheckItem)
    {
        startPage();
        List<MesCheckItem> list = mesCheckItemService.selectMesCheckItemList(mesCheckItem);
        return getDataTable(list);
    }

    /**
     * 导出检验项目列表
     */
    @RequiresPermissions("mes:check:item:export")
    @Log(title = "检验项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCheckItem mesCheckItem)
    {
        List<MesCheckItem> list = mesCheckItemService.selectMesCheckItemList(mesCheckItem);
        ExcelUtil<MesCheckItem> util = new ExcelUtil<MesCheckItem>(MesCheckItem.class);
        return util.exportExcel(list, "检验项目数据");
    }

    /**
     * 新增检验项目
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存检验项目
     */
    @RequiresPermissions("mes:check:item:add")
    @Log(title = "检验项目", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheckItem mesCheckItem)
    {
        return toAjax(mesCheckItemService.insertMesCheckItem(mesCheckItem));
    }

    /**
     * 修改检验项目
     */
    @RequiresPermissions("mes:check:item:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheckItem mesCheckItem = mesCheckItemService.selectMesCheckItemById(id);
        mmap.put("mesCheckItem", mesCheckItem);
        return prefix + "/edit";
    }

    /**
     * 修改保存检验项目
     */
    @RequiresPermissions("mes:check:item:edit")
    @Log(title = "检验项目", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheckItem mesCheckItem)
    {
        return toAjax(mesCheckItemService.updateMesCheckItem(mesCheckItem));
    }

    /**
     * 删除检验项目
     */
    @RequiresPermissions("mes:check:item:remove")
    @Log(title = "检验项目", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckItemService.deleteMesCheckItemByIds(ids));
    }
}
