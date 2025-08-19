package com.ruoyi.mes.material.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.material.domain.Material;
import com.ruoyi.mes.material.service.IMaterialService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 设备 信息操作处理
 *
 * @author robin
 */
@Controller
@RequestMapping("/mes/material")
public class MaterialController extends BaseController
{
    private String prefix = "mes/material";

    @Autowired
    private IMaterialService materialService;


    @Autowired
    private JdbcTemplate jdbcTemplate;


    @GetMapping()
    public String material()
    {
        return prefix + "/view";
    }

    /**
     * 查询分组列表
     */
    //@RequiresPermissions("mes:material:list")
    @GetMapping("/groupList")
    @ResponseBody
    public TableDataInfo listGroup()
    {
        startPage();
        List<Material> list = materialService.selectGroupNameList();
        return getDataTable(list);
    }
    
    /**
     * 查询公告列表
     */
    //@RequiresPermissions("mes:material:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Material material)
    {
        startPage();
        List<Material> list = materialService.selectMaterialList(material);
        return getDataTable(list);
    }

    @PostMapping("/listWithBatchAndSupplier")
    @ResponseBody
    public TableDataInfo listWithBatchAndSupplier(Material material)
    {
        startPage();
        List<Material> list = materialService.selectMaterialListWithBatchAndSupplier(material);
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
    @RequiresPermissions("mes:material:add")
    @Log(title = "物料", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated Material material)
    {
        material.setCreateBy(getLoginName());
        return toAjax(materialService.insertMaterial(material));
    }

    /**
     * 修改公告
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("material", materialService.selectMaterialById(id));
        return prefix + "/edit";
    }

    @GetMapping("/selectMaterial")
    public String addCraft()
    {
        return prefix + "/selectMaterial";
    }


    @GetMapping("/selectMaterialRadio")
    public String selectMaterialRadio()
    {
        return prefix + "/selectMaterialRadio";
    }

    /**
     * 修改保存公告
     */
    @RequiresPermissions("mes:material:edit")
    @Log(title = "物料", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated Material material)
    {
        material.setUpdateBy(getLoginName());
        return toAjax(materialService.updateMaterial(material));
    }

    /**
     * 删除公告
     */
    @RequiresPermissions("mes:material:remove")
    @Log(title = "物料", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(materialService.deleteMaterialByIds(ids));
    }

    @Log(title = "物资管理", businessType = BusinessType.IMPORT)
    @RequiresPermissions("mes:material:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Material> util = new ExcelUtil<Material>(Material.class);
        //System.out.println(file.getInputStream());
        List<Material> userList = util.importExcel(file.getInputStream());
        String message = materialService.importData(userList, updateSupport, getLoginName());
        return AjaxResult.success(message);
    }

    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<Material> util = new ExcelUtil<Material>(Material.class);
        return util.importTemplateExcel("物资数据");
    }
}
