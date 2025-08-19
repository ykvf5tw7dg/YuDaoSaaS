package com.ruoyi.mes.group.controller;

import java.util.List;
import java.util.Map;

import com.ruoyi.mes.group.domain.Group;
import com.ruoyi.mes.group.domain.GroupUser;
import org.apache.ibatis.annotations.Param;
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
import com.ruoyi.mes.group.service.IGroupService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

import javax.xml.transform.Result;

/**
 * 班组管理Controller
 *
 * @author robin
 * @date 2022-03-17
 */
@Controller
@RequestMapping("/mes/group")
public class GroupController extends BaseController
{
    private String prefix = "mes/group";

    @Autowired
    private IGroupService groupService;

    @GetMapping()
    public String group()
    {
        return prefix + "/view";
    }

    /**
     * 查询班组管理列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Group group)
    {
        startPage();
        List<Group> list = groupService.selectGroupList(group);
        return getDataTable(list);
    }

    /**
     * 导出班组管理列表
     */
    @Log(title = "班组管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Group group)
    {
        List<Group> list = groupService.selectGroupList(group);
        ExcelUtil<Group> util = new ExcelUtil<Group>(Group.class);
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
    @Log(title = "班组管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Group group)
    {
        return toAjax(groupService.insertGroup(group));
    }

    /**
     * 修改班组管理
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        Group group = groupService.selectGroupById(id);
        mmap.put("group", group);
        return prefix + "/edit";
    }

    /**
     * 修改保存班组管理
     */
    @Log(title = "班组管理", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Group group)
    {
        return toAjax(groupService.updateGroup(group));
    }

    /**
     * 删除班组管理
     */
    @Log(title = "班组管理", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(groupService.deleteGroupByIds(ids));
    }

    /**
     * 新增班组管理
     */
    @GetMapping("/user/add/{id}")
    public String addUser(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("groupId", id);
        return prefix + "/user/add";
    }


    /**
     * 查询班组管理列表
     */
    @PostMapping("/user/list")
    @ResponseBody
    public TableDataInfo userList(@Param("groupId") Long groupId)
    {
        startPage();
        List<Map<String,Object>> list = groupService.selectGroupUserList(groupId);
        return getDataTable(list);
    }

    /**
     * 新增班组管理
     */
    @PostMapping("/user/add")
    @ResponseBody
    public AjaxResult addUser(@Param("groupId") Long groupId, @Param("userIds") String userIds)
    {
        return toAjax(groupService.batchGroupUser(groupId,userIds));
    }

    /**
     * 新增班组管理
     */
    @PostMapping("/user/remove")
    @ResponseBody
    public AjaxResult delete(Long groupId, String userIds)
    {
        return toAjax(groupService.deleteGroupUser(groupId,userIds));
    }


}
