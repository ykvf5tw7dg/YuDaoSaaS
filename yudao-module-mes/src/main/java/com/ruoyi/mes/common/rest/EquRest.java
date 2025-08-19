package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.json.JSONObject;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.shiro.service.SysPasswordService;
import com.ruoyi.mes.equipment.domain.*;
import com.ruoyi.mes.equipment.service.*;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rest/app/equ")
public class EquRest {
    @Autowired
    private IEquipmentService equipmentService;
    @Autowired
    private IMainTainService mainTainService;
    @Autowired
    private ISpotCheckService spotCheckService;
    @Autowired
    private IRepairService repairService;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private SpotSchemeService spotSchemeService;
    @Autowired
    private SpotParamService spotParamService;
    @Autowired
    private RepairConfigService repairConfigService;

    //设备台账
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo getEquList(String sessionId) {
        List<Equipment> list = equipmentService.selectEquipmentList(null);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    //设备点检
    @PostMapping("/sbdjlist")
    @ResponseBody
    public TableDataInfo getSbdjList(@RequestBody Map<String, Object> map) {
        String username = map.get("username").toString();
        SpotCheck spotCheck = new SpotCheck();
        Map<String, Object> params = spotCheck.getParams();
        params.put("loginName", username);
        List<SpotCheck> list = spotCheckService.selectSpotCheckList(spotCheck);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    //设备维修
    @PostMapping("/sbwxlist")
    @ResponseBody
    public TableDataInfo getSbwxList(@RequestBody Map<String, Object> map) {
        String username = map.get("username").toString();
        MainTain mainTain = new MainTain();
        Map<String, Object> params = mainTain.getParams();
        params.put("loginName", username);
        List<MainTain> list = mainTainService.selectMainTainList(mainTain);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    //设备保养
    @PostMapping("/sbbylist")
    @ResponseBody
    public TableDataInfo getSbbyList(@RequestBody Map<String, Object> map) {
        String username = map.get("username").toString();
        Repair repair = new Repair();
        Map<String, Object> params = repair.getParams();
        params.put("loginName", username);
        List<Repair> list = repairService.selectRepairList(repair);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    //设备台账
    @PostMapping("/getSbtz")
    @ResponseBody
    public TableDataInfo getSbtz(@RequestBody Map<String, Object> map) {
        long id = Long.parseLong(map.get("id").toString());
        Equipment equipment = equipmentService.selectEquipmentById(id);
        List<Equipment> list = new ArrayList<>();
        list.add(equipment);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }

    //设备维修
    @PostMapping("/getSbwx")
    @ResponseBody
    public TableDataInfo getSbwx(@RequestBody Map<String, Object> map) {
        long id = Long.parseLong(map.get("id").toString());
        MainTain mainTain = mainTainService.selectMainTainById(id);
        List<MainTain> list = new ArrayList<>();
        list.add(mainTain);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }

    //设备保养
    @PostMapping("/getSbby")
    @ResponseBody
    public TableDataInfo getSbby(@RequestBody Map<String, Object> map) {
        long id = Long.parseLong(map.get("id").toString());
        Repair repair = repairService.selectRepairById(id);
        List<Repair> list = new ArrayList<>();
        list.add(repair);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }

    //设备点检
    @PostMapping("/getSbdj")
    @ResponseBody
    public TableDataInfo getSbdj(@RequestBody Map<String, Object> map) {
        long id = Long.parseLong(map.get("id").toString());
        SpotCheck spotCheck = spotCheckService.selectSpotCheckById(id);
        List<SpotCheck> list = new ArrayList<>();
        list.add(spotCheck);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }

    //设备维护方案
    @PostMapping("/getSbwbnr")
    @ResponseBody
    public TableDataInfo getSbwbnr(@RequestBody Map<String, Object> map) {
        long id = Long.parseLong(map.get("id").toString());
        List<Map<String, Object>> list = jdbcTemplate.queryForList("select * from v_equ_scheme where id=" + id);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }

    @GetMapping("/getSpotParam")
    public TableDataInfo getSpotParam(Integer id) {
        List<SpotParam> list = spotParamService.selectSpotParamListByEquId(id);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }

    @GetMapping("/getSpotScheme")
    public TableDataInfo getSpotScheme(Integer id) {
        List<SpotScheme> list = spotSchemeService.selectSpotSchemeListByEquId(id);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }


    //保存设备维修
    @PostMapping("/saveSbwx")
    @ResponseBody
    public TableDataInfo saveSbwx(@RequestBody MainTain mainTain) {
        TableDataInfo rspData = new TableDataInfo();
        if (mainTainService.insertMainTain(mainTain) > 0) {
            rspData.setCode(0);
        } else {
            rspData.setCode(1);
        }
        return rspData;
    }

    //保存设备保养
    @PostMapping("/saveSbby")
    @ResponseBody
    public TableDataInfo saveSbby(@RequestBody Repair repair) {
        TableDataInfo rspData = new TableDataInfo();
        if (repairService.insertRepair(repair) > 0) {
            rspData.setCode(0);
        } else {
            rspData.setCode(1);
        }
        return rspData;
    }

    //保存设备点检
    @PostMapping("/saveSbdj")
    @ResponseBody
    public TableDataInfo saveSbdj(@RequestBody SpotCheck spotCheck) {
        TableDataInfo rspData = new TableDataInfo();
        if (spotCheckService.insertSpotCheck(spotCheck) > 0) {
            rspData.setCode(0);
        } else {
            rspData.setCode(1);
        }
        return rspData;
    }


    @GetMapping("/getMaterial")
    @ResponseBody
    public TableDataInfo getMaterial() {
        List<JSONObject> list = new ArrayList<>();
        List<Map<String, Object>> listGroup = jdbcTemplate.queryForList("select distinct group_name,group_name_code from mes_material");
        if (listGroup.size() > 0) {
            for (Map<String, Object> map : listGroup) {
                JSONObject json = new JSONObject();
                json.put("text", map.get("group_name").toString());
                json.put("value", map.get("group_name_code").toString());
                List<JSONObject> listJson = new ArrayList<>();
                List<Map<String, Object>> listMaterial = jdbcTemplate.queryForList("select id, material_name from mes_material where group_name_code='" + map.get("group_name_code").toString() + "'");
                if (listMaterial.size() > 0) {
                    for (Map<String, Object> map1 : listMaterial) {
                        JSONObject json1 = new JSONObject();
                        json1.put("text", map1.get("material_name").toString());
                        json1.put("value", map1.get("id").toString());
                        listJson.add(json1);
                    }
                }
                json.put("children", listJson);
                list.add(json);
            }
        }
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    /**
     * 设备点检一键审批
     */

    @PostMapping("/sbdjUpdStatus")
    public TableDataInfo sbdjUpdStatus(@RequestBody List<Integer> ids){
        int i = spotCheckService.updStatus(ids);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(i);
        return rspData;
    }
    /**
     * 设备维修一键审批
     */
    @PostMapping("/sbwxUpdStatus")
    public TableDataInfo sbwxUpdStatus(@RequestBody List<Integer> ids){
        int i = mainTainService.updStatus(ids);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(i);
        return rspData;
    }

    /**
     * 设备保养一键审批
     */

    @PostMapping("/sbbyUpdStatus")
    public TableDataInfo sbbyUpdStatus(@RequestBody List<Integer> ids){
        int i = repairConfigService.updStatus(ids);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(i);
        return rspData;
    }


}
