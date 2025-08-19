package com.ruoyi.mes.task.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.craft.domain.CraftMaterial;
import com.ruoyi.mes.craft.service.ICraftService;
import com.ruoyi.mes.line.issue.domain.LineIssue;
import com.ruoyi.mes.line.issue.service.ILineIssueService;
import com.ruoyi.mes.plan.domain.MesPlan;
import com.ruoyi.mes.plan.service.IMesPlanService;
import com.ruoyi.mes.task.domain.GswTask;
import com.ruoyi.mes.task.service.GswTaskService;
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
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.service.IMesTaskService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 加工任务Controller
 *
 * @author robin
 * @date 2022-03-21
 */
@Controller
@RequestMapping("/mes/work/task")
public class MesTaskController extends BaseController
{
    private String prefix = "mes/work/task";

    @Autowired
    private IMesTaskService mesTaskService;


    @Autowired
    private IMesPlanService mesPlanService;


    @Autowired
    private ICraftService iCraftService;


    @Autowired
    private ILineIssueService iLineIssueService;


    @Autowired
    private GswTaskService gswTaskService;

    @Autowired
    private JdbcTemplate jdbcTemplate;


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
    public TableDataInfo list(MesTask mesTask)
    {
        startPage();
        Map<String,Object> params=mesTask.getParams();
        params.put("loginName",getLoginName());
        List<MesTask> list = mesTaskService.selectMesTaskList(mesTask);
        return getDataTable(list);
    }

    @PostMapping("/tasklist")
    @ResponseBody
    public TableDataInfo list(GswTask gswTask)
    {
        startPage();
        List<GswTask> list = gswTaskService.selectList(gswTask);
        if (list != null && list.size() > 0){
            for (GswTask gs : list){
                List<Map<String,Object>> mapList = jdbcTemplate
                        .queryForList("select SUM(IFNULL(product_num1,0)) as 'productNum1', " +
                                " SUM(IFNULL(product_num2,0)) as 'productNum2',SUM(IFNULL(product_num3,0)) as 'productNum3' " +
                                " from mes_task_record where sale_order_code = '" + gs.getSaleOrderCode() +"' " +
                                " and line_id = '" + gs.getLineId() + "' group by sale_order_code,line_name ");
                if (mapList != null && mapList.size() > 0) {
                    gs.setProductNum1(mapList.get(0).get("productNum1")+"");
                    gs.setProductNum2(mapList.get(0).get("productNum2")+"");
                    gs.setProductNum3(mapList.get(0).get("productNum3")+"");
                }

                //加管径
                List<Map<String,Object>> tempList = jdbcTemplate.queryForList(" select IFNULL(FORMAT(pipe, 0),'') as 'pipe' " +
                        " from mes_sales where sale_order_code = '" + gs.getSaleOrderCode() + "'");
                if (tempList != null && tempList.size() > 0) {
                    gs.setPipe(tempList.get(0).get("pipe") + "");
                }
            }
        }
        /*if (list != null && list.size() > 0){
            for (GswTask gs : list){
                if (gs.getSaleOrderStatus().equals("2")){
                    List<Map<String,Object>> mapList =
                    jdbcTemplate.queryForList("select equ_code from mes_equipment where equ_location_code = '" + gs.getLineId() + "'");
                    if (mapList != null){
                        List<String> resList = new ArrayList<>();
                        for (Map<String,Object> map : mapList){
                            String res = ""+map.get("equ_code");
                            resList.add(res);
                        }
                        String startTime = gs.getStartTime().substring(0,16);//2024-01-12 18:18:18
                        String endTime = gs.getEndTime().substring(0,16);
                        if (resList.contains("A001")){
                            List<Map<String,Object>> lists1 =
                                    jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A001' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                            List<Map<String,Object>> lists2 =
                                    jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A002' and field_id = 'produceNum' and update_time like '"+startTime+"%'");
                            List<Map<String,Object>> liste1 =
                                    jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A001' and field_id = 'produceNum' and update_time like '"+endTime+"%'");
                            List<Map<String,Object>> liste2 =
                                    jdbcTemplate.queryForList("select field_value from mes_collect_other where mes_code = 'A002' and field_id = 'produceNum' and update_time like '"+endTime+"%'");

                            if (lists1!=null && lists2!=null && liste1!=null && liste2!=null){
                                BigDecimal a = new BigDecimal(lists1.get(0).get("field_value")+"");
                                BigDecimal b = new BigDecimal(liste1.get(0).get("field_value")+"");
                                BigDecimal c = new BigDecimal(lists2.get(0).get("field_value")+"");
                                BigDecimal d = new BigDecimal(liste2.get(0).get("field_value")+"");
                                BigDecimal a1 = b.subtract(a);
                                BigDecimal a2 = d.subtract(c);
                                BigDecimal res = a2.subtract(a1);

                            }

                        } else if (resList.contains("A003")){

                        } else if (resList.contains("A005")){

                        } else if (resList.contains("A007")){

                        }
                    }
                }
            }
        }*/
        return getDataTable(list);
    }


