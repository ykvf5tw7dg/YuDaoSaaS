package com.ruoyi.mes.common.controller;

import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.ConfigService;
import com.ruoyi.mes.common.domain.IndexApi;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysLogininforService;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by FanXY on 2024/9/12
 */
@Controller
@RequestMapping("/mes/indexApi")
@RequiredArgsConstructor
public class IndexApiController extends BaseController {

    private final JdbcTemplate jdbcTemplate;
    private final ConfigService configService;

    /**
     * 金悦异常提示
     * @param indexApi
     * @return
     */
    @PostMapping("jyData")
    @ResponseBody
    public AjaxResult jyData(IndexApi indexApi) {
        if (indexApi.getCode() != null && "1".equals(indexApi.getCode())) {
            String sql = "select * from mes_index where code = ? order by create_time desc limit 20";
            List<Map<String, Object>> indexApis = jdbcTemplate.queryForList(sql, indexApi.getCode());
            return AjaxResult.success(indexApis);
        } else {
            return AjaxResult.success();
        }
    }

    /**
     * 环缝焊机异常提示
     * @param indexApi
     * @return
     */
    @PostMapping("hfData")
    @ResponseBody
    public AjaxResult hfData(IndexApi indexApi) {
        if (indexApi.getCode() != null && "2".equals(indexApi.getCode())) {
            String sql = "select * from mes_index where code = ? order by create_time desc limit 20";
            List<Map<String, Object>> indexApis = jdbcTemplate.queryForList(sql, indexApi.getCode());
            return AjaxResult.success(indexApis);
        } else {
            return AjaxResult.success();
        }
    }

    /**
     * 金悦接口管理
     * @param indexApi
     * @return
     */
    @PostMapping("jyEdit")
    @ResponseBody
    public AjaxResult editApi(IndexApi indexApi) {
        if (indexApi.getCode() != null) {
            String sql1 = "update sys_config set config_value = ? where config_key = ?";
            if ("0".equals(indexApi.getStatus())) {
                indexApi.setMsg("挂起上传设备同步接口");
                Object[] arg = new Object[]{"false", "system.jinYue.enabled"};
                jdbcTemplate.update(sql1, arg);
            } else if ("1".equals(indexApi.getStatus())) {
                String key = configService.getKey("system.jinYue.enabled");
                if (!"true".equals(key)) {
                    Object[] arg = new Object[]{"true", "system.jinYue.enabled"};
                    jdbcTemplate.update(sql1, arg);
                }
                indexApi.setMsg("运行上传设备同步接口");
            }
            String sql = "insert into mes_index (code,msg,create_time,title) values(?,?,?,?)";
            jdbcTemplate.update(sql, indexApi.getCode(), indexApi.getMsg(), DateUtil.now(), indexApi.getTitle());
            return AjaxResult.success();
        } else {
            return AjaxResult.success();
        }
    }

    @GetMapping("apiSwitch")
    @ResponseBody
    public AjaxResult apiSwitch() {
        Map<String, Object> map = new HashMap<>();
        map.put("jySwitch", configService.getKey("system.jinYue.enabled"));
        map.put("hfSwitch", configService.getKey("system.collector.enabled"));
        return AjaxResult.success(map);
    }

    /**
     * 环缝焊机接口管理
     * @param indexApi
     * @return
     */
    @PostMapping("hfEdit")
    @ResponseBody
    public AjaxResult editHfApi(IndexApi indexApi) {
        if (indexApi.getCode() != null) {
            String sql1 = "update sys_config set config_value = ? where config_key = ?";
            if ("0".equals(indexApi.getStatus())) {
                indexApi.setMsg("挂起环缝焊机同步接口");
                Object[] arg = new Object[]{"false", "system.collector.enabled"};
                jdbcTemplate.update(sql1, arg);
            } else if ("1".equals(indexApi.getStatus())) {
                String key = configService.getKey("system.collector.enabled");
                if (!"true".equals(key)) {
                    Object[] arg = new Object[]{"true", "system.collector.enabled"};
                    jdbcTemplate.update(sql1, arg);
                }
                indexApi.setMsg("运行环缝焊机同步接口");
            }
            String sql = "insert into mes_index (code,msg,create_time,title) values(?,?,?,?)";
            jdbcTemplate.update(sql, indexApi.getCode(), indexApi.getMsg(), DateUtil.now(), indexApi.getTitle());
            return AjaxResult.success();
        } else {
            return AjaxResult.success();
        }
    }

