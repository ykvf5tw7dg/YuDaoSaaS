package com.ruoyi.mes.mission.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.QRcode.service.IMesQrcodeInfoService;
import com.ruoyi.mes.mission.domain.MesMissionInfo;
import com.ruoyi.mes.mission.service.IMesMissionInfoService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 生产任务明细表Controller
 * 
 * @author machi
 * @date 2024-12-10
 */
@Controller
@RequestMapping("/mission/missionInfo")
public class MesMissionInfoController extends BaseController
{
    private String prefix = "mission/missionInfo";

    @Autowired
    private IMesMissionInfoService mesMissionInfoService;

    @Autowired
    private IMesQrcodeInfoService mesQrcodeInfoService;

    @RequiresPermissions("mission:missionInfo:view")
    @GetMapping()
    public String missionInfo()
    {
        return prefix + "/missionInfo";
    }

    /**
     * 查询生产任务明细表列表
     */
    @RequiresPermissions("mission:missionInfo:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesMissionInfo mesMissionInfo)
    {
//        startPage();
        List<MesMissionInfo> list = mesMissionInfoService.selectMesMissionInfoList(mesMissionInfo);
        return getDataTable(list);
    }

    /**
     * 导出生产任务明细表列表
     */
    @RequiresPermissions("mission:missionInfo:export")
    @Log(title = "生产任务明细表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesMissionInfo mesMissionInfo)
    {
        List<MesMissionInfo> list = mesMissionInfoService.selectMesMissionInfoList(mesMissionInfo);
        ExcelUtil<MesMissionInfo> util = new ExcelUtil<MesMissionInfo>(MesMissionInfo.class);
        return util.exportExcel(list, "生产任务明细表数据");
    }

    /**
     * 新增生产任务明细表
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存生产任务明细表
     */
    @RequiresPermissions("mission:missionInfo:add")
    @Log(title = "生产任务明细表", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesMissionInfo mesMissionInfo)
    {
        return toAjax(mesMissionInfoService.insertMesMissionInfo(mesMissionInfo));
    }

    /**
     * 修改生产任务明细表
     */
    @RequiresPermissions("mission:missionInfo:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesMissionInfo mesMissionInfo = mesMissionInfoService.selectMesMissionInfoById(id);
        mmap.put("mesMissionInfo", mesMissionInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存生产任务明细表
     */
    @RequiresPermissions("mission:missionInfo:edit")
    @Log(title = "生产任务明细表", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesMissionInfo mesMissionInfo)
    {
        return toAjax(mesMissionInfoService.updateMesMissionInfo(mesMissionInfo));
    }

    /**
     * 删除生产任务明细表
     */
    @RequiresPermissions("mission:missionInfo:remove")
    @Log(title = "生产任务明细表", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesMissionInfoService.deleteMesMissionInfoByIds(ids));
    }

    /**
     * 任务单开工
     */
    @PostMapping("/startWorkMesMissionInfo")
    @ResponseBody
    public AjaxResult startWork(Long id)
    {
        mesMissionInfoService.startWorkMesMissionInfo(id);
        return AjaxResult.success("任务单开工成功");
    }

    /**
     * 序号调整
     */
    @Log(title = "序号调整", businessType = BusinessType.UPDATE)
    @PostMapping("/changeMissionInfoNum")
    @ResponseBody
    public AjaxResult changeMissionInfoNum(@RequestBody MesMissionInfo missionInfo)
    {
        return toAjax(mesMissionInfoService.changeMissionInfoNum(missionInfo));
    }

    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, String number) throws Exception
    {
        ExcelUtil<MesMissionInfo> util = new ExcelUtil<MesMissionInfo>(MesMissionInfo.class);
        List<MesMissionInfo> mesMissionInfoList = util.importExcel(file.getInputStream());
        String message = mesMissionInfoService.importData(mesMissionInfoList, number);
        return AjaxResult.success(message);
    }

    //@RequiresPermissions("system:user:view")
    @GetMapping("/exportTemplate/{missionId}")
    @ResponseBody
    public AjaxResult exportTemplate(@PathVariable("missionId") String missionId)
    {
        ExcelUtil<MesMissionInfo> util = new ExcelUtil<MesMissionInfo>(MesMissionInfo.class);
        // 查询数据库，获取需要填充的数据列表
        MesMissionInfo mesMissionInfo = new MesMissionInfo();
        mesMissionInfo.setMissionId(missionId);
        List<MesMissionInfo> dataList = mesMissionInfoService.selectMesMissionInfoList(mesMissionInfo); // 替换为实际查询方法
        return util.exportExcel(dataList,"瓶身重量登记表");
    }

    /**
     * 查询数据库表中最大num，并在新增任务的时候带出
     */
    @GetMapping("/getMaxNum/{pch}")
    @ResponseBody
    public AjaxResult getMaxNum(@PathVariable("pch") String pch)
    {
        return AjaxResult.success("查询成功",mesMissionInfoService.getMaxNum(pch));
    }
}