    /**
     * 导出加工任务列表
     */
    @Log(title = "加工任务", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    @ResponseBody
    public AjaxResult export(GswTask mesTask)
    {
        mesTask.setStatus("0");
        List<GswTask> list = gswTaskService.selectList(mesTask);
        if (list != null && list.size() > 0){
            for (GswTask gs : list){
                List<Map<String,Object>> mapList = jdbcTemplate
                        .queryForList("select SUM(IFNULL(product_num1,0)) as 'productNum1', " +
                                " SUM(IFNULL(product_num2,0)) as 'productNum2',SUM(IFNULL(product_num3,0)) as 'productNum3' " +
                                " from mes_task_record where sale_order_code = '" + gs.getSaleOrderCode() +"' " +
                                " and line_id = '" + gs.getLineId() + "' group by sale_order_code,line_name ");
                if (mapList != null && mapList.size() > 0) {
                    gs.setProductNum1(mapList.get(0).get("productNum1")+"");
                    gs.setProductNum2(mapList.get(0).get("productNum2")+"");
                    gs.setProductNum3(mapList.get(0).get("productNum3")+"");
                }

                //加管径
                List<Map<String,Object>> tempList = jdbcTemplate.queryForList(" select IFNULL(FORMAT(pipe, 0),'') as 'pipe' " +
                        " from mes_sales where sale_order_code = '" + gs.getSaleOrderCode() + "'");
                if (tempList != null && tempList.size() > 0) {
                    gs.setPipe(tempList.get(0).get("pipe") + "");
                }
            }
        }
        ExcelUtil<GswTask> util = new ExcelUtil<GswTask>(GswTask.class);
        return util.exportExcel(list, "加工任务数据");
    }

    /**
     * 新增加工任务
     */
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存加工任务
     */
    //@RequiresPermissions("mes:work:add")
    @Log(title = "加工任务", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(MesTask mesTask)
    {
        return toAjax(mesTaskService.insertMesTask(mesTask));
    }

    /**
     * 修改加工任务
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesTask mesTask = mesTaskService.selectMesTaskById(id);
        List<CraftMaterial> list = iCraftService.selectCraftMaterial(Long.valueOf(mesTask.getCraftCode()));
        if (list != null && list.size() > 0){
            String str = "";
            for (CraftMaterial cm : list){
                LineIssue li = new LineIssue();
                li.setCraftId(mesTask.getCraftCode());
                li.setMaterialCode(cm.getMaterialCode());
                List<LineIssue> ilist = iLineIssueService.selectList(li);
                if (ilist != null && ilist.size() > 0){
                    str += ilist.get(0).getBatchNumber() + ",";
                }
            }
            mesTask.setBatchNumbers(str.substring(0,str.lastIndexOf(",")));
        }
        mmap.put("mesTask", mesTask);
        return prefix + "/edit";
    }

    /**
     * 修改保存加工任务
     */
    //@RequiresPermissions("mes:work:edit")
    @Log(title = "加工任务", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(MesTask mesTask)
    {
        return toAjax(mesTaskService.updateMesTask(mesTask));
    }

    /**
     * 修改加工任务
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesTask mesTask = mesTaskService.selectMesTaskById(id);
        mmap.put("mesTask", mesTask);
        return prefix + "/detail";
    }

    /**
     * 删除加工任务
     */
    @RequiresPermissions("mes:task:remove")
    @Log(title = "加工任务", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(mesTaskService.deleteMesTaskByIds(ids));
    }



    @GetMapping("/editWorker/{id}")
    public String editWorker(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesTask mesTask = mesTaskService.selectMesTaskById(id);
        mmap.put("mesTask", mesTask);
        return prefix + "/editWorker";
    }



    @PostMapping("/editWorkerSave")
    @ResponseBody
    public AjaxResult editWorkerSave(MesTask mesTask)
    {
        return toAjax(mesTaskService.updateMesTask(mesTask));
    }



    @GetMapping("/editLine/{ids}")
    public String editLine(@PathVariable("ids") String ids, ModelMap mmap)
    {
        //MesTask mesTask = mesTaskService.selectMesTaskById(id);
        mmap.put("ids", ids);
        return prefix + "/editLine";
    }


    @PostMapping("/editLineSave")
    @ResponseBody
    public AjaxResult editLineSave(MesTask mesTask)
    {

        String[] arr = mesTask.getIds().split(",");
        for (String id2 : arr) {
            List<Map<String,Object>> list = jdbcTemplate.queryForList("select p.id from mes_task t " +
                    " left join mes_order o on t.order_code = o.order_code left join mes_plan p on o.plan_code = p.plan_code " +
                    " where t.id = '" + id2 + "'");

            if (list != null && list.size() > 0){
                Long id = Long.valueOf(list.get(0).get("id").toString());
                MesPlan mesPlan= new MesPlan();
                mesPlan.setId(id);
                mesPlan.setLineId(mesTask.getLineId());
                mesPlan.setLineName(mesTask.getLineName());
                mesPlanService.updateMesPlan2(mesPlan);
            }

            MesTask m = new MesTask();
            m.setId(Long.valueOf(id2));
            m.setLineId(mesTask.getLineId());
            m.setLineName(mesTask.getLineName());
            mesTaskService.updateMesTask(m);

        }


        return success();
    }


    @GetMapping("/addOrder/{id}")
    public String addOrder(@PathVariable("id") Long id, ModelMap mmap)
    {
        MesTask mesTask = mesTaskService.selectMesTaskById(id);
        mmap.put("mesTask", mesTask);
        return prefix + "/addOrder";
    }


    @PostMapping("/addOrderSave")
    @ResponseBody
    public AjaxResult addOrderSave(MesTask mesTask)
    {

        return toAjax(mesTaskService.addOrderSave(mesTask));
    }



    @Log(title = "加工任务", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @ResponseBody
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<GswTask> util = new ExcelUtil<GswTask>(GswTask.class);
        /*String msg = "";
        try{
            for (int i = 0;i < 15;i++){
                List<GswTask> list = util.importExcelGsw(file.getInputStream(),0,i);
                if (list != null && list.size() == 0){
                    continue;
                }
                String message = gswTaskService.importData(list, updateSupport, getLoginName());
                msg += message;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }*/
        //List<GswTask> list = util.importExcelGsw(file.getInputStream(),0);
        String month = file.getOriginalFilename().substring(2,3);

        Map<String,List<GswTask>> map = util.importExcelGsw(file.getInputStream(),0);
        Map<String,List<GswTask>> tempMap = new HashMap<>();
        for (Map.Entry<String, List<GswTask>> entry : map.entrySet()) {
            tempMap.put(entry.getKey(),entry.getValue());
            gswTaskService.importData2(tempMap, updateSupport, getLoginName(),month);
            tempMap.clear();
        }
        tempMap = null;
        map.clear();
        map = null;
        //String message = gswTaskService.importData2(map, updateSupport, getLoginName());
        return AjaxResult.success("导入成功");
    }




    @PostMapping("/startSaleOrder")
    @ResponseBody
    public AjaxResult startSaleOrder(String saleOrderCode,Long lineId){
        List<Map<String,Object>> list = jdbcTemplate
                .queryForList("select sale_order_status from mes_task " +
                        " where sale_order_code = '"+saleOrderCode + "' and line_id = '" + lineId + "'");
        if (list != null && list.size() > 0){
            String a = list.get(0).get("sale_order_status") + "";
            if (a.equals("1")){
                return error("该订单产线已开始");
            } else if (a.equals("2")){
                return error("该订单产线已结束");
            } else if (a.equals("3")) {
                return error("该订单产线已暂停");
            }
        }

        List<Map<String,Object>> testList = jdbcTemplate.queryForList(" select sale_order_status from mes_task " +
                " where line_id = '" + lineId + "'");
        if (testList != null && testList.size() > 0){
            for (Map<String,Object> m : testList){
                if (m.get("sale_order_status").toString().equals("1")){
                    return error("该产线在生产中");
                }
            }
        }



        String time = DateUtils.getTime();
        Object[] objects = {"订单正常",time,time,"1",saleOrderCode,lineId};
        int row = jdbcTemplate.update(" update mes_task set cancle_status = ?,start_time = ?,restart_time = ?,sale_order_status = ? where sale_order_code = ? and line_id = ? ",objects);
        if (row > 0){
            return success();
        }
        return error();
    }


    @PostMapping("/stopSaleOrder")
    @ResponseBody
    public AjaxResult stopSaleOrder(String saleOrderCode,Long lineId){
        List<Map<String,Object>> list = jdbcTemplate
                .queryForList("select sale_order_status,restart_time from mes_task " +
                        " where sale_order_code = '"+saleOrderCode + "' and line_id = '" + lineId + "'");
        String restartTime = "";
        if (list != null && list.size() > 0){
            restartTime = list.get(0).get("restart_time") + "";
            String a = list.get(0).get("sale_order_status") + "";
            if (a.equals("0")){
                return error("该订单产线未开始");
            } else if (a.equals("2")){
                return error("该订单产线已结束");
            }
        }
        if (StringUtils.isEmpty(restartTime)){
            return error("订单产线开始时间未记录");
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

            return success();
        }
        return error();

    }



    @PostMapping("/restartSaleOrder")
    @ResponseBody
    public AjaxResult restartSaleOrder(String saleOrderCode,Long lineId){
        List<Map<String,Object>> list = jdbcTemplate
                .queryForList("select sale_order_status from mes_task " +
                        " where sale_order_code = '"+saleOrderCode + "' and line_id = '" + lineId + "'");
        if (list != null && list.size() > 0){
            String a = list.get(0).get("sale_order_status") + "";
            if (a.equals("0")){
                return error("该订单产线未开始");
            } else if (a.equals("2")){
                return error("该订单产线已结束");
            }
        }

        String time = DateUtils.getTime();
        Object[] objects = {"订单正常",time,"1",saleOrderCode,lineId};
        int row = jdbcTemplate.update(" update mes_task set cancle_status = ?, restart_time = ?,sale_order_status = ? where sale_order_code = ? and line_id = ? ",objects);
        if (row > 0){
            return success();
        }
        return error();

    }



    @PostMapping("/endSaleOrder")
    @ResponseBody
    public AjaxResult endSaleOrder(String saleOrderCode,Long lineId){
        List<Map<String,Object>> list = jdbcTemplate
                .queryForList("select sale_order_status,restart_time from mes_task " +
                        " where sale_order_code = '"+saleOrderCode + "' and line_id = '" + lineId + "'");
        String restartTime = "";
        if (list != null && list.size() > 0){
            String a = list.get(0).get("sale_order_status") + "";
            restartTime = list.get(0).get("restart_time") + "";
            if (a.equals("0")){
                return error("该订单未开始");
            } else if (a.equals("2")){
                return error("该订单已结束");
            } else if (a.equals("3")){
                return error("该订单已暂停");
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

            //更新订单结束时间
            Object[] obj = {DateUtils.getTime(),saleOrderCode};
            jdbcTemplate.update("update mes_sales set complete_time = ? where sale_order_code = ? ",obj);
            return success();
        }
        return error();
    }



    @PostMapping("/handEnd")
    @ResponseBody
    public AjaxResult handEnd(String ids,String orders){
//        if (StringUtils.isNotEmpty(ids)){
//            String[] arr = ids.split(",");
//            for (String id : arr) {
//                jdbcTemplate.update("update mes_task set sale_order_status = '2' where id = '" + id +"'");
//            }
//        }
        if (StringUtils.isNotEmpty(orders)){
            String[] arr = orders.split(",");
            for (String order : arr) {
                jdbcTemplate.update("update mes_task set sale_order_status = '2' where sale_order_code = '" + order +"'");
                jdbcTemplate.update("update mes_sales set status = '3' where sale_order_code = '" + order + "'");
            }
        }
        return success();
    }


    @PostMapping("/cancle")
    @ResponseBody
    public AjaxResult cancle(String ids) {
        if (StringUtils.isNotEmpty(ids)){
            String[] arr = ids.split(",");
            for (String id : arr) {
                jdbcTemplate.update("update mes_task set cancle_status = '订单已取消' , sale_order_status = '2' where id = '" + id +"'");
            }
        }
        return success();
    }


    @GetMapping("/addcx/{id}")
    public String addcx(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("id", id);
        return prefix + "/addcx";
    }


    @PostMapping("/addcxSave")
    @ResponseBody
    public AjaxResult addcxSave(MesTask mesTask) {
        if (mesTask != null) {
            MesTask mt = mesTaskService.selectMesTaskById(mesTask.getId());
            if (mt.getLineName().equals(mesTask.getLineName())) {
                return error("请选择不同产线");
            }
            Object[] obj = {mt.getPlanOutput().subtract(mesTask.getPlanOutput()),mesTask.getId()};
            jdbcTemplate.update("update mes_task set plan_output = ? where id = ? ",obj);
            mt.setId(null);
            mt.setLineId(mesTask.getLineId());
            mt.setLineName(mesTask.getLineName());
            mt.setPlanOutput(mesTask.getPlanOutput());
            mesTaskService.insertMesTask(mt);
        }
        return success();
    }


}
