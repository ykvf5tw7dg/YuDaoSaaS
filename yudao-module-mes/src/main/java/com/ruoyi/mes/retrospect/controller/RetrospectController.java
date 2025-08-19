package com.ruoyi.mes.retrospect.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.dbdetail.domain.DbDetail;
import com.ruoyi.mes.dbdetail.service.IDbDetailService;
import com.ruoyi.mes.retrospect.domain.Retrospect;
import com.ruoyi.mes.retrospect.service.IRetrospectService;
import com.ruoyi.mes.sales.domain.MesSalesMaterial;
import com.ruoyi.mes.sales.service.IMesSalesMaterialService;
import com.ruoyi.mes.tbrecord.domain.TbRecord;
import com.ruoyi.mes.tbrecord.service.TbRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 加工任务Controller
 *
 * @author robin
 * @date 2022-03-21
 */
@Controller
@RequestMapping("/mes/retrospect")
public class RetrospectController extends BaseController
{
    private String prefix = "mes/retrospect";

    @Autowired
    private IRetrospectService iRetrospectService;


    @Autowired
    private IMesSalesMaterialService mesSalesMaterialService;


    @GetMapping()
    public String task()
    {
        return prefix + "/view";
    }

    /**
     * 查询加工任务列表
     */
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Retrospect retrospect)
    {
        startPage();
        //Map<String,Object> map=new HashMap<>();
        //map.put("loginName",getLoginName());
        //retrospect.setParams(map);
        List<Retrospect> list = iRetrospectService.selectRetrospectList(retrospect);
        for (Retrospect r : list){
            MesSalesMaterial mesSalesMaterial = new MesSalesMaterial();
            mesSalesMaterial.setSalesId(r.getSalesCode());
            MesSalesMaterial ml = mesSalesMaterialService.selectIndexMaterialInfo(mesSalesMaterial);
            if (ml != null){
                r.setMaterialName(ml.getMaterialName());
                r.setQty(ml.getSalesNum().toString());
                r.setChanpingCode(ml.getChanpingCode());
            }
        }
        return getDataTable(list);
    }



    @RequestMapping("/toDetail")
    public String toDetail(@RequestParam String chanpingCode,
                           @RequestParam String erpOrder,
                           @RequestParam String sortSeq,
                           ModelMap mmap){
        mmap.put("chanpingCode", chanpingCode);
        mmap.put("erpOrder", erpOrder);
        mmap.put("sortSeq", sortSeq);
        return prefix + "/chanpingdetail";
    }


    @Autowired
    private TbRecordService tbRecordService;

    @Autowired
    private JdbcTemplate jdbcTemplate;


    @RequestMapping("/detailList")
    @ResponseBody
    public TableDataInfo detailList(@RequestParam("chanpingCode") String chanpingCode,
                                    @RequestParam("erpOrder") String erpOrder,
                                    @RequestParam("sortSeq") String sortSeq)
    {
        String param = "";
        List<String> tempList = new ArrayList<>();
        List<Map<String,Object>>  mapList = jdbcTemplate.queryForList("select cTVCode from mes_db_detail where MoCode = '" + erpOrder +"' and SortSeq = '"+ sortSeq +"'");
        if (mapList != null && mapList.size() > 0){
            for (Map<String,Object> map : mapList){
                String cTVCode = map.get("cTVCode") + "";
                if (StringUtils.isNotEmpty(cTVCode)){
                    if (!tempList.contains(cTVCode)){
                        param += "0" + cTVCode + ",";
                    }
                    tempList.add(cTVCode);
                }
            }
        }
        if (StringUtils.isNotEmpty(param)){
            startPage();
            TbRecord tbRecord = new TbRecord();
            tbRecord.setcInvCode(chanpingCode);
            tbRecord.setArr(Convert.toStrArray(param.substring(0,param.lastIndexOf(","))));
            List<TbRecord> list = tbRecordService.selectTbRecordList(tbRecord);
            for (TbRecord tb : list) {
                String recordTime = tb.getRecordTime();
                if (StringUtils.isNotEmpty(recordTime)){
                    recordTime = recordTime.substring(0,11);
                    List<Map<String,Object>> oolist = jdbcTemplate.queryForList(" select field_name,field_value from mes_collect_other_hour_23 " +
                            " where field_name = '铆接力' and SUBSTR(update_time,1,10) = '" + recordTime + "' order by update_time desc ");
                    if (oolist != null && oolist.size() > 0){
                        tb.setFieldValue(oolist.get(0).get("field_value")+"");
                    }

                }

                /*String dbdBh = tb.getDBD_bh();
                if (StringUtils.isNotEmpty(dbdBh)){
                    List<Map<String,Object>> tvlist = jdbcTemplate.queryForList(" select cTVBatch from mes_db_detail where cTVCode = '" +dbdBh+"'");
                    if (tvlist != null && tvlist.size() > 0){
                        tb.setCtvBatch(tvlist.get(0).get("cTVBatch") + "");
                    }
                }*/


            }

            return getDataTable(list);
        }
        startPage();
        TbRecord tbRecord = new TbRecord();
        tbRecord.setcInvCode(chanpingCode);
        List<TbRecord> list = new ArrayList<>();
        return getDataTable(list);
    }



    @RequestMapping("/toDetailBatch")
    public String toDetailBatch(@RequestParam String dbdbh,
                           ModelMap mmap){
        mmap.put("dbdbh", dbdbh);
        return prefix + "/chanpingdetail";
    }


    @Autowired
    private IDbDetailService dbDetailService;


    @RequestMapping("/batchList")
    @ResponseBody
    public TableDataInfo batchList(@RequestParam("dbdbh") String dbdbh)
    {
        startPage();
        DbDetail dbDetail = new DbDetail();
        dbDetail.setDbdbh(dbdbh);
        List<DbDetail> list = dbDetailService.selectDbDetailList(dbDetail);
        if (list != null && list.size() > 0){
            for (DbDetail d : list){
                if (StringUtils.isNotEmpty(d.getMaterialCode())){
                    List<Map<String,Object>> mapList = jdbcTemplate
                            .queryForList("select material_name as 'materialName' from mes_material where id = '" + d.getMaterialCode() + "'");
                    if (mapList != null && mapList.size() > 0){
                        d.setMaterialName(mapList.get(0).get("materialName")+"");
                    }
                }

            }
        }

        return getDataTable(list);
    }


}
