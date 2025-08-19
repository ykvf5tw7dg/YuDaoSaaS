package com.ruoyi.mes.check.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.check.domain.MesCheck;
import com.ruoyi.mes.check.service.IMesCheckService;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.service.IMesTaskService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 质检单Controller
 *
 * @author xgz
 * @date 2022-07-06
 */
@Controller
@RequestMapping("/mes/work/check")
public class MesCheckController extends BaseController
{
    private String prefix = "mes/work/check";

    @Autowired
    private DictService dictService;

    @Autowired
    private IMesCheckService mesCheckService;

    @Autowired
    private IMesTaskService mesTaskService;

    @GetMapping()
    public String task()
    {
        return prefix + "/view";
    }

    /**
     * 查询质检单列表,以加工任务为主体关联质检表
     */
    @RequiresPermissions("mes:check:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesTask mesTask)
    {
        startPage();
        Map<String,Object> map=new HashMap<>();
        map.put("loginName",getLoginName());
        mesTask.setParams(map);
        List<MesTask> list = mesCheckService.selectMesTaskList(mesTask);
        return getDataTable(list);
    }

    /**
     * 导出质检单列表
     */
    @Log(title = "质检单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesTask mesTask)
    {
        List<MesTask> list = mesCheckService.selectMesTaskList(mesTask);
        ExcelUtil<MesTask> util = new ExcelUtil<MesTask>(MesTask.class);
        return util.exportExcel(list, "质检单数据");
    }

    /**
     * 新增质检单
     */
    @GetMapping("/add/{id}")
    public String add(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesTask mesTask = mesTaskService.selectMesTaskById(id);
        mmap.put("mesTask", mesTask);
        List<SelectDictData> dictDataList = dictService.getType("mes_check_badcause");
        mmap.put("badCauses", dictDataList);
        return prefix + "/add";
    }

    /**
     * 新增保存质检单
     */
    @RequiresPermissions("mes:check:add")
    @Log(title = "质检单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesCheck mesCheck)
    {
        return toAjax(mesCheckService.insertMesCheck(mesCheck));
    }

    /**
     * 修改质检单
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesCheck mesCheck = mesCheckService.selectMesCheckById(id);
        MesTask mesTask = mesTaskService.selectMesTaskById(mesCheck.getTaskId());
        mmap.put("mesCheck", mesCheck);
        mmap.put("mesTask", mesTask);
        List<SelectDictData> dictDataList = dictService.getType("mes_check_badcause");
        mmap.put("badCauses", dictDataList);
        return prefix + "/edit";
    }

    /**
     * 修改保存质检单
     */
    @RequiresPermissions("mes:check:edit")
    @Log(title = "质检单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesCheck mesCheck)
    {
        return toAjax(mesCheckService.updateMesCheck(mesCheck));
    }

    /**
     * 修改质检单
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesTask mesTask = mesTaskService.selectMesTaskById(id);
        mmap.put("mesTask", mesTask);
        MesCheck mesCheck = mesCheckService.selectMesCheckByTaskId(mesTask.getId());
        mmap.put("mesCheck", mesCheck);
        List<SelectDictData> dictDataList = dictService.getType("mes_check_badcause");
        mmap.put("badCauses", dictDataList);
        return prefix + "/detail";
    }

    /**
     * 删除质检单
     */
    @RequiresPermissions("mes:check:remove")
    @Log(title = "质检单", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesCheckService.deleteMesCheckByIds(ids));
    }
}
