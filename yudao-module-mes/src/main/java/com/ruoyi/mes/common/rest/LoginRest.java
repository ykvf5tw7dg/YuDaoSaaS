package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.SelectDictData;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.shiro.service.SysPasswordService;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.task.domain.GswTask;
import com.ruoyi.mes.task.service.GswTaskService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rest/app")
public class LoginRest {
    @Autowired
    private ISysUserService userService;
    @Autowired
    private SysPasswordService passwordService;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostMapping("/login")
    @ResponseBody
    public Map<String,Object> login(@RequestBody Map<String, Object> body){
        Map<String,Object> map=new HashMap<>();
        String username=body.get("username").toString();
        String password=body.get("password").toString();
        if(StringUtils.isNotEmpty(username) && StringUtils.isNotEmpty(password)){
            SysUser sysUser=userService.selectUserByLoginName(username);

            if(sysUser==null){
                //用户不存在
                map.put("code",300);
            }else{
                String nowPass=passwordService.encryptPassword(username, password, sysUser.getSalt());
                if(nowPass.equals(sysUser.getPassword())){
                    //登录成功
                    map.put("code",200);
                    map.put("user",sysUser);
                }else{
                    //密码错误
                    map.put("code",500);
                }
            }
        }else{
            //用户名密码不能为空
            map.put("code",400);
        }
        return map;
    }

    @PostMapping("/checkPass")
    @ResponseBody
    public Map<String,Object> checkPass(@RequestBody Map<String,Object> map){
        Map<String,Object> resMap=new HashMap<>();
        String loginName=map.get("loginName").toString();
        String password=map.get("password").toString();
        if(StringUtils.isNotEmpty(loginName) && StringUtils.isNotEmpty(password)){
            SysUser sysUser=userService.selectUserByLoginName(loginName);
            if(sysUser==null){
                //用户不存在
                resMap.put("code",300);
            }else{
                if(passwordService.matches(sysUser,password)){
                    resMap.put("code",200);
                }else{
                    //原密码不对
                    resMap.put("code",600);
                }
            }
        }else{
            //用户名密码不能为空
            resMap.put("code",400);
        }
        return resMap;
    }
    @PostMapping("/changePass")
    @ResponseBody
    public Map<String,Object> changePass(@RequestBody Map<String,Object> map){
        Map<String,Object> resMap=new HashMap<>();
        String username=map.get("username").toString();
        String password=map.get("password").toString();
        String passwordNew=map.get("passwordNew").toString();
        if(StringUtils.isNotEmpty(username) && StringUtils.isNotEmpty(password)){
            SysUser sysUser=userService.selectUserByLoginName(username);
            if(sysUser==null){
                //用户不存在
                resMap.put("code",300);
            }else{
                if(passwordService.matches(sysUser,password)){
                    sysUser.setPassword(passwordService.encryptPassword(username, passwordNew, sysUser.getSalt()));
                    sysUser.setPwdUpdateDate(DateUtils.getNowDate());
                    if (userService.resetUserPwd(sysUser) > 0){
                        resMap.put("code",200);
                    }else{
                        //密码错误
                        resMap.put("code",500);
                    }
                }else{
                    //原密码不对
                    resMap.put("code",600);
                }
            }
        }else{
            //用户名密码不能为空
            resMap.put("code",400);
        }
        return resMap;
    }

    @PostMapping("/getEqu")
    @ResponseBody
    public TableDataInfo getEquStatus(String sessionId) {
        List<Map<String,Object>> mapList=jdbcTemplate.queryForList("select equ_name,status,equ_code,avg_capacity from mes_equipment");
        if(mapList.size()>0){
            for(Map<String,Object> map:mapList){
                map.put("lyl",String.format("%.2f",Math.random()*100));
                float lyl=(float) Math.random()*100;
                map.put("zb_yx",String.format("%.2f",lyl));
                float dj_bl=yx_XL(100-lyl);
                map.put("zb_dj",String.format("%.2f",dj_bl));
                float gz_bl=yx_XL(100-lyl-dj_bl);
                map.put("zb_gz",String.format("%.2f",gz_bl));

                map.put("jrcl",String.format("%.2f",Math.random()*100));
                map.put("ljcl",String.format("%.2f",Math.random()*10000));
            }
        }
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(mapList);
        rspData.setTotal(new PageInfo(mapList).getTotal());
        return rspData;
    }
    public float yx_XL(float max_xl){
        float lyl=(float) Math.random()*100;
        if(lyl<max_xl){
            return lyl;
        }else{
            return yx_XL(max_xl);
        }
    }