    /**
     * 接口管理信息提示
     * @param indexApi
     * @return
     */
    @PostMapping("editData")
    @ResponseBody
    public AjaxResult editData(IndexApi indexApi) {
        if ("3".equals(indexApi.getCode())) {
            String sql = "select * from mes_index where code = ? order by create_time desc limit 20";
            List<Map<String, Object>> indexApis = jdbcTemplate.queryForList(sql, indexApi.getCode());
            return AjaxResult.success(indexApis);
        } else {
            return AjaxResult.success();
        }
    }



    /**
     * 接口调用统计
     * @return
     */
    @PostMapping("count")
    @ResponseBody
    public AjaxResult count() {
        String today = DateUtil.today();
        String day = today.substring(0,10)+"%";
        String yearM = today.substring(2,4)+today.substring(5,7);
        String sql = "select count(*) as jyCount from mes_recept_image_"+yearM+" where createTime like ?";
        String sql3 = "select createTime from mes_recept_image_"+yearM+" where createTime like ? order by createTime desc limit 1";
        List<Map<String, Object>> list3 = jdbcTemplate.queryForList(sql3, day);
        List<Map<String, Object>> list1 = jdbcTemplate.queryForList(sql, day);
        String sql2 = "select count(*) as hfCount from mes_collect_base where update_time like ?";
        List<Map<String, Object>> list2 = jdbcTemplate.queryForList(sql2, day);
        String sql4 = "select update_time from mes_collect_base where update_time like ? order by update_time desc limit 1";
        List<Map<String, Object>> list4 = jdbcTemplate.queryForList(sql4, day);
        Map<String, Object> map = new HashMap<>();
        map.put("jyCount", list1.get(0).get("jyCount"));
        map.put("hfCount", list2.get(0).get("hfCount"));
        map.put("jyTime", list3.isEmpty()?"":list3.get(0).get("createTime"));
        map.put("hfTime", list4.isEmpty()?"":list4.get(0).get("update_time"));
        return AjaxResult.success(map);
    }

    /**
     * 登录信息
     * @return
     */
    @GetMapping("login")
    @ResponseBody
    public AjaxResult login() {
        ShiroUtils.getLoginName();
        String sql = "select * from sys_logininfor where login_name = ? order by login_time desc limit 2";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql, ShiroUtils.getLoginName());
        Object loginTime = maps.get(1).get("login_time");
        Map<String, Object> map = new HashMap<>();
        map.put("loginTime", loginTime);
        map.put("loginName", ShiroUtils.getLoginName());
        map.put("loginIp", maps.get(0).get("ipaddr"));
        map.put("browser", maps.get(0).get("browser"));
        map.put("os", maps.get(0).get("os"));
        map.put("msg", maps.get(0).get("msg"));
        return AjaxResult.success(map);
    }

    /**
     * 保存编辑快速访问
     * @param id
     * @return code：0 操作成功
     */
    @GetMapping("saveFAccess/{id}")
    @ResponseBody
    public AjaxResult saveFAccess(@PathVariable("id") Long id) {
        String sql = "update sys_menu set fast_access = '1' where menu_id = ?";
        return AjaxResult.success(jdbcTemplate.update(sql, id));
    }

    /**
     * 取消编辑快速访问
     * @param id
     * @return code：0 操作成功
     */
    @GetMapping("delFAccess/{id}")
    @ResponseBody
    public AjaxResult delFAccess(@PathVariable("id") Long id) {
        String sql = "update sys_menu set fast_access = '0' where menu_id = ?";
        return AjaxResult.success(jdbcTemplate.update(sql, id));
    }

    /**
     * 快速访问入口
     * @return
     */
    @GetMapping("fAccess")
    @ResponseBody
    public AjaxResult fAccess() {
        String sql = "select menu_id, menu_name as name, url, icon from sys_menu where fast_access = '1'";
        return AjaxResult.success(jdbcTemplate.queryForList(sql));
    }

    /**
     * 快速访问编辑内容
     * @return
     */
    @PostMapping("menu")
    @ResponseBody
    public AjaxResult menu() {
        String sql = "select menu_id, menu_name as name, url, icon from sys_menu where menu_type = 'C' and visible = '0' and target = '0' and icon is not null";
        return AjaxResult.success(jdbcTemplate.queryForList(sql));
    }

}
