package com.ruoyi.mes.orderjob.controller;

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
import com.ruoyi.mes.orderjob.domain.MesOrderJob;
import com.ruoyi.mes.orderjob.service.IMesOrderJobService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 工艺管理Controller
 *
 * @author robin
 * @date 2022-03-21
 */
@Controller
@RequestMapping("/mes/work/order/job")
public class MesOrderJobController extends BaseController
{
    private String prefix = "mes/work/order/job";

    @Autowired
    private IMesOrderJobService mesOrderJobService;

    @GetMapping()
    public String job()
    {
        return prefix + "/job";
    }

    /**
     * 查询工艺管理列表
     */
    //@RequiresPermissions("mes:orderjob:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesOrderJob mesOrderJob)
    {
        startPage();
        List<MesOrderJob> list = mesOrderJobService.selectMesOrderJobList(mesOrderJob);
        return getDataTable(list);
    }

    /**
     * 导出工艺管理列表
     */
    @Log(title = "工艺管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesOrderJob mesOrderJob)
    {
        List<MesOrderJob> list = mesOrderJobService.selectMesOrderJobList(mesOrderJob);
        ExcelUtil<MesOrderJob> util = new ExcelUtil<MesOrderJob>(MesOrderJob.class);
        return util.exportExcel(list, "工艺管理数据");
    }

    /**
     * 新增工艺管理
     */
    @GetMapping("/add/{id}")
    public String add(@PathVariable("id") String id, ModelMap mmap)
    {
        mmap.put("orderCode", id);
        return prefix + "/add";
    }

    /**
     * 新增保存工艺管理
     */
    @Log(title = "工艺管理", businessType = BusinessType.INSERT)
    //@RequiresPermissions("mes:orderjob:add")
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesOrderJob mesOrderJob)
    {
        return toAjax(mesOrderJobService.insertMesOrderJob(mesOrderJob));
    }

    /**
     * 修改工艺管理
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesOrderJob mesOrderJob = mesOrderJobService.selectMesOrderJobById(id);
        mmap.put("mesOrderJob", mesOrderJob);
        return prefix + "/edit";
    }

    /**
     * 修改保存工艺管理
     */
    @Log(title = "工艺管理", businessType = BusinessType.UPDATE)
    //@RequiresPermissions("mes:orderjob:edit")
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesOrderJob mesOrderJob)
    {
        return toAjax(mesOrderJobService.updateMesOrderJob(mesOrderJob));
    }

    /**
     * 删除工艺管理
     */
    //@RequiresPermissions("mes:orderjob:remove")
    @Log(title = "工艺管理", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesOrderJobService.deleteMesOrderJobByIds(ids));
    }
}