    //用户列表
    @GetMapping("/getUser")
    @ResponseBody
    public TableDataInfo getUser() {
        List<Map<String,Object>> list = jdbcTemplate.queryForList("select login_name as 'login_name',user_name as 'user_name' from sys_user where del_flag='0'");
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }
    //用户列表
    @PostMapping("/getUser4Role")
    @ResponseBody
    public TableDataInfo getUser4Role(@RequestBody Map<String,Object> map) {
        String roleName=map.get("roleName").toString();
        List<Map<String,Object>> list = jdbcTemplate.queryForList("select login_name as 'loginName',user_name as 'userName' from sys_user u left join sys_user_role ur on u.user_id=ur.user_id LEFT JOIN sys_role r on r.role_id=ur.role_id where u.del_flag='0' and r.role_name='"+roleName+"' order by u.login_name");
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        return rspData;
    }

    @Autowired
    private DictService dictService;
    //应用列表
    @GetMapping("/config/getAppType")
    @ResponseBody
    public TableDataInfo getAppType() {
        List<SelectDictData> list = dictService.getType("sys_app_type");
        List<Map<String,Object>> mapList=new ArrayList<>();
        if(list.size()>0){
            for(SelectDictData data:list){
                Map<String,Object> map= new HashMap<>();
                map.put("text",data.getDictLabel());
                map.put("value",data.getDictValue());
                mapList.add(map);
            }
        }
        TableDataInfo rspData = new TableDataInfo();
        rspData.setRows(mapList);
        rspData.setCode(0);
        return rspData;
    }
    //大屏列表
    @GetMapping("/config/getScreenHome")
    @ResponseBody
    public TableDataInfo getScreenHome() {
        List<SelectDictData> list = dictService.getType("sys_app_screen_home");
        List<Map<String,Object>> mapList=new ArrayList<>();
        if(list.size()>0){
            for(SelectDictData data:list){
                Map<String,Object> map= new HashMap<>();
                map.put("text",data.getDictLabel());
                map.put("value",data.getDictValue());
                mapList.add(map);
            }
        }
        TableDataInfo rspData = new TableDataInfo();
        rspData.setRows(mapList);
        rspData.setCode(0);
        return rspData;
    }



    @Autowired
    private GswTaskService gswTaskService;

    @PostMapping("/selectTaskList")
    public TableDataInfo selectTaskList(@RequestBody GswTask gswTask){
        List<GswTask> list = gswTaskService.selectList(gswTask);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setTotal(list.size());
        rspData.setRows(list);
        return rspData;
    }



    @GetMapping("/startSaleOrder")
    public Map<String,Object> startSaleOrder(@RequestParam String saleOrderCode, @RequestParam Long lineId){
        Map<String,Object> resMap = new HashMap<>();
        List<Map<String,Object>> list = jdbcTemplate
                .queryForList("select sale_order_status from mes_task " +
                        " where sale_order_code = '"+saleOrderCode + "' and line_id = '" + lineId + "'");
        if (list != null && list.size() > 0){
            String a = list.get(0).get("sale_order_status") + "";
            if (a.equals("1")){
                resMap.put("code",500);
                resMap.put("msg","该订单产线已开始");
                return resMap;
            } else if (a.equals("2")){
                resMap.put("code",500);
                resMap.put("msg","该订单产线已结束");
                return resMap;
            } else if (a.equals("3")) {
                resMap.put("code",500);
                resMap.put("msg","该订单产线已暂停");
                return resMap;
            }
        }

        List<Map<String,Object>> testList = jdbcTemplate.queryForList(" select sale_order_status from mes_task " +
                " where line_id = '" + lineId + "'");
        if (testList != null && testList.size() > 0){
            for (Map<String,Object> m : testList){
                if (m.get("sale_order_status").toString().equals("1")){
                    resMap.put("msg","该产线在生产中");
                    return resMap;
                }
            }
        }

        String time = DateUtils.getTime();
        Object[] objects = {time,time,"1",saleOrderCode,lineId};
        int row = jdbcTemplate.update(" update mes_task set start_time = ?,restart_time = ?,sale_order_status = ? where sale_order_code = ? and line_id = ? ",objects);
        if (row > 0){
            resMap.put("code",0);
            resMap.put("msg","已开始");
            return resMap;
        }
        resMap.put("code",500);
        resMap.put("msg","开始失败");
        return resMap;
    }


