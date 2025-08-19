package com.ruoyi.mes.plan.controller;

import java.util.*;

import com.ruoyi.common.utils.ShiroUtils;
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
import com.ruoyi.mes.plan.domain.MesPlan;
import com.ruoyi.mes.plan.service.IMesPlanService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产计划Controller
 * 
 * @author robin
 * @date 2022-12-14
 */
@Controller
@RequestMapping("/mes/plan")
public class MesPlanController extends BaseController
{
    private String prefix = "mes/plan";

    @Autowired
    private IMesPlanService mesPlanService;

    @GetMapping()
    public String plan()
    {
        return prefix + "/view";
    }

    /**
     * 查询生产计划列表
     */
    @RequiresPermissions("mes:plan:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesPlan mesPlan)
    {
        startPage();
        List<MesPlan> list = mesPlanService.selectMesPlanList(mesPlan);
        return getDataTable(list);
    }

    /**
     * 导出生产计划列表
     */
    @RequiresPermissions("mes:plan:export")
    @Log(title = "生产计划", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesPlan mesPlan)
    {
        List<MesPlan> list = mesPlanService.selectMesPlanList(mesPlan);
        ExcelUtil<MesPlan> util = new ExcelUtil<MesPlan>(MesPlan.class);
        return util.exportExcel(list, "生产计划数据");
    }

    /**
     * 新增生产计划
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存生产计划
     */
    @RequiresPermissions("mes:plan:add")
    @Log(title = "生产计划", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesPlan mesPlan)
    {
        return toAjax(mesPlanService.insertMesPlan(mesPlan));
    }

    /**
     * 修改生产计划
     */
    @RequiresPermissions("mes:plan:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesPlan mesPlan = mesPlanService.selectMesPlanById(id);
        mmap.put("mesPlan", mesPlan);
        return prefix + "/edit";
    }
    /**
     * 生产计划详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesPlan mesPlan = mesPlanService.selectMesPlanById(id);
        mmap.put("mesPlan", mesPlan);
        return prefix + "/detail";
    }

    /**
     * 修改保存生产计划
     */
    @RequiresPermissions("mes:plan:edit")
    @Log(title = "生产计划", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesPlan mesPlan)
    {
        return toAjax(mesPlanService.updateMesPlan(mesPlan));
    }

    /**
     * 删除生产计划
     */
    @RequiresPermissions("mes:plan:remove")
    @Log(title = "生产计划", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesPlanService.deleteMesPlanByIds(ids));
    }


    @Autowired
    private JdbcTemplate jdbcTemplate;


    @PostMapping("/getPlanCode")
    @ResponseBody
    public Map<String,Object> getPlanCode(MesPlan mesPlan){
        List<Map<String,Object>> list = jdbcTemplate.queryForList(" select plan_code as 'planCode' from mes_plan where plan_code like '%" + mesPlan.getPlanCode() + "%' ");
        Map<String,Object> map = new HashMap<>();
        if (list != null && list.size() > 0){
            List<Integer> tempList = new ArrayList<>();
            for (Map<String,Object> body : list){
                String c = body.get("planCode").toString();
                int a = c.lastIndexOf("-") + 1;
                c = c.substring(a);
                tempList.add(Integer.valueOf(c));
            }
            Collections.sort(tempList);
            int  a  = tempList.get((tempList.size()-1));
            a++;
            map.put("planCode",mesPlan.getPlanCode() + "-" + a);
            map.put("temp",a);
        } else {
            map.put("planCode",mesPlan.getPlanCode() + "-" + "1");
            map.put("temp",1);
        }

        map.put("auditor", ShiroUtils.getSysUser().getUserName());
        map.put("auditorCode", ShiroUtils.getUserId());

        return map;
    }


}
