package com.ruoyi.mes.mission.controller;

import java.util.List;
import java.util.Map;

import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.core.text.Convert;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.mes.mission.domain.MesCylinderType;
import com.ruoyi.mes.mission.service.IMesCylinderTypeService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 气瓶维护Controller
 * 
 * @author machi
 * @date 2024-12-30
 */
@Controller
@RequestMapping("/cylinderType/type")
public class MesCylinderTypeController extends BaseController
{
    private String prefix = "mes/mission/mesCylinderType";

    @Autowired
    private IMesCylinderTypeService mesCylinderTypeService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @RequiresPermissions("cylinderType:type:view")
    @GetMapping()
    public String type()
    {
        return prefix + "/view";
    }

    /**
     * 查询气瓶维护列表
     */
    @RequiresPermissions("cylinderType:type:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesCylinderType mesCylinderType)
    {
        startPage();
        List<MesCylinderType> list = mesCylinderTypeService.selectMesCylinderTypeList(mesCylinderType);
        return getDataTable(list);
    }

    /**
     * 导出气瓶维护列表
     */
    @RequiresPermissions("cylinderType:type:export")
    @Log(title = "气瓶维护", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesCylinderType mesCylinderType)
    {
        List<MesCylinderType> list = mesCylinderTypeService.selectMesCylinderTypeList(mesCylinderType);
        ExcelUtil<MesCylinderType> util = new ExcelUtil<MesCylinderType>(MesCylinderType.class);
        return util.exportExcel(list, "气瓶维护数据");
    }

    /**
     * 新增气瓶维护
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存气瓶维护
     */
    @RequiresPermissions("cylinderType:type:add")
    @Log(title = "气瓶维护", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@RequestBody MesCylinderType mesCylinderType)
    {
        String sql = "select count(*) as count from mes_cylinder_type where code_number = ?";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql, mesCylinderType.getCodeNumber());
        if (!ObjectUtil.equal(maps.get(0).get("count").toString(), "0")) {
            return AjaxResult.error("气瓶类型编号已存在");
        }
        return toAjax(mesCylinderTypeService.insertMesCylinderType(mesCylinderType));
    }

    /**
     * 修改气瓶维护
     */
    @RequiresPermissions("cylinderType:type:edit")
    @GetMapping("/edit/{ID}")
    public String edit(@PathVariable("ID") Long ID, ModelMap mmap)
    {
        MesCylinderType mesCylinderType = mesCylinderTypeService.selectMesCylinderTypeByID(ID);
        mmap.put("mesCylinderType", mesCylinderType);
        return prefix + "/edit";
    }

    /**
     * 修改保存气瓶维护
     */
    @RequiresPermissions("cylinderType:type:edit")
    @Log(title = "气瓶维护", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@RequestBody MesCylinderType mesCylinderType)
    {
        return toAjax(mesCylinderTypeService.updateMesCylinderType(mesCylinderType));
    }

    /**
     * 删除气瓶维护
     */
    @RequiresPermissions("cylinderType:type:remove")
    @Log(title = "气瓶维护", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        String sql = "select count(*) as count from mes_qrcode_info where product_id = ?";
        String[] strArray = Convert.toStrArray(ids);
        for (String id : strArray) {
            List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql, Long.parseLong(id));
            if (!ObjectUtil.equal(maps.get(0).get("count").toString(), "0")) {
                return AjaxResult.error("气瓶类型编码【"+ id +"】已被使用，不能删除");
            }
        }
        return toAjax(mesCylinderTypeService.deleteMesCylinderTypeByIDs(ids));
    }
}
