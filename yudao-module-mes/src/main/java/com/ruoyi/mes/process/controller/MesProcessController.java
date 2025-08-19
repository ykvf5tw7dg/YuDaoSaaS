package com.ruoyi.mes.process.controller;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.domain.CraftEqu;
import com.ruoyi.mes.craft.service.ICraftEquService;
import com.ruoyi.mes.craft.service.ICraftService;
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
import com.ruoyi.mes.process.domain.MesProcess;
import com.ruoyi.mes.process.service.IMesProcessService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 工艺流程Controller
 * 
 * @author robin
 * @date 2022-12-04
 */
@Controller
@RequestMapping("/mes/process")
public class MesProcessController extends BaseController
{
    private String prefix = "mes/process";

    @Autowired
    private IMesProcessService mesProcessService;

    @Autowired
    private ICraftService iCraftService;

    @Autowired
    private ICraftEquService iCraftEquService;

    @GetMapping()
    public String process()
    {
        return prefix + "/process";
    }
    /*@GetMapping("/addCraft")
    public String addCraft()
    {
        return prefix + "/selectCraft";
    }*/

    /**
     * 查询工艺流程列表
     */
    @RequiresPermissions("mes:process:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesProcess mesProcess)
    {
        startPage();
        List<MesProcess> list = mesProcessService.selectMesProcessList(mesProcess);
        return getDataTable(list);
    }

    /**
     * 导出工艺流程列表
     */
    @RequiresPermissions("mes:process:export")
    @Log(title = "工艺流程", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesProcess mesProcess)
    {
        List<MesProcess> list = mesProcessService.selectMesProcessList(mesProcess);
        ExcelUtil<MesProcess> util = new ExcelUtil<MesProcess>(MesProcess.class);
        return util.exportExcel(list, "工艺流程数据");
    }

    /**
     * 新增工艺流程
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存工艺流程
     */
    @RequiresPermissions("mes:process:add")
    @Log(title = "工艺流程", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesProcess mesProcess)
    {
        return toAjax(mesProcessService.insertMesProcess(mesProcess));
    }

    /**
     * 修改工艺流程
     */
    @RequiresPermissions("mes:process:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesProcess mesProcess = mesProcessService.selectMesProcessById(id);
        mmap.put("mesProcess", mesProcess);
        return prefix + "/edit";
    }

    /**
     * 修改保存工艺流程
     */
    @RequiresPermissions("mes:process:edit")
    @Log(title = "工艺流程", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesProcess mesProcess)
    {
        return toAjax(mesProcessService.updateMesProcess(mesProcess));
    }

    /**
     * 删除工艺流程
     */
    @RequiresPermissions("mes:process:remove")
    @Log(title = "工艺流程", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        if (StringUtils.isNotEmpty(ids)){
            String[] arr = ids.split(",");
            for (int k=0;k<arr.length;k++){
                MesProcess mesProcess = mesProcessService.selectMesProcessById(Long.valueOf(arr[k]));
                iCraftEquService.deleteCraftByCode(mesProcess.getProcessCode());
            }
        }
        return toAjax(mesProcessService.deleteMesProcessByIds(ids));
    }



    @GetMapping("/addCraft/{processCode}")
    public String addCraft(@PathVariable("processCode") String processCode, ModelMap mmap)
    {
        CraftEqu craftEqu = new CraftEqu();
        craftEqu.setProcessCode(processCode);
        mmap.put("craftEqu",craftEqu);
        return prefix + "/addCraft";
    }


    @GetMapping("/editCraft/{id}")
    public String editCraft(@PathVariable("id") Long id, ModelMap mmap)
    {
        /*String[] arr = ids.split("@");
        Craft craft = iCraftService.selectCraftById(Long.valueOf(arr[0]));
        CraftEqu craftEqu = new CraftEqu();
        craftEqu.setId(craft.getId());
        craftEqu.setCraft(craft.getCraft());
        craftEqu.setProcessCode(arr[1]);*/
        CraftEqu craftEqu = iCraftEquService.selectCraftById(id);
        mmap.put("craftEqu",craftEqu);
        return prefix + "/editCraft";
    }



    @PostMapping("/craftEqu/list")
    @ResponseBody
    public TableDataInfo craftEqulist(CraftEqu craftEqu)
    {
        startPage();
        List<CraftEqu> list = iCraftEquService.selectCraftList(craftEqu);
        return getDataTable(list);
    }


    @PostMapping("/addCraftSave")
    @ResponseBody
    public AjaxResult addCraftSave(CraftEqu craftEqu)
    {
        return toAjax(iCraftEquService.insertCraft(craftEqu));
    }

    @PostMapping("/editCraftSave")
    @ResponseBody
    public AjaxResult editCraftSave(CraftEqu craftEqu)
    {
        return toAjax(iCraftEquService.updateCraft(craftEqu));
    }




    @PostMapping( "/removeCraftEqu")
    @ResponseBody
    public AjaxResult removeCraftEqu(Long id)
    {
        return toAjax(iCraftEquService.deleteCraftById(id));
    }


    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostMapping( "/getProcess")
    @ResponseBody
    public Map<String,Object> getProcess(MesProcess mesProcess){
        List<Map<String,Object>> list = jdbcTemplate.queryForList(" select process_code as 'processCode',process_name as 'process' from mes_process ");
        if (list != null && list.size() > 0){
            return list.get(0);
        }
        return null;
    }


}
