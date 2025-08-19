package com.ruoyi.mes.factory.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.Ztree;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.factory.domain.Factory;
import com.ruoyi.mes.factory.service.IFactoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门信息
 *
 * @author ruoyi
 */
@Controller
@RequestMapping("/mes/factory")
public class FactoryController extends BaseController
{
    private String prefix = "mes/factory";

    @Autowired
    private IFactoryService deptService;

    @GetMapping()
    public String dept()
    {
        return prefix + "/view";
    }

    @PostMapping("/list")
    @ResponseBody
    public AjaxResult list(Factory dept)
    {
        List<Factory> deptList = deptService.selectDeptList(dept);
        return AjaxResult.success(deptList);
    }

    /**
     * 新增部门
     */
    @GetMapping("/add/{parentId}")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存部门
     */
    @Log(title = "工厂建模", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(@Validated Factory dept)
    {
        if (UserConstants.DEPT_NAME_NOT_UNIQUE.equals(deptService.checkDeptNameUnique(dept)))
        {
            return error("新增对象'" + dept.getDeptName() + "'失败，对象名称已存在");
        }
        dept.setCreateBy(getLoginName());
        return toAjax(deptService.insertDept(dept));
    }

    /**
     * 修改部门
     */
    @GetMapping("/edit/{deptId}")
    public String edit(@PathVariable("deptId") Long deptId, ModelMap mmap)
    {
        Factory dept = deptService.selectDeptById(deptId);
        if (StringUtils.isNotNull(dept) && 10000L == deptId)
        {
            dept.setParentName("无");
        }
        mmap.put("sysDept", dept);
        return prefix + "/edit";
    }

    /**
     * 修改保存部门
     */
    @Log(title = "工厂建模", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(@Validated Factory dept)
    {
        Long deptId = dept.getDeptId();
        if (UserConstants.DEPT_NAME_NOT_UNIQUE.equals(deptService.checkDeptNameUnique(dept)))
        {
            return error("修改对象'" + dept.getDeptName() + "'失败，对象名称已存在");
        }
        else if (dept.getParentId().equals(deptId))
        {
            return error("修改对象'" + dept.getDeptName() + "'失败，上级对象不能是自己");
        }
        dept.setUpdateBy(getLoginName());
        return toAjax(deptService.updateDept(dept));
    }

    /**
     * 删除
     */
    @Log(title = "工厂建模", businessType = BusinessType.DELETE)
    @GetMapping("/remove/{deptId}")
    @ResponseBody
    public AjaxResult remove(@PathVariable("deptId") Long deptId)
    {
        if (deptService.selectDeptCount(deptId) > 0)
        {
            return AjaxResult.warn("存在下级对象,不允许删除");
        }
        return toAjax(deptService.deleteDeptById(deptId));
    }

    /**
     * 校验部门名称
     */
    @PostMapping("/checkDeptNameUnique")
    @ResponseBody
    public String checkDeptNameUnique(Factory dept)
    {
        return deptService.checkDeptNameUnique(dept);
    }

    /**
     * 选择部门树
     *
     * @param deptId 部门ID
     * @param excludeId 排除ID
     */
    @GetMapping(value = { "/selectDeptTree/{deptId}", "/selectDeptTree/{deptId}/{excludeId}" })
    public String selectDeptTree(@PathVariable("deptId") Long deptId,
            @PathVariable(value = "excludeId", required = false) String excludeId, ModelMap mmap)
    {
        mmap.put("dept", deptService.selectDeptById(deptId));
        mmap.put("excludeId", excludeId);
        return prefix + "/tree";
    }

    /**
     * 加载部门列表树
     */
    @GetMapping("/treeData")
    @ResponseBody
    public AjaxResult treeData()
    {
        List<Ztree> ztrees = deptService.selectDeptTree(new Factory());
        //if(ztrees.size()==0){
        Ztree ztree=new Ztree();
        ztree.setId(0L);
        ztree.setpId(-1L);
        ztree.setTitle("根");
        ztrees.add(ztree);
        //}
        return AjaxResult.success(ztrees);
    }
    /**
     * 加载部门列表树
     */
    @GetMapping("/treeList")
    @ResponseBody
    public AjaxResult treeList()
    {
        List<Ztree> ztrees = deptService.selectDeptTree(new Factory());
        return AjaxResult.success(ztrees);
    }

    /**
     * 加载部门列表树（排除下级）
     */
    @GetMapping("/treeData/{excludeId}")
    @ResponseBody
    public List<Ztree> treeDataExcludeChild(@PathVariable(value = "excludeId", required = false) Long excludeId)
    {
        Factory dept = new Factory();
        dept.setExcludeId(excludeId);
        List<Ztree> ztrees = deptService.selectDeptTreeExcludeChild(dept);
        return ztrees;
    }
}
