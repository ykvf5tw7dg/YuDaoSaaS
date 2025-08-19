package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.json.JSONObject;
import com.ruoyi.mes.check.domain.MesCheckLog;
import com.ruoyi.mes.check.service.IMesCheckLogService;
import com.ruoyi.mes.equipment.domain.MainTain;
import com.ruoyi.mes.equipment.domain.Repair;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.service.IMesTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rest/app/zjgl")
public class ZjglRest {
    @Autowired
    private IMesTaskService iMesTaskService;
    @Autowired
    private IMesCheckLogService iMesCheckLogService;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    //加工任务列表
    @PostMapping("/task/list")
    @ResponseBody
    public TableDataInfo getEquList(@RequestBody Map<String,Object> map) {
        String loginName=map.get("loginName").toString();
        MesTask mesTask=new MesTask();
        Map<String,Object> params=mesTask.getParams();
        params.put("loginName",loginName);
        List<MesTask> list = iMesTaskService.selectMesTaskList(mesTask);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }
    //质检单列表
    @PostMapping("/zjd/list")
    @ResponseBody
    public TableDataInfo getCheckLogList(@RequestBody Map<String,Object> map) {
        //String taskId=map.get("taskId").toString();
        //mesTaskLog.setTaskId(taskId);
        String username=map.get("username").toString();
        MesCheckLog mesTaskLog=new MesCheckLog();
        Map<String,Object> params=mesTaskLog.getParams();
        params.put("loginName",username);
        List<MesCheckLog> list = iMesCheckLogService.selectMesCheckLogList(mesTaskLog);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

    //保存质检单
    @PostMapping("/zjd/add")
    @ResponseBody
    public TableDataInfo saveZJD(@RequestBody MesCheckLog mesTaskLog) {
        TableDataInfo rspData = new TableDataInfo();
        if(iMesCheckLogService.insertMesCheckLog(mesTaskLog)>0){
            rspData.setCode(0);
        }else{
            rspData.setCode(1);
        }
        return rspData;
    }
    @GetMapping("/zjd/getReason")
    public TableDataInfo getReason()
    {
        List<Map<String, Object>> list = jdbcTemplate.queryForList("select id as value, blight as text from mes_blight");
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }
    //设备维修
    @PostMapping("/zjd/getDetails")
    @ResponseBody
    public TableDataInfo getSbwx(@RequestBody Map<String,Object> map) {
        long id=Long.parseLong(map.get("id").toString());
        MesCheckLog mesCheckLog=iMesCheckLogService.selectMesCheckLogById(id);
        List<MesCheckLog> list = new ArrayList<>();
        list.add(mesCheckLog);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }
}
