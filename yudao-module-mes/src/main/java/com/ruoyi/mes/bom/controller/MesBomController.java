package com.ruoyi.mes.bom.controller;

import java.util.List;
import java.util.Map;

import com.ruoyi.mes.bom.domain.MesBomVO;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.service.IMesStockService;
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
import com.ruoyi.mes.bom.domain.MesBom;
import com.ruoyi.mes.bom.service.IMesBomService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * BOM清单Controller
 *
 * @author robin
 * @date 2022-12-07
 */
@Controller
@RequestMapping("/mes/bom")
public class MesBomController extends BaseController
{
    private String prefix = "mes/bom";

    @Autowired
    private IMesBomService mesBomService;

    //@RequiresPermissions("mes:bom:view")
    @GetMapping()
    public String bom()
    {
        return prefix + "/view";
    }

    @GetMapping("/selectBom")
    public String selectBom()
    {
        return prefix + "/selectBom";
    }
    @GetMapping("/editMaterial")
    public String editMaterial()
    {
        return prefix + "/editMaterial";
    }

    /**
     * 查询BOM清单列表
     */
    //@RequiresPermissions("mes:bom:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(MesBom mesBom)
    {
        startPage();
        List<MesBom> list = mesBomService.selectMesBomList(mesBom);
        return getDataTable(list);
    }
    @Autowired
    IMesStockService iMesStockService;
    @PostMapping("/list4Material")
    @ResponseBody
    public TableDataInfo list4Material(MesBom mesBom)
    {
        startPage();
        List<MesBom> list = mesBomService.selectMesBomList(mesBom);
        if(list.size()>0){
            for(MesBom bom:list){
                MesStock stock=new MesStock();
                stock.setMaterialId(Long.valueOf(bom.getMaterialCode()));
                List<MesStock> stockList=iMesStockService.selectMesStockList(stock);
                Map<String, Object> map=bom.getParams();
                map.put("isHaveStock",0);
                if(stockList.size()>0){
                    map.put("isHaveStock",1);
                }
            }
        }
        return getDataTable(list);
    }

    /**
     * 导出BOM清单列表
     */
    @RequiresPermissions("mes:bom:export")
    @Log(title = "BOM清单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(MesBom mesBom)
    {
        List<MesBom> list = mesBomService.selectMesBomList(mesBom);
        ExcelUtil<MesBom> util = new ExcelUtil<MesBom>(MesBom.class);
        return util.exportExcel(list, "BOM清单数据");
    }

    /**
     * 导入
     */

    @Log(title = "BOM清单", businessType = BusinessType.IMPORT)
    @RequiresPermissions("mes:bom:import")
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        //ExcelUtil<MesBom> util = new ExcelUtil<>(MesBom.class);
        ExcelUtil<MesBomVO> util = new ExcelUtil<>(MesBomVO.class);
        //System.out.println(file.getInputStream());
        List<MesBomVO> userList = util.importExcel(file.getInputStream());
        //List<MesBom> userList = util.importExcel(file.getInputStream());
        //String message = mesBomService.importData(userList, updateSupport, getLoginName());
        for (MesBomVO mesBomVO : userList) {
            System.out.println(mesBomVO.toString());
        }
        return AjaxResult.success(0);
    }

    @GetMapping("/importTemplate")
    @ResponseBody
    public AjaxResult importTemplate()
    {
        ExcelUtil<MesBom> util = new ExcelUtil<>(MesBom.class);
        return util.importTemplateExcel("BOM清单");
    }

    /**
     * 新增BOM清单
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存BOM清单
     */
    //@RequiresPermissions("mes:bom:add")
    @Log(title = "BOM清单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesBom mesBom)
    {
        MesBom obj=mesBomService.selectObjectByCode(mesBom.getBomCode());
        if(obj!=null){
            return AjaxResult.error("编号已存在！");
        }
        return toAjax(mesBomService.insertMesBom(mesBom));
    }

    /**
     * 修改BOM清单
     */
    //@RequiresPermissions("mes:bom:edit")
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesBom mesBom = mesBomService.selectMesBomById(id);
        mmap.put("mesBom", mesBom);
        return prefix + "/edit";
    }

    /**
     * 修改保存BOM清单
     */
    //@RequiresPermissions("mes:bom:edit")
    @Log(title = "BOM清单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesBom mesBom)
    {
        return toAjax(mesBomService.updateMesBom(mesBom));
    }

    /**
     * 删除BOM清单
     */
    @RequiresPermissions("mes:bom:remove")
    @Log(title = "BOM清单", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesBomService.deleteMesBomByIds(ids));
    }
}