    @GetMapping("/stopSaleOrder")
    public Map<String,Object> stopSaleOrder(@RequestParam String saleOrderCode,@RequestParam Long lineId){
        Map<String,Object> resMap = new HashMap<>();
        List<Map<String,Object>> list = jdbcTemplate
                .queryForList("select sale_order_status,restart_time from mes_task " +
                        " where sale_order_code = '"+saleOrderCode + "' and line_id = '" + lineId + "'");
        String restartTime = "";
        if (list != null && list.size() > 0){
            restartTime = list.get(0).get("restart_time") + "";
            String a = list.get(0).get("sale_order_status") + "";
            if (a.equals("0")){
                resMap.put("code",500);
                resMap.put("msg","该订单产线未开始");
                return resMap;
            } else if (a.equals("2")){
                resMap.put("code",500);
                resMap.put("msg","该订单产线已结束");
                return resMap;
            }
        }
        if (StringUtils.isEmpty(restartTime)){
            resMap.put("code",500);
            resMap.put("msg","订单产线开始时间未记录");
            return resMap;
        }

        String time = DateUtils.getTime();
        Object[] objects = {"3",saleOrderCode,lineId};
        int row = jdbcTemplate.update(" update mes_task set sale_order_status = ? where sale_order_code = ? and line_id = ? ",objects);
        if (row > 0){
            List<Map<String,Object>> mapList =
                    jdbcTemplate.queryForList("select equ_code,equ_location,equ_location_code from mes_equipment where equ_location_code = '" + lineId + "'");
            if (!mapList.isEmpty()) {
                gswTaskService.countLoss(mapList,restartTime,time,saleOrderCode);
            }
            resMap.put("code",0);
            resMap.put("msg","已暂停");
            return resMap;
        }
        resMap.put("code",500);
        resMap.put("msg","暂停失败");
        return resMap;

    }



    @GetMapping("/restartSaleOrder")
    public Map<String,Object> restartSaleOrder(@RequestParam String saleOrderCode,@RequestParam Long lineId){
        Map<String,Object> resMap = new HashMap<>();
        List<Map<String,Object>> list = jdbcTemplate
                .queryForList("select sale_order_status from mes_task " +
                        " where sale_order_code = '"+saleOrderCode + "' and line_id = '" + lineId + "'");
        if (list != null && list.size() > 0){
            String a = list.get(0).get("sale_order_status") + "";
            if (a.equals("0")){
                resMap.put("code",500);
                resMap.put("msg","该订单产线未开始");
                return resMap;
            } else if (a.equals("2")){
                resMap.put("code",500);
                resMap.put("msg","该订单产线已结束");
                return resMap;
            }
        }

        String time = DateUtils.getTime();
        Object[] objects = {time,"1",saleOrderCode,lineId};
        int row = jdbcTemplate.update(" update mes_task set restart_time = ?,sale_order_status = ? where sale_order_code = ? and line_id = ? ",objects);
        if (row > 0){
            resMap.put("code",0);
            resMap.put("msg","已继续");
            return resMap;
        }
        resMap.put("code",500);
        resMap.put("msg","继续失败");
        return resMap;

    }



    @GetMapping("/endSaleOrder")
    public Map<String,Object> endSaleOrder(@RequestParam String saleOrderCode,@RequestParam Long lineId){
        Map<String,Object> resMap = new HashMap<>();
        List<Map<String,Object>> list = jdbcTemplate
                .queryForList("select sale_order_status,restart_time from mes_task " +
                        " where sale_order_code = '"+saleOrderCode + "' and line_id = '" + lineId + "'");
        String restartTime = "";
        if (list != null && list.size() > 0){
            String a = list.get(0).get("sale_order_status") + "";
            restartTime = list.get(0).get("restart_time") + "";
            if (a.equals("0")){
                resMap.put("code",500);
                resMap.put("msg","该订单未开始");
                return resMap;
            } else if (a.equals("2")){
                resMap.put("code",500);
                resMap.put("msg","该订单已结束");
                return resMap;
            } else if (a.equals("3")){
                resMap.put("code",500);
                resMap.put("msg","该订单已暂停");
                return resMap;
            }
        }
        String time = DateUtils.getTime();
        Object[] objects = {time,"2",saleOrderCode,lineId};
        int row = jdbcTemplate.update("update mes_task set end_time = ?,sale_order_status = ? where sale_order_code = ? and line_id = ? ",objects);
        if (row > 0){
            List<Map<String,Object>> mapList =
                    jdbcTemplate.queryForList("select equ_code,equ_location,equ_location_code from mes_equipment where equ_location_code = '" + lineId + "'");
            if (!mapList.isEmpty()) {
                gswTaskService.countLoss(mapList,restartTime,time,saleOrderCode);
            }
            resMap.put("code",0);
            resMap.put("msg","已结束");
            return resMap;
        }
        resMap.put("code",500);
        resMap.put("msg","结束失败");
        return resMap;

    }



}
