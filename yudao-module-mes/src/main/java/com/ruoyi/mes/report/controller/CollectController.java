package com.ruoyi.mes.report.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.report.domain.dto.CollectDTO;
import com.ruoyi.mes.report.domain.po.Collect;
import com.ruoyi.mes.report.domain.vo.CollectVO;
import com.ruoyi.mes.report.service.CollectService;
import com.ruoyi.mes.report.util.ReportUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Created by FanXY on 2024/9/12
 */
@Controller
@RequestMapping("/mes/report/collect")
@RequiredArgsConstructor
public class CollectController extends BaseController {

    private final CollectService collectService;
    private final JdbcTemplate jdbcTemplate;

    private String prefix = "mes/report/collect/";

    @GetMapping()
    public String index() {
        return prefix + "view";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo add(Collect collect) {
        startPage();
        collect.setTableName(getTableName("mes_collect_base_"));
        List<Collect> list = collectService.listCollect(collect);
        List<CollectVO> listVO = BeanUtil.copyToList(list, CollectVO.class);
        listVO.forEach(item -> {
            String sendObj = ReportUtil.sendObj(item.getCollectDTO().getA2());
            item.setSendObj(sendObj);
        });
        return getDataTable(list, listVO);
    }

    @GetMapping("edit/{id}")
    public String edit(@PathVariable Long id, ModelMap mmp){
        Collect collect = collectService.getCollect(id,getTableName("mes_collect_base_"));
        if (collect.getRemark() != null){
            CollectDTO collectDTO = JSON.parseObject(collect.getRemark(), CollectDTO.class);
            CollectVO collectVO = new CollectVO();
            collectVO.setCollectDTO(collectDTO);
            collectVO.setId(collect.getId());
            String sendObj = ReportUtil.sendObj(collectVO.getCollectDTO().getA2());
            collectVO.setSendObj(sendObj);
            mmp.put("collect", collectVO);
        }
        return prefix + "edit";
    }

    @GetMapping("detail/{barCode}")
    public String detail(@PathVariable String barCode, ModelMap mmp){
       String sql = "select * from {} where field_id = 'A1' and field_value = ?";
        String format = StringUtils.format(sql, getTableName("mes_collect_other_"));
        List<Map<String, Object>> list = jdbcTemplate.queryForList(format, barCode);
        if (list.size() == 1){
            Map<String, Object> map = list.get(0);
            String sql1 = "select id, remark from {} where id = ?";
            String format1 = StringUtils.format(sql1, getTableName("mes_collect_base_"));
            List<Map<String, Object>> maps = jdbcTemplate.queryForList(format1, map.get("mes_id"));
            CollectDTO collectDTO = JSON.parseObject(maps.get(0).get("remark").toString(), CollectDTO.class);
            CollectVO collectVO = new CollectVO();
            collectVO.setCollectDTO(collectDTO);
            String sendObj = ReportUtil.sendObj(collectVO.getCollectDTO().getA2());
            collectVO.setSendObj(sendObj);
            mmp.put("collect", collectVO);
        }
        return prefix + "detail";
    }

    @GetMapping("selectBarCode/{barCode}")
    @ResponseBody
    public AjaxResult selectBarCode(@PathVariable("barCode") String barCode){
        String sql = "select * from {} where field_id = 'A1' and field_value = ?";
        String format = StringUtils.format(sql, getTableName("mes_collect_other_"));
        List<Map<String, Object>> list = jdbcTemplate.queryForList(format, barCode);
        if (list.size() == 1){
            return AjaxResult.success(list.get(0));
        }else {
            return AjaxResult.error("该条码未经过MES系统");
        }
    }

    @PostMapping("edit")
    @ResponseBody
    public AjaxResult edit(@RequestBody CollectVO collectvo){
        return toAjax(collectService.updateCollect(collectvo,getTableName("mes_collect_base_")));
    }

    private String getTableName(String tableName){
        String today = DateUtil.today();
        return tableName + today.substring(2, 4)+today.substring(5, 7);
    }



    @GetMapping("selectWorkStatus")
    @ResponseBody
    public AjaxResult selectWorkStatus(){
//        Collect collect = new Collect();
//        collect.setTableName(getTableName("mes_collect_base_"));
//        List<Collect> list = collectService.listCollect(collect);
//        List<String> strings = new ArrayList<>(list.stream().collect(Collectors.toMap(
//                item -> item.getCollectDTO().getWorkStatus(),
//                item -> item.getCollectDTO().getWorkStatus(),
//                (key1, key2) -> key1
//        )).values());
//        return AjaxResult.success(strings);
        String sql = "select distinct work_status as workStatus from " + getTableName("mes_collect_base_");
        return AjaxResult.success(jdbcTemplate.queryForList(sql));
    }

    @GetMapping("selectMesCode")
    @ResponseBody
    public AjaxResult selectMesCode(){
        String sql = "select equ_code as mesCode,equ_name as equName from mes_equipment";
        return AjaxResult.success(jdbcTemplate.queryForList(sql));
    }



}
