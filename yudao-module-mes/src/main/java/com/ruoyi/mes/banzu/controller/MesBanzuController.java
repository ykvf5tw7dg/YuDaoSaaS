package com.ruoyi.mes.banzu.controller;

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
import com.ruoyi.mes.banzu.domain.MesBanzu;
import com.ruoyi.mes.banzu.service.IMesBanzuService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 班组管理Controller
 * 
 * @author robin
 * @date 2022-12-27
 */
@Controller
@RequestMapping("/mes/banzu")
public class MesBanzuController extends BaseController
{
    private String prefix = "mes/banzu";

    @Autowired
    private IMesBanzuService mesBanzuService;

    @RequiresPermissions("mes:banzu:view")
    @GetMapping()
    public String banzu()
    {
        return prefix + "/view";
    }

    /**
     * 查询班组管理列表
     */
    @RequiresPermissions("mes:banzu:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesBanzu mesBanzu)
    {
        startPage();
        List<MesBanzu> list = mesBanzuService.selectMesBanzuList(mesBanzu);
        return getDataTable(list);
    }

    /**
     * 导出班组管理列表
     */
    @RequiresPermissions("mes:banzu:export")
    @Log(title = "班组管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesBanzu mesBanzu)
    {
        List<MesBanzu> list = mesBanzuService.selectMesBanzuList(mesBanzu);
        ExcelUtil<MesBanzu> util = new ExcelUtil<MesBanzu>(MesBanzu.class);
        return util.exportExcel(list, "班组管理数据");
    }

    /**
     * 新增班组管理
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存班组管理
     */
    @RequiresPermissions("mes:banzu:add")
    @Log(title = "班组管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesBanzu mesBanzu)
    {
        return toAjax(mesBanzuService.insertMesBanzu(mesBanzu));
    }

    /**
     * 修改班组管理
     */
    @RequiresPermissions("mes:banzu:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesBanzu mesBanzu = mesBanzuService.selectMesBanzuById(id);
        mmap.put("mesBanzu", mesBanzu);
        return prefix + "/edit";
    }

    /**
     * 修改保存班组管理
     */
    @RequiresPermissions("mes:banzu:edit")
    @Log(title = "班组管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesBanzu mesBanzu)
    {
        return toAjax(mesBanzuService.updateMesBanzu(mesBanzu));
    }

    /**
     * 删除班组管理
     */
    @RequiresPermissions("mes:banzu:remove")
    @Log(title = "班组管理", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesBanzuService.deleteMesBanzuByIds(ids));
    }
}
