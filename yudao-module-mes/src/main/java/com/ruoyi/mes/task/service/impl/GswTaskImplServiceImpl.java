package com.ruoyi.mes.task.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.mapper.MesOrderMapper;
import com.ruoyi.mes.sales.domain.Sales;
import com.ruoyi.mes.sales.mapper.SalesMapper;
import com.ruoyi.mes.task.domain.GswTask;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.domain.TaskAttach;
import com.ruoyi.mes.task.mapper.GswTaskMapper;
import com.ruoyi.mes.task.mapper.MesTaskMapper;
import com.ruoyi.mes.task.mapper.TaskAttachMapper;
import com.ruoyi.mes.task.service.GswTaskService;
import org.apache.ibatis.cache.decorators.TransactionalCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GswTaskImplServiceImpl implements GswTaskService {

    @Autowired
    private GswTaskMapper gswTaskMapper;

    @Autowired
    private SalesMapper salesMapper;

    @Autowired
    private MesOrderMapper orderMapper;

    @Autowired
    private MesTaskMapper taskMapper;


    @Autowired
    private TaskAttachMapper taskAttachMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Override
    public List<GswTask> selectList(GswTask gswTask) {
        return gswTaskMapper.selectList(gswTask);
    }

    @Override
    public String importData(List<GswTask> list, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(list) || list.size() == 0)
        {
            return "";
        }
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        Map<String,Object> map = new HashMap<>();
        for (GswTask gswTask : list)
        {
            try
            {
                if (StringUtils.isNotEmpty(gswTask.getCraft()) && gswTask.getCraft().equals("检测封箱")
                        && !map.containsKey(gswTask.getSaleOrderCode())
                        && StringUtils.isNotEmpty(gswTask.getRealOutput())
                ){
                    map.put(gswTask.getSaleOrderCode(),gswTask.getRealOutput());
                } else if (StringUtils.isNotEmpty(gswTask.getCraft()) && gswTask.getCraft().equals("检测封箱")
                        && map.containsKey(gswTask.getSaleOrderCode())
                        && StringUtils.isNotEmpty(gswTask.getRealOutput())
                ) {
                    BigDecimal num = new BigDecimal(map.get(gswTask.getSaleOrderCode())+"");
                    num = num.add(new BigDecimal(gswTask.getRealOutput()));
                    map.put(gswTask.getSaleOrderCode(), num.toString());
                }

            }
            catch (Exception e)
            {
                String msg = "导入失败:";
                failureMsg.append(msg + e.getMessage());
                throw new ServiceException(failureMsg.toString());
            }
        }
        String res = updateTask(map);
        if (StringUtils.isNotEmpty(res)){
            //successMsg.append("销售订单号为：" + res + "数量不足，未导入");
        } else {
            StringBuilder sb = new StringBuilder();
            map.forEach((key,value)->{
                sb.append(key);
            });
            successMsg.append("导入销售订单号:" + sb + "成功");
        }
        //successMsg.insert(0, "恭喜您，数据已全部导入成功！");
        return successMsg.toString();
    }




    public String updateTask(Map<String,Object> map){
        StringBuilder sb = new StringBuilder();
        if (!map.isEmpty()){
            map.forEach((key,value)->{
                //System.out.println(key);
                //System.out.println(value);
                //Sales sales = salesMapper.selectSalesBySaleOrderCode(key);
                Sales sales = new Sales();
                sales.setSaleOrderCode(key);
                List<Sales> salesList = salesMapper.selectSalesList(sales);
                if (salesList != null && salesList.size() == 1){
                    String preNum = salesList.get(0).getPreNum();
                    MesOrder mesOrder = new MesOrder();
                    mesOrder.setSalesCodes(salesList.get(0).getSalesCode());
                    List<MesOrder> mesOrderList = orderMapper.selectMesOrderList(mesOrder);
                    if (!mesOrderList.isEmpty()){
                        String orderCode = mesOrderList.get(0).getOrderCode();
                        if (StringUtils.isNotEmpty(orderCode)){
                            MesTask task = new MesTask();
                            task.setOrderCode(orderCode);
                            List<MesTask> list = taskMapper.selectMesTaskList(task);
                            if (!list.isEmpty()){
                                if (list.get(0).getPlanOutput().compareTo(new BigDecimal(value+"")) == 1){
                                    /*sb.append(key);
                                    sb.append(",");*/
                                    task.setRealOutput(new BigDecimal(value+""));
                                    task.setStatus("1");
                                    taskMapper.updateTaskByOrderCode(task);
                                } else {
                                    if (StringUtils.isNotEmpty(preNum)){
                                        BigDecimal val = new BigDecimal(preNum).subtract(new BigDecimal(value+""));
                                        task.setLoss(val.toString());
                                    }
                                    task.setRealOutput(new BigDecimal(value+""));
                                    task.setStatus("4");
                                    taskMapper.updateTaskByOrderCode(task);

                                    Sales s = new Sales();
                                    s.setId(salesList.get(0).getId());
                                    s.setStatus("3");
                                    List<JSONObject> materialList= JSON.parseArray(salesList.get(0).getMaterialList(), JSONObject.class);
                                    if (materialList.size() > 0){
                                        for (JSONObject mm : materialList){
                                            boolean isParent = mm.getBooleanValue("isParent");
                                            if (isParent == true){
                                                mm.put("finishNum",new BigDecimal(value+""));
                                                mm.put("unfinishNum",BigDecimal.ZERO);
                                            }
                                        }
                                        s.setMaterialList(materialList.toString());
                                    }
                                    salesMapper.updateSales(s);

                                    mesOrder.setId(mesOrderList.get(0).getId());
                                    mesOrder.setStatus("50");
                                    orderMapper.updateMesOrder(mesOrder);
                                }
                            }
                        }
                    }
                } else if (salesList != null && salesList.size() > 1){
                    List<Map<String,Object>> list = jdbcTemplate
                            .queryForList("select SUM(quantity) as 'qty' from mes_sales_products where sale_order_code = '" + salesList.get(0).getSaleOrderCode() + "' GROUP BY sale_order_code");
                    List<Map<String,Object>> prelist = jdbcTemplate.queryForList("select SUM(pre_num) as 'preNum' from mes_sales where sale_order_code = '" + salesList.get(0).getSaleOrderCode() + "' group by sale_order_code");
                    if (!list.isEmpty()){
                        String qty = list.get(0).get("qty") + "";
                        BigDecimal a = new BigDecimal(value+"");
                        BigDecimal b = new BigDecimal(qty);
                        if (b.compareTo(a) == 1){
                            /*sb.append(key);
                            sb.append(",");*/
                            for (Sales sa : salesList){
                                MesOrder order = new MesOrder();
                                order.setSalesCodes(sa.getSalesCode());
                                List<MesOrder> orderList = orderMapper.selectMesOrderList(order);
                                if (!orderList.isEmpty()){
                                    String orderCode = orderList.get(0).getOrderCode();
                                    if (StringUtils.isNotEmpty(orderCode)){
                                        MesTask task = new MesTask();
                                        task.setOrderCode(orderCode);
                                        List<MesTask> taskList = taskMapper.selectMesTaskList(task);
                                        if (!taskList.isEmpty()){
                                            task.setRealOutput(a);
                                            task.setStatus("1");
                                            taskMapper.updateTaskByOrderCode(task);
                                        }
                                    }
                                }
                            }
                        } else {
                            for (Sales sa : salesList){
                                MesOrder order = new MesOrder();
                                order.setSalesCodes(sa.getSalesCode());
                                List<MesOrder> orderList = orderMapper.selectMesOrderList(order);
                                if (!orderList.isEmpty()){
                                    String orderCode = orderList.get(0).getOrderCode();
                                    if (StringUtils.isNotEmpty(orderCode)){
                                        MesTask task = new MesTask();
                                        task.setOrderCode(orderCode);
                                        List<MesTask> taskList = taskMapper.selectMesTaskList(task);
                                        if (!taskList.isEmpty()){
                                            task.setRealOutput(a);
                                            task.setStatus("4");
                                            if (!prelist.isEmpty()){
                                                BigDecimal val = new BigDecimal(prelist.get(0).get("preNum")+"").subtract(a);
                                                task.setLoss(val.toString());
                                            }
                                            taskMapper.updateTaskByOrderCode(task);

                                            Sales s = new Sales();
                                            s.setId(sa.getId());
                                            s.setStatus("3");
                                            List<JSONObject> materialList= JSON.parseArray(salesList.get(0).getMaterialList(), JSONObject.class);
                                            if (materialList.size() > 0){
                                                for (JSONObject mm : materialList){
                                                    boolean isParent = mm.getBooleanValue("isParent");
                                                    if (isParent == true){
                                                        mm.put("finishNum",a);
                                                        mm.put("unfinishNum",BigDecimal.ZERO);
                                                    }
                                                }
                                                s.setMaterialList(materialList.toString());
                                            }
                                            salesMapper.updateSales(s);

                                            order.setId(orderList.get(0).getId());
                                            order.setStatus("50");
                                            orderMapper.updateMesOrder(order);

                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
        return sb.toString();
    }




    @Override
    public String importData2(Map<String, List<GswTask>> map, Boolean isUpdateSupport, String operName,String month) {
        if (StringUtils.isNull(map) || map.size() == 0)
        {
            //throw new ServiceException("导入数据不能为空！");
            return "";
        }
        map.forEach((key,value)->{
            if (key.equals("其他")){
                Map<String, List<GswTask>> totalMap = new HashMap<>();
                map.forEach((key1,value1)->{
                    if (key1.equals("源一") || key1.equals("源二") || key1.equals("源三") || key1.equals("源四")
                        || key1.equals("南一") || key1.equals("南二") || key1.equals("南三") || key1.equals("南四")){
                        totalMap.put(key1,value1);
                    }
                });
                updateHand(value,totalMap,month);
            } else {
                updateLineName(key,value,month);
            }
        });

        return "导入成功";
    }




    public void updateHand(List<GswTask> list,Map<String, List<GswTask>> totalMap,String month){
        if (!list.isEmpty()){
            Map<String,Object> map = new HashMap<>();
            for (GswTask gswTask : list) {
                if (StringUtils.isNotEmpty(gswTask.getMachine()) && gswTask.getMachine().equals("手工上盖")
                    && StringUtils.isNotEmpty(gswTask.getSaleOrderCode()) && StringUtils.isNotEmpty(gswTask.getRealOutput())) {
                    if (!map.containsKey(gswTask.getSaleOrderCode())){
                        map.put(gswTask.getSaleOrderCode(), gswTask.getRealOutput());
                    } else {
                        BigDecimal bigDecimal = new BigDecimal(map.get(gswTask.getSaleOrderCode())+"");
                        bigDecimal = bigDecimal.add(new BigDecimal(gswTask.getRealOutput()));
                        map.put(gswTask.getSaleOrderCode(), bigDecimal);
                    }
                }
            }

            map.forEach((key,value)->{
                totalMap.forEach((key2,value2)->{
                    for (GswTask g : value2) {
                        if (g.getSaleOrderCode().equals(key)){
                            Sales sales = new Sales();
                            sales.setSaleOrderCode(key);
                            sales.setStatus("2");
                            List<Sales> salesList = salesMapper.selectSalesList(sales);
                            if (salesList != null && salesList.size() == 1){
                                String preNum = salesList.get(0).getPreNum();
                                String lineName = "";
                                if (key2.equals("源一")){
                                    lineName = "源业一线";
                                } else if (key2.equals("源二")) {
                                    lineName = "源业二线";
                                } else if (key2.equals("源三")) {
                                    lineName = "源业三线";
                                } else if (key2.equals("源四")) {
                                    lineName = "源业四线";
                                } else if (key2.equals("南一")) {
                                    lineName = "南通一线";
                                } else if (key2.equals("南二")) {
                                    lineName = "南通二线";
                                } else if (key2.equals("南三")) {
                                    lineName = "南通三线";
                                } else if (key2.equals("南四")) {
                                    lineName = "南通四线";
                                }
                                TaskAttach ta = new TaskAttach();
                                ta.setMonth(month);
                                ta.setLineName(lineName);
                                ta.setSaleOrderCode(key);
                                List<TaskAttach> talist = taskAttachMapper.selectList(ta);
                                if (talist != null && talist.size() > 0){
                                    ta.setId(talist.get(0).getId());
                                    ta.setQuantity(value+"");
                                    taskAttachMapper.update(ta);
                                } else {
                                    ta.setQuantity(value + "");
                                    taskAttachMapper.insert(ta);
                                }
                                ta.setMonth("");
                                List<TaskAttach> taskAttachList = taskAttachMapper.selectList(ta);
                                BigDecimal total5 = BigDecimal.ZERO;
                                if (taskAttachList != null && taskAttachList.size() > 0) {
                                    for (TaskAttach c : taskAttachList) {
                                        total5 = total5.add(new BigDecimal(c.getQuantity()));
                                    }
                                }
                                MesTask task = new MesTask();
                                task.setLineName(lineName);
                                task.setSaleOrderCode(salesList.get(0).getSaleOrderCode());
                                task.setStatus("1");
                                List<MesTask> taskList = taskMapper.selectMesTaskList(task);
                                if (taskList != null && taskList.size() > 0) {
                                    if (taskList.get(0).getPlanOutput().compareTo(total5) == 1){
                                        task.setRealOutput(total5);
                                        task.setStatus("1");
                                        taskMapper.updateTaskByLineAndSaleCode(task);
                                    } else {
                                        List<JSONObject> materialList= JSON.parseArray(salesList.get(0).getMaterialList(), JSONObject.class);
                                        BigDecimal total = BigDecimal.ZERO;
                                        if (materialList.size() > 0){
                                            for (JSONObject mm : materialList){
                                                boolean isParent = mm.getBooleanValue("isParent");
                                                if (isParent == true){
                                                    total = mm.getBigDecimal("salesNum");
                                                }
                                            }
                                        }
                                        task.setRealOutput(total5);
                                        task.setStatus("4");
                                        taskMapper.updateTaskByLineAndSaleCode(task);


                                        List<Map<String,Object>> tttt = jdbcTemplate
                                                .queryForList(" select status " +
                                                        " from mes_task where craft = '装箱' and sale_order_code = '" + key + "'");
                                        if (tttt != null && tttt.size() > 0) {
                                            String status = "";
                                            for (Map<String,Object> mp : tttt) {
                                                if ((mp.get("status")+"").equals("1")){
                                                    status = "1";
                                                }
                                            }

                                            if (StringUtils.isEmpty(status)){
                                                List<Map<String,Object>> mapList = jdbcTemplate
                                                        .queryForList(" select SUM(real_output) as 'realOutput',SUM(plan_output) as 'planOutput' " +
                                                                " from mes_task where craft = '装箱' and sale_order_code = '" + key + "' group by sale_order_code ");
                                                if (mapList!= null && mapList.size() > 0){
                                                    BigDecimal realOutput = new BigDecimal(mapList.get(0).get("realOutput").toString());
                                                    if (realOutput.compareTo(total) == 1 || realOutput.compareTo(total) == 0){
                                                        Sales s = new Sales();
                                                        s.setId(salesList.get(0).getId());
                                                        if (materialList.size() > 0){
                                                            for (JSONObject mm : materialList){
                                                                boolean isParent = mm.getBooleanValue("isParent");
                                                                if (isParent == true){
                                                                    mm.put("finishNum",realOutput);
                                                                    mm.put("unfinishNum",BigDecimal.ZERO);
                                                                    s.setStatus("3");
                                                                }
                                                            }
                                                            s.setMaterialList(materialList.toString());
                                                            salesMapper.updateSales(s);
                                                        }

                                                        if (StringUtils.isNotEmpty(preNum)){
                                                            List<Map<String,Object>> mapList1 = jdbcTemplate
                                                                    .queryForList("select id,real_output from mes_task " +
                                                                            " where craft = '装箱' " + " and sale_order_code = '" + key + "'");
                                                            if (!mapList1.isEmpty()){
                                                                BigDecimal num = new BigDecimal(mapList.get(0).get("realOutput")+"");
                                                                for (Map<String,Object> map1 : mapList1){
                                                                    BigDecimal bili = new BigDecimal(map1.get("real_output")+"").divide(num,2, RoundingMode.HALF_UP);
                                                                    BigDecimal val = new BigDecimal(preNum).subtract(num);
                                                                    Object[] objects = {val.multiply(bili),map1.get("id")};
                                                                    jdbcTemplate.update("update mes_task set loss = ? where id = ?",objects);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                        }


                                    }
                                }
                            }
                        }
                    }
                });
            });
        }
    }




    public void updateLineName(String lineName,List<GswTask> list,String month){
        if (lineName.equals("源一")){
            lineName = "源业一线";
            updateTask2(lineName,list,month);
        } else if (lineName.equals("源二")) {
            lineName = "源业二线";
            updateTask2(lineName,list,month);
        } else if (lineName.equals("源三")) {
            lineName = "源业三线";
            updateTask2(lineName,list,month);
        } else if (lineName.equals("源四")) {
            lineName = "源业四线";
            updateTask2(lineName,list,month);
        } else if (lineName.equals("南一")) {
            lineName = "南通一线";
            updateTask2(lineName,list,month);
        } else if (lineName.equals("南二")) {
            lineName = "南通二线";
            updateTask2(lineName,list,month);
        } else if (lineName.equals("南三")) {
            lineName = "南通三线";
            updateTask2(lineName,list,month);
        } else if (lineName.equals("南四")) {
            lineName = "南通四线";
            updateTask2(lineName,list,month);
        } else if (lineName.equals("自动线")) {
            updateTask3(list,month);
        }

    }


    public void updateTask3(List<GswTask> list,String month) {
        if (list != null && list.size() > 0) {
            Map<String,Object> map = new HashMap<>();
            for (GswTask gswTask : list){
                if (StringUtils.isNotEmpty(gswTask.getCraft()) && gswTask.getCraft().equals("检测封箱")
                        && !map.containsKey(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine())
                        && !map.containsKey(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine()+ "&invest")
                        && StringUtils.isNotEmpty(gswTask.getRealOutput())
                        && StringUtils.isNotEmpty(gswTask.getMachine())) {
                    map.put(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine(),gswTask.getRealOutput());

                    if (StringUtils.isNotEmpty(gswTask.getInvest())) {
                        map.put(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine()+"&invest",gswTask.getInvest());
                    }

                } else if (StringUtils.isNotEmpty(gswTask.getCraft()) && gswTask.getCraft().equals("检测封箱")
                        && map.containsKey(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine())
                        //&& map.containsKey(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine()+ "&invest")
                        && StringUtils.isNotEmpty(gswTask.getRealOutput())
                        && StringUtils.isNotEmpty(gswTask.getMachine())
                ) {
                    BigDecimal num = new BigDecimal(map.get(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine())+"");
                    num = num.add(new BigDecimal(gswTask.getRealOutput()));
                    map.put(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine(), num.toString());

                    String temp = map.get(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine()+"&invest")+"";
                    if (StringUtils.isNotEmpty(temp) && !temp.equals("null")){
                        BigDecimal num2 = new BigDecimal(map.get(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine()+"&invest")+"");
                        num2 = num2.add(new BigDecimal(gswTask.getInvest()));
                        map.put(gswTask.getSaleOrderCode()+"&"+gswTask.getMachine()+"&invest", num2.toString());
                    }
                }
            }

            map.forEach((key,value)->{
                String lineName = "";
                String[] arr = key.split("&");
                if (arr.length == 2) {
                    if (arr[1].equals("1")) {
                        lineName = "进口一线";
                    } else if (arr[1].equals("2")){
                        lineName = "进口二线";
                    } else if (arr[1].equals("3")){
                        lineName = "进口三线";
                    }
                    TaskAttach ta = new TaskAttach();
                    ta.setMonth(month);
                    ta.setLineName(lineName);
                    ta.setSaleOrderCode(arr[0]);
                    List<TaskAttach> talist = taskAttachMapper.selectList(ta);
                    if (talist != null && talist.size() > 0){
                        ta.setId(talist.get(0).getId());
                        ta.setQuantity(value+"");
                        taskAttachMapper.update(ta);
                    } else {
                        ta.setQuantity(value + "");
                        taskAttachMapper.insert(ta);
                    }
                    ta.setMonth("");
                    List<TaskAttach> taskAttachList = taskAttachMapper.selectList(ta);
                    BigDecimal total5 = BigDecimal.ZERO;
                    if (taskAttachList != null && taskAttachList.size() > 0) {
                        for (TaskAttach c : taskAttachList) {
                            total5 = total5.add(new BigDecimal(c.getQuantity()));
                        }
                    }
                    MesTask task = new MesTask();
                    task.setLineName(lineName);
                    task.setSaleOrderCode(arr[0]);
                    task.setStatus("1");
                    List<MesTask> taskList = taskMapper.selectMesTaskList(task);
                    if (taskList != null && taskList.size() > 0) {
                        if (taskList.get(0).getPlanOutput().compareTo(total5) == 1){
                            task.setRealOutput(total5);
                            task.setStatus("1");
                            taskMapper.updateTaskByLineAndSaleCode(task);
                        } else {
                            task.setRealOutput(total5);
                            task.setStatus("4");
                            taskMapper.updateTaskByLineAndSaleCode(task);
                            String invest = map.get(key+"&invest") + "";
                            if (StringUtils.isNotEmpty(invest) && !invest.equals("null")) {
                                Object[] objects = {invest,new BigDecimal(invest).subtract(new BigDecimal(value+"")),lineName,arr[0]};
                                jdbcTemplate.update("update mes_task set invest = ?,loss_re = ? where line_name = ? and sale_order_code = ? ",objects);
                            }
                            Sales sales = new Sales();
                            sales.setSaleOrderCode(arr[0]);
                            sales.setStatus("2");
                            List<Sales> salesList = salesMapper.selectSalesList(sales);
                            if (salesList != null && salesList.size() == 1){
                                List<JSONObject> materialList= JSON.parseArray(salesList.get(0).getMaterialList(), JSONObject.class);
                                BigDecimal total = BigDecimal.ZERO;
                                if (materialList.size() > 0){
                                    for (JSONObject mm : materialList){
                                        boolean isParent = mm.getBooleanValue("isParent");
                                        if (isParent == true){
                                            total = mm.getBigDecimal("salesNum");
                                        }
                                    }
                                }


                                List<Map<String,Object>> tttt = jdbcTemplate
                                        .queryForList(" select status " +
                                                " from mes_task where craft = '装箱' and sale_order_code = '" + arr[0] + "'");
                                if (tttt != null && tttt.size() > 0) {
                                    String status = "";
                                    for (Map<String,Object> mp : tttt) {
                                        if ((mp.get("status")+"").equals("1")){
                                            status = "1";
                                        }
                                    }

                                    if (StringUtils.isEmpty(status)){
                                        List<Map<String,Object>> mapList = jdbcTemplate
                                                .queryForList(" select SUM(real_output) as 'realOutput',SUM(plan_output) as 'planOutput' " +
                                                        " from mes_task where craft = '装箱' and sale_order_code = '" + arr[0] + "' group by sale_order_code ");
                                        if (mapList != null && mapList.size() > 0){
                                            BigDecimal realOutput = new BigDecimal(mapList.get(0).get("realOutput").toString());
                                            if (realOutput.compareTo(total) == 1 || realOutput.compareTo(total) == 0){
                                                Sales s = new Sales();
                                                s.setId(salesList.get(0).getId());
                                                if (materialList.size() > 0){
                                                    for (JSONObject mm : materialList){
                                                        boolean isParent = mm.getBooleanValue("isParent");
                                                        if (isParent == true){
                                                            mm.put("finishNum",realOutput);
                                                            mm.put("unfinishNum",BigDecimal.ZERO);
                                                            s.setStatus("3");
                                                        }
                                                    }
                                                    s.setMaterialList(materialList.toString());
                                                    salesMapper.updateSales(s);
                                                }
                                                String preNum = salesList.get(0).getPreNum();
                                                if (StringUtils.isNotEmpty(preNum)){
                                                    List<Map<String,Object>> mapList1 = jdbcTemplate
                                                            .queryForList("select id,real_output from mes_task " +
                                                                    " where craft = '装箱' " + " and sale_order_code = '" + arr[0] + "'");
                                                    if (!mapList1.isEmpty()){
                                                        BigDecimal num = new BigDecimal(mapList.get(0).get("realOutput")+"");
                                                        for (Map<String,Object> map1 : mapList1){
                                                            BigDecimal bili = new BigDecimal(map1.get("real_output")+"").divide(num,2, RoundingMode.HALF_UP);
                                                            BigDecimal val = new BigDecimal(preNum).subtract(num);
                                                            Object[] object = {val.multiply(bili),map1.get("id")};
                                                            jdbcTemplate.update("update mes_task set loss = ? where id = ?",object);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }


                            }
                        }
                    }
                }
            });
        }
    }


    public void updateTask2 (String lineName,List<GswTask> list,String month){
        if (list != null && list.size() > 0 && StringUtils.isNotEmpty(lineName)) {
            Map<String,Object> map = new HashMap<>();
            for (GswTask gswTask : list){
                if (StringUtils.isNotEmpty(gswTask.getCraft()) && gswTask.getCraft().equals("检测封箱")
                        && !map.containsKey(gswTask.getSaleOrderCode())
                        && !map.containsKey(gswTask.getSaleOrderCode()+ "@invest")
                        && StringUtils.isNotEmpty(gswTask.getRealOutput())
                ){
                    map.put(gswTask.getSaleOrderCode(),gswTask.getRealOutput());
                    map.put(gswTask.getSaleOrderCode()+ "@invest",gswTask.getInvest());
                } else if (StringUtils.isNotEmpty(gswTask.getCraft()) && gswTask.getCraft().equals("检测封箱")
                        && map.containsKey(gswTask.getSaleOrderCode())
                        && map.containsKey(gswTask.getSaleOrderCode()+ "@invest")
                        && StringUtils.isNotEmpty(gswTask.getRealOutput())
                ) {
                    if (StringUtils.isEmpty(map.get(gswTask.getSaleOrderCode())+"")){
                        System.out.println(gswTask.getSaleOrderCode());
                    }
                    BigDecimal num = new BigDecimal(map.get(gswTask.getSaleOrderCode())+"");
                    num = num.add(new BigDecimal(gswTask.getRealOutput()));
                    map.put(gswTask.getSaleOrderCode(), num.toString());

                    if (StringUtils.isEmpty(map.get(gswTask.getSaleOrderCode()+"@invest")+"")){
                        System.out.println(gswTask.getSaleOrderCode()+"@invest");
                    }
                    String temp = map.get(gswTask.getSaleOrderCode()+"@invest")+"";
                    if (StringUtils.isNotEmpty(temp) && !temp.equals("null")){
                        BigDecimal num2 = new BigDecimal(map.get(gswTask.getSaleOrderCode()+"@invest")+"");
                        num2 = num2.add(new BigDecimal(gswTask.getInvest()));
                        map.put(gswTask.getSaleOrderCode()+"@invest", num2.toString());
                    }
                }
            }
            map.forEach((key,value)->{
                Sales sales = new Sales();
                sales.setSaleOrderCode(key);
                sales.setStatus("2");
                List<Sales> salesList = salesMapper.selectSalesList(sales);
                if (salesList != null && salesList.size() == 1){
                    String invest = map.get(key + "@invest")+"";
                    String preNum = salesList.get(0).getPreNum();
                    TaskAttach ta = new TaskAttach();
                    ta.setMonth(month);
                    ta.setLineName(lineName);
                    ta.setSaleOrderCode(key);
                    List<TaskAttach> talist = taskAttachMapper.selectList(ta);
                    if (talist != null && talist.size() > 0){
                        ta.setId(talist.get(0).getId());
                        ta.setQuantity(value+"");
                        taskAttachMapper.update(ta);
                    } else {
                        ta.setQuantity(value + "");
                        taskAttachMapper.insert(ta);
                    }
                    ta.setMonth("");
                    List<TaskAttach> taskAttachList = taskAttachMapper.selectList(ta);
                    BigDecimal total5 = BigDecimal.ZERO;
                    if (taskAttachList != null && taskAttachList.size() > 0) {
                        for (TaskAttach c : taskAttachList) {
                            total5 = total5.add(new BigDecimal(c.getQuantity()));
                        }
                    }
                    MesTask task = new MesTask();
                    task.setLineName(lineName);
                    task.setSaleOrderCode(key);
                    task.setStatus("1");
                    List<MesTask> taskList = taskMapper.selectMesTaskList(task);
                    if (taskList != null && taskList.size() > 0) {
                        if (taskList.get(0).getPlanOutput().compareTo(total5) == 1){
                            task.setRealOutput(total5);
                            task.setStatus("1");
                            taskMapper.updateTaskByLineAndSaleCode(task);
                        } else {
                            List<JSONObject> objList = JSON.parseArray(salesList.get(0).getMaterialList(),JSONObject.class);
                            BigDecimal total = BigDecimal.ZERO;
                            if (objList.size() > 0) {
                                for (JSONObject obj : objList) {
                                    boolean isParent = obj.getBooleanValue("isParent");
                                    if (isParent) {
                                        total = obj.getBigDecimal("salesNum");
                                    }
                                }
                            }
                            task.setRealOutput(total5);
                            task.setStatus("4");
                            taskMapper.updateTaskByLineAndSaleCode(task);
                            if (StringUtils.isNotEmpty(invest)) {
                                List<Map<String,Object>> mapList1 = jdbcTemplate.queryForList("select id,real_output from mes_task where craft = '装箱' " +
                                        " and line_name = '" + lineName + "' and sale_order_code = '" + key + "'");
                                if (mapList1 != null && mapList1.size() > 0) {
                                    for (Map<String,Object> map1 : mapList1) {
                                        if (StringUtils.isNotEmpty(invest) && !invest.equals("null")) {
                                            Object[] objects = {invest,new BigDecimal(invest).subtract(new BigDecimal(map1.get("real_output")+"")),map1.get("id")};
                                            jdbcTemplate.update("update mes_task set invest = ?,loss_re = ? where id = ?",objects);
                                        }
                                    }
                                }
                            }

                            List<Map<String,Object>> tttt = jdbcTemplate
                                    .queryForList(" select status " +
                                            " from mes_task where craft = '装箱' and sale_order_code = '" + key + "'");
                            if (tttt != null && tttt.size() > 0) {
                                String status = "";
                                for (Map<String,Object> mp : tttt) {
                                    if ((mp.get("status")+"").equals("1")){
                                        status = "1";
                                    }
                                }
                                if (StringUtils.isEmpty(status)){

                                    List<Map<String,Object>> mapList2 = jdbcTemplate
                                            .queryForList(" select SUM(real_output) as 'realOutput',SUM(plan_output) as 'planOutput' " +
                                                    " from mes_task where craft = '装箱' and sale_order_code = '" + key + "' group by sale_order_code ");
                                    if (mapList2 != null && mapList2.size() > 0){
                                        BigDecimal realOutput = new BigDecimal(mapList2.get(0).get("realOutput").toString());
                                        if (realOutput.compareTo(total) == 1 || realOutput.compareTo(total) == 0){
                                            Sales s = new Sales();
                                            s.setId(salesList.get(0).getId());
                                            if (objList.size() > 0){
                                                for (JSONObject mm : objList){
                                                    boolean isParent = mm.getBooleanValue("isParent");
                                                    if (isParent == true){
                                                        mm.put("finishNum",realOutput);
                                                        mm.put("unfinishNum",BigDecimal.ZERO);
                                                        s.setStatus("3");
                                                    }
                                                }
                                                s.setMaterialList(objList.toString());
                                                salesMapper.updateSales(s);
                                            }
                                            if (StringUtils.isNotEmpty(preNum)){
                                                List<Map<String,Object>> mapList1 = jdbcTemplate
                                                        .queryForList("select id,real_output from mes_task " +
                                                                " where craft = '装箱' " + " and sale_order_code = '" + key + "'");
                                                if (mapList1 != null && mapList1.size() > 0){
                                                    BigDecimal num = new BigDecimal(mapList2.get(0).get("realOutput")+"");
                                                    for (Map<String,Object> map1 : mapList1){
                                                        BigDecimal bili = new BigDecimal(map1.get("real_output")+"").divide(num,2, RoundingMode.HALF_UP);
                                                        BigDecimal val = new BigDecimal(preNum).subtract(num);
                                                        Object[] objects = {val.multiply(bili),map1.get("id")};
                                                        jdbcTemplate.update("update mes_task set loss = ? where id = ?",objects);
                                                    }
                                                }
                                            }
                                        }
                                    }


                                }
                            }



                        }
                    }
                }
            });
        }
    }




    @Override
    public int countLoss(List<Map<String, Object>> mapList,String restartTime,
                         String time,String saleOrderCode) {
        String lineName = mapList.get(0).get("equ_location").toString();
        String lineId = mapList.get(0).get("equ_location_code").toString();
        if (lineName.equals("源业一线")) {
            List<Map<String, Object>> start1 = selectS("A002",restartTime);
            List<Map<String, Object>> end1 = selectE("A002",time);
            List<Map<String, Object>> start2 = selectS("A001",restartTime);
            List<Map<String, Object>> end2 = selectE("A001",time);
            if (!start1.isEmpty() && !end1.isEmpty() && !start2.isEmpty() && !end2.isEmpty()) {
                insert1(start1,end1,start2,end2,saleOrderCode,time,lineId,lineName);
            }

        } else if (lineName.equals("源业二线")) {
            List<Map<String, Object>> start3 = selectS("A004",restartTime);
            List<Map<String, Object>> end3 = selectE("A004",time);
            List<Map<String, Object>> start4 = selectS("A003",restartTime);
            List<Map<String, Object>> end4 = selectE("A003",time);
            if (!start3.isEmpty() && !end3.isEmpty() && !start4.isEmpty() && !end4.isEmpty()) {
                insert1(start3,end3,start4,end4,saleOrderCode,time,lineId,lineName);
            }

        } else if (lineName.equals("源业三线")) {
            List<Map<String, Object>> start5 = selectS("A006",restartTime);
            List<Map<String, Object>> end5 = selectE("A006",time);
            List<Map<String, Object>> start6 = selectS("A005",restartTime);
            List<Map<String, Object>> end6 = selectE("A005",time);
            if (!start5.isEmpty() && !end5.isEmpty() && !start6.isEmpty() && !end6.isEmpty()) {
                insert1(start5,end5,start6,end6,saleOrderCode,time,lineId,lineName);
            }

        } else if (lineName.equals("源业四线")) {
            List<Map<String, Object>> start7 = selectS("A008",restartTime);
            List<Map<String, Object>> end7 = selectE("A008",time);
            List<Map<String, Object>> start8 = selectS("A007",restartTime);
            List<Map<String, Object>> end8 = selectE("A007",time);
            if (!start7.isEmpty() && !end7.isEmpty() && !start8.isEmpty() && !end8.isEmpty()) {
                insert1(start7,end7,start8,end8,saleOrderCode,time,lineId,lineName);
            }

        } else if (lineName.equals("南通一线")) {
            List<Map<String, Object>> start12 = selectS("A012",restartTime);
            List<Map<String, Object>> end12 = selectE("A012",time);
            List<Map<String, Object>> start13 = selectS("A013",restartTime);
            List<Map<String, Object>> end13 = selectE("A013",time);
            List<Map<String, Object>> start15 = selectS("A015",restartTime);
            List<Map<String, Object>> end15 = selectE("A015",time);
            List<Map<String, Object>> start14 = selectS("A014",restartTime);
            List<Map<String, Object>> end14 = selectE("A014",time);
            List<Map<String, Object>> start16 = selectS("A016",restartTime);
            List<Map<String, Object>> end16 = selectE("A016",time);
            if (!start12.isEmpty() && !end12.isEmpty() && !start13.isEmpty() && !end13.isEmpty()
                    && !start15.isEmpty() && !end15.isEmpty()&& !start14.isEmpty() && !end14.isEmpty()
                    && !start16.isEmpty() && !end16.isEmpty()) {
                BigDecimal productNum1 = new BigDecimal(end12.get(0).get("field_value").toString())
                        .subtract(new BigDecimal(start12.get(0).get("field_value").toString()));
                BigDecimal productNum2 = new BigDecimal(end13.get(0).get("field_value").toString())
                        .add(new BigDecimal(end15.get(0).get("field_value").toString()))
                        .subtract(new BigDecimal(start13.get(0).get("field_value").toString()))
                        .subtract(new BigDecimal(start15.get(0).get("field_value").toString()));
                BigDecimal productNum3 = new BigDecimal(end14.get(0).get("field_value").toString())
                        .add(new BigDecimal(end16.get(0).get("field_value").toString()))
                        .subtract(new BigDecimal(start14.get(0).get("field_value").toString()))
                        .subtract(new BigDecimal(start16.get(0).get("field_value").toString()));
                BigDecimal gxsh1 = productNum1.subtract(productNum2);
                BigDecimal gxsh2 = productNum2.subtract(productNum3);
                Object[] objects = {saleOrderCode,lineId,lineName,time,productNum1,productNum2,productNum3,gxsh1,gxsh2};
                jdbcTemplate.update("insert into mes_task_record " +
                        " (sale_order_code,line_id,line_name,stop_time,product_num1,product_num2,product_num3,loss1,loss2) " +
                        " values (?,?,?,?,?,?,?,?,?)",objects);
            }
        } else if (lineName.equals("南通二线")) {
            List<Map<String, Object>> start9 = selectS("A009",restartTime);
            List<Map<String, Object>> end9 = selectE("A009",time);
            List<Map<String, Object>> start10 = selectS("A010",restartTime);
            List<Map<String, Object>> end10 = selectE("A010",time);
            List<Map<String, Object>> start11 = selectS("A011",restartTime);
            List<Map<String, Object>> end11 = selectE("A011",time);
            if (!start9.isEmpty() && !end9.isEmpty() && !start10.isEmpty() && !end10.isEmpty()
                    && !start11.isEmpty() && !end11.isEmpty()) {
                insert2(start9,end9,start10,end10,start11,end11,saleOrderCode,time,lineId,lineName);
            }
        } else if (lineName.equals("南通三线")) {
            List<Map<String, Object>> start20 = selectS("A020",restartTime);
            List<Map<String, Object>> end20 = selectE("A020",time);
            List<Map<String, Object>> start21 = selectS("A021",restartTime);
            List<Map<String, Object>> end21 = selectE("A021",time);
            List<Map<String, Object>> start22 = selectS("A022",restartTime);
            List<Map<String, Object>> end22 = selectE("A022",time);
            if (!start20.isEmpty() && !end20.isEmpty() && !start21.isEmpty() && !end21.isEmpty()
                    && !start22.isEmpty() && !end22.isEmpty()) {
                insert2(start20,end20,start21,end21,start22,end22,saleOrderCode,time,lineId,lineName);
            }
        } else if (lineName.equals("南通四线")) {
            List<Map<String, Object>> start19 = selectS("A019",restartTime);
            List<Map<String, Object>> end19 = selectE("A019",time);
            List<Map<String, Object>> start18 = selectS("A018",restartTime);
            List<Map<String, Object>> end18 = selectE("A018",time);
            List<Map<String, Object>> start17 = selectS("A017",restartTime);
            List<Map<String, Object>> end17 = selectE("A017",time);
            if (!start19.isEmpty() && !end19.isEmpty() && !start18.isEmpty() && !end18.isEmpty()
                    && !start17.isEmpty() && !end17.isEmpty()) {
                insert2(start19,end19,start18,end18,start17,end17,saleOrderCode,time,lineId,lineName);
            }
        }/* else if (lineName.equals("进口一线")) {
            List<Map<String, Object>> start24 = selectS("A024",restartTime);
            List<Map<String, Object>> end24 = selectE("A024",time);
            List<Map<String, Object>> start23 = selectS("A023",restartTime);
            List<Map<String, Object>> end23 = selectE("A023",time);
            insert1(start24,end24,start23,end23,saleOrderCode,time,lineId,lineName);
        } else if (lineName.equals("进口二线")) {
            List<Map<String, Object>> start28 = selectS("A028",restartTime);
            List<Map<String, Object>> end28 = selectE("A028",time);
            List<Map<String, Object>> start27 = selectS("A027",restartTime);
            List<Map<String, Object>> end27 = selectE("A027",time);
            insert1(start28,end28,start27,end27,saleOrderCode,time,lineId,lineName);
        } else if (lineName.equals("进口三线")) {
            List<Map<String, Object>> start26 = selectS("A026",restartTime);
            List<Map<String, Object>> end26 = selectE("A026",time);
            List<Map<String, Object>> start25 = selectS("A025",restartTime);
            List<Map<String, Object>> end25 = selectE("A025",time);
            insert1(start26,end26,start25,end25,saleOrderCode,time,lineId,lineName);
        }*/

        return 1;
    }


    public List<Map<String,Object>> selectS(String equCode,String stime) {
        List<Map<String, Object>> list = jdbcTemplate
                .queryForList(" select field_value from mes_collect_other where mes_code = '" +equCode+ "'" +
                        " and field_id = 'produceNum' and update_time > '"+stime+"' " +
                        " order by update_time asc limit 1 ");
        return list;
    }

    public List<Map<String,Object>> selectE(String equCode,String etime) {
        List<Map<String, Object>> list = jdbcTemplate
                .queryForList(" select field_value from mes_collect_other where mes_code = '" +equCode+ "'" +
                        " and field_id = 'produceNum' and update_time < '"+etime+"' " +
                        " order by update_time desc limit 1 ");
        return list;
    }

    public void insert1(List<Map<String, Object>> start1,List<Map<String, Object>> end1,
                        List<Map<String, Object>> start2,List<Map<String, Object>> end2,
                        String saleOrderCode, String time,String lineId,String lineName) {
        BigDecimal productNum1 = new BigDecimal(end1.get(0).get("field_value").toString())
                .subtract(new BigDecimal(start1.get(0).get("field_value").toString()));
        BigDecimal productNum2 = new BigDecimal(end2.get(0).get("field_value").toString())
                .subtract(new BigDecimal(start2.get(0).get("field_value").toString()));
        BigDecimal gxsh1 = productNum1.subtract(productNum2);
        Object[] objects = {saleOrderCode,lineId,lineName,time,productNum1,productNum2,gxsh1};
        jdbcTemplate.update("insert into mes_task_record " +
                " (sale_order_code,line_id,line_name,stop_time,product_num1,product_num3,loss1) " +
                " values (?,?,?,?,?,?,?)",objects);
    }

    public void insert2(List<Map<String, Object>> start1,List<Map<String, Object>> end1,
                        List<Map<String, Object>> start2,List<Map<String, Object>> end2,
                        List<Map<String, Object>> start3,List<Map<String, Object>> end3,
                        String saleOrderCode, String time,String lineId,String lineName){
        BigDecimal productNum1 = new BigDecimal(end1.get(0).get("field_value").toString())
                .subtract(new BigDecimal(start1.get(0).get("field_value").toString()));
        BigDecimal productNum2 = new BigDecimal(end2.get(0).get("field_value").toString())
                .subtract(new BigDecimal(start2.get(0).get("field_value").toString()));
        BigDecimal productNum3 = new BigDecimal(end3.get(0).get("field_value").toString())
                .subtract(new BigDecimal(start3.get(0).get("field_value").toString()));
        BigDecimal gxsh1 = productNum1.subtract(productNum2);
        BigDecimal gxsh2 = productNum2.subtract(productNum3);
        Object[] objects = {saleOrderCode,lineId,lineName,time,productNum1,productNum2,productNum3,gxsh1,gxsh2};
        jdbcTemplate.update("insert into mes_task_record " +
                " (sale_order_code,line_id,line_name,stop_time,product_num1,product_num2,product_num3,loss1,loss2) " +
                " values (?,?,?,?,?,?,?,?,?)",objects);
    }


}
