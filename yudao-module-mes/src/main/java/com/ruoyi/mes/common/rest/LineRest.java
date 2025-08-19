package com.ruoyi.mes.common.rest;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.line.issue.domain.LineIssue;
import com.ruoyi.mes.line.issue.service.ILineIssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rest/app/line")
@CrossOrigin(origins = "*")
public class LineRest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ILineIssueService lineIssueService;


    @RequestMapping("/getMaterialInfo")
    @ResponseBody
    public Map<String,Object> getMaterialInfo(@RequestBody Map<String, Object> map){
        String qrCode = map.get("qrCode").toString();
        Map<String,Object> body = jdbcTemplate.queryForMap("select material_code as 'materialCode',batch_number as 'batchNumber',num as 'issueNum' from mes_line_tiaoma where qr_code = " + qrCode);
        String materialCode = body.get("materialCode").toString();
        if (StringUtils.isNotEmpty(materialCode)){
            Map<String,Object> tmap = jdbcTemplate.queryForMap("select m.material_name as 'materialName' from mes_material_haoyue h left join mes_material m on h.material_id = m.id where h.haoyue_id = " + materialCode);
            body.put("materialName",tmap.get("materialName").toString());
        }
        return body;
    }



    @RequestMapping("/getMaterial")
    @ResponseBody
    public TableDataInfo getMaterial(@RequestParam("pageNum") Integer pageNum,
                                     @RequestParam("pageSize") Integer pageSize) {
        //Integer pageNum = Integer.valueOf(body.get("pageNum").toString());
        //Integer pageSize = Integer.valueOf(body.get("pageSize").toString());
        int a = (pageNum - 1)*pageSize;
        List<Map<String,Object>> list = jdbcTemplate.queryForList("select id as 'materialCode',material_name as 'materialName',model as 'model',unit_name as 'unitName' from mes_material limit " + a + "," + pageSize);
        List<Map<String,Object>> list2 = jdbcTemplate.queryForList("select id as 'materialCode',material_name as 'materialName' from mes_material");
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list2).getTotal());
        return rspData;
    }


    //获取收料单信息，批次号唯一
    @PostMapping("/getReceiveMaterial")
    @ResponseBody
    public List<Map<String,Object>> getReceiveMaterial(@RequestBody Map<String, Object> body){
        String batchNumber = body.get("batchNumber").toString();
        String materialCode = body.get("materialCode").toString();
        if (StringUtils.isEmpty(batchNumber) || StringUtils.isEmpty(materialCode)){
            return null;
        }
        List<Map<String,Object>> list = jdbcTemplate.queryForList("select batch_number as 'batchNumber', material_code as 'materialCode',material_name as 'materialName',receive_num as 'issueNum' " +
                " from mes_line_material_receive where batch_number= " + batchNumber + " and material_code= " + materialCode);
        return list;
    }


    @GetMapping("/getCraft")
    @ResponseBody
    public TableDataInfo getCraft(@RequestParam("craftName") String craftName) {
        //String craftName = body.get("craftName").toString();
        String sql = "select id as 'craftId',craft as 'craftName' from mes_craft ";
        if (StringUtils.isNotEmpty(craftName)){
            sql += " where craft like '%" + craftName + "%'";
        }
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }


    @GetMapping("/getUser")
    @ResponseBody
    public TableDataInfo getUser(@RequestParam("applyName") String applyName) {
        //String applyName = body.get("applyName").toString();
        String sql = "select u.user_id as 'applyId',u.user_name as 'applyName',t.dept_name as 'deptName' from sys_user u left join sys_dept t on u.dept_id = t.dept_id where u.del_flag='0' ";
        if (StringUtils.isNotEmpty(applyName)){
            sql += " and u.user_name like '%" + applyName + "%'";
        }
        List<Map<String,Object>> list = jdbcTemplate.queryForList(sql);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }


    //工位领用新增
    @PostMapping("/addLineIssue")
    @ResponseBody
    public Map<String,Object> addLineIssue(@RequestBody LineIssue lineIssue){
        Map<String,Object> map = new HashMap<>();
        int row = lineIssueService.insert(lineIssue);
        if (row > 0){
            map.put("code",200);
            return map;
        }
        map.put("code",500);
        return map;
    }

    //列表
    @PostMapping("/getLineIssueList")
    @ResponseBody
    public TableDataInfo getLineIssueList(@RequestBody LineIssue lineIssue) {
        List<LineIssue> list = lineIssueService.selectList(lineIssue);
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(0);
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }

}
