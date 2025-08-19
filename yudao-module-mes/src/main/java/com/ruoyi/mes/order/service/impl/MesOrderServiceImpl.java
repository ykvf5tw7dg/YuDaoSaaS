package com.ruoyi.mes.order.service.impl;

import java.math.BigDecimal;
import java.util.*;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.banzu.domain.MesBanzu;
import com.ruoyi.mes.banzu.service.IMesBanzuService;
import com.ruoyi.mes.craft.domain.Craft;
import com.ruoyi.mes.craft.service.ICraftService;
import com.ruoyi.mes.group.domain.Group;
import com.ruoyi.mes.group.service.IGroupService;
import com.ruoyi.mes.material.domain.Material;
import com.ruoyi.mes.material.service.IMaterialService;
import com.ruoyi.mes.orderjob.domain.MesOrderJob;
import com.ruoyi.mes.orderjob.mapper.MesOrderJobMapper;
import com.ruoyi.mes.plan.domain.MesPlan;
import com.ruoyi.mes.process.domain.MesProcess;
import com.ruoyi.mes.process.mapper.MesProcessMapper;
import com.ruoyi.mes.process.service.IMesProcessService;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.mapper.MesTaskMapper;

import com.ruoyi.mes.task.service.IMesTaskService;
import com.ruoyi.mes.task.service.impl.MesTaskServiceImpl;
import com.ruoyi.mes.wms.domain.MesStock;
import com.ruoyi.mes.wms.domain.MesStockOut;
import com.ruoyi.mes.wms.domain.MesWarehouse;
import com.ruoyi.mes.wms.service.IMesStockInService;
import com.ruoyi.mes.wms.service.IMesStockOutService;
import com.ruoyi.mes.wms.service.IMesStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.order.mapper.MesOrderMapper;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.service.IMesOrderService;
import com.ruoyi.common.core.text.Convert;

/**
 * 工单管理Service业务层处理
 * 
 * @author robin
 * @date 2022-03-20
 */
@Service
public class MesOrderServiceImpl implements IMesOrderService 
{
    @Autowired
    private MesOrderMapper mesOrderMapper;
    @Autowired
    private IMesTaskService iMesTaskService;
    @Autowired
    private ICraftService craftService;
    @Autowired
    private IMesProcessService iMesProcessService;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private IMesBanzuService mesBanzuService;
    @Autowired
    private IGroupService groupService;


    /**
     * 查询工单管理
     * 
     * @param id 工单管理主键
     * @return 工单管理
     */
    @Override
    public MesOrder selectMesOrderById(Long id)
    {
        return mesOrderMapper.selectMesOrderById(id);
    }

    /**
     * 查询工单管理列表
     * 
     * @param mesOrder 工单管理
     * @return 工单管理
     */
    @Override
    public List<MesOrder> selectMesOrderList(MesOrder mesOrder)
    {
        return mesOrderMapper.selectMesOrderList(mesOrder);
    }

    /**
     * 新增工单管理
     * 
     * @param mesOrder 工单管理
     * @return 结果
     */
    @Override
    public int insertMesOrder(MesOrder mesOrder)
    {
        mesOrder.setCreateTime(DateUtils.getNowDate());
        return mesOrderMapper.insertMesOrder(mesOrder);
    }

    /**
     * 修改工单管理
     * 
     * @param mesOrder 工单管理
     * @return 结果
     */
    @Override
    public int updateMesOrder(MesOrder mesOrder)
    {
        //等于已下达，自动生成加工任务
        if("30".equals(mesOrder.getStatus())){
            MesTask mesTask = new MesTask();
            mesTask.setOrderCode(mesOrder.getOrderCode());
            List<MesTask> mesTaskList = iMesTaskService.selectMesTaskList(mesTask);
            if (mesTaskList.size() == 0) {
                /*
                MesOrderJob mesOrderJob = new MesOrderJob();
                mesOrderJob.setOrderCode(mesOrder.getOrderCode());
                List<MesOrderJob> orderJobList=mesOrderJobMapper.selectMesOrderJobList(mesOrderJob);
                if(orderJobList.size()>0) {
                    for (MesOrderJob orderJob : orderJobList) {
                        mesTask = new MesTask();
                        mesTask.setOrderCode(mesOrder.getOrderCode());
                        mesTask.setCustomer(mesOrder.getCustomer());
                        mesTask.setMaterial(mesOrder.getMaterial());
                        mesTask.setCraft(orderJob.getCraft());
                        mesTask.setCraftCode(orderJob.getCraftCode());
                        mesTask.setPlanOutput(Long.valueOf(orderJob.getPlanOutput()));
                        mesTask.setRealOutput(0L);
                        mesTask.setCreateTime(new Date());
                        mesTask.setCreateBy(ShiroUtils.getUserId().toString());
                        mesTask.setStatus("0");
                        mesTaskMapper.insertMesTask(mesTask);
                    }
                }
                 */
            }else{
                for (MesTask task : mesTaskList) {
                    task.setStatus("1");
                    iMesTaskService.updateMesTask(task);
                }
            }

            /*
            //状态为已下达时，锁定库存量
            //String sDate=DateUtil.format(new Date(), "yyMMdd-HHmmss-SSS");
            //sDate=sDate.substring(0,sDate.length()-1);
            MesStockOut mesStockOut=new MesStockOut();
            //mesStockOut.setStockOutNo(sDate);
            mesStockOut.setStockOutStatus("4");
            mesStockOut.setStockOutType("10");
            mesStockOut.setOutDate(new Date());

            MesStock mesStock = mesStockService.selectMesStockByMaterialId(Long.valueOf(mesOrder.getMaterialCode()));
            if(mesStock==null) {
                mesStockOut.setMaterialList("[]");
            }else{
                JSONArray jsonArray=new JSONArray();
                Map<String, Object> map = new HashMap<>();
                map.put("boxNum",mesStock.getStockCurrent());
                mesStock.setParams(map);
                jsonArray.add(mesStock);
                MesWarehouse mesWarehouse=new MesWarehouse();
                mesWarehouse.setId(mesStock.getWhseId());
                mesStockOut.setWarehouse(mesWarehouse);
                mesStockOut.setMaterialList(jsonArray.toJSONString());
            }
            //生成订单ID
            mesStockOut.setItem1(mesOrder.getId().toString());
            //销售订单ID
            mesStockOut.setItem2(mesOrder.getSalesCodes());
            mesStockOutService.insertMesStockOut(mesStockOut);
            */
        }
        mesOrder.setUpdateTime(DateUtils.getNowDate());
        return mesOrderMapper.updateMesOrder(mesOrder);
    }

    /**
     * 批量删除工单管理
     * 
     * @param ids 需要删除的工单管理主键
     * @return 结果
     */
    @Override
    public int deleteMesOrderByIds(String ids)
    {
        return mesOrderMapper.deleteMesOrderByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除工单管理信息
     * 
     * @param id 工单管理主键
     * @return 结果
     */
    @Override
    public int deleteMesOrderById(Long id)
    {
        return mesOrderMapper.deleteMesOrderById(id);
    }


    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    @Override
    public String importData(List<MesOrder> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (MesOrder user : userList)
        {
            try
            {
                if (StringUtils.isNotEmpty(user.getMaterial())) {
                    List<Map<String, Object>> mapList = jdbcTemplate.queryForList("select id from mes_equipment where equ_name='" + user.getMaterial() + "'");
                    if(mapList.size()>0){
                        user.setMaterialCode(mapList.get(0).get("id").toString());
                    }
                }
                if (StringUtils.isNotEmpty(user.getCustomer())) {
                    List<Map<String, Object>> mapList = jdbcTemplate.queryForList("select id from mes_customer where short_name='" + user.getCustomer() + "'");
                    if(mapList.size()>0){
                        user.setCustomerCode(mapList.get(0).get("id").toString());
                    }
                }
                if (StringUtils.isNotEmpty(user.getAuditor())) {
                    List<Map<String, Object>> mapList = jdbcTemplate.queryForList("select login_name from sys_user where user_name='" + user.getAuditor() + "'");
                    if(mapList.size()>0){
                        user.setAuditorCode(mapList.get(0).get("login_name").toString());
                    }
                }
                user.setCreateBy(operName);
                user.setStatus("10");
                this.insertMesOrder(user);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据 " + user.getOrderCode() + " 导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据 " + user.getOrderCode() + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }
    @Override
    public int batchUpdate(String materialList){
        int success=0;
        if(StringUtils.isNotEmpty(materialList)){
            try {
                String userName= ShiroUtils.getLoginName();
                Date date=DateUtils.getNowDate();
                List<MesOrder> orderList = JSON.parseArray(materialList, MesOrder.class);
                if(orderList.size()>0) {
                    for (MesOrder order : orderList) {
                        MesOrder oldOrder = mesOrderMapper.selectMesOrderByOne(order);
                        String status="10";
                        if (oldOrder == null) {
                            order.setCreateTime(date);
                            order.setCreateBy(userName);
                            order.setStatus("10");
                            mesOrderMapper.insertMesOrder(order);
                            //根据工艺流程创建工序
                        } else {
                            status=oldOrder.getStatus();
                            order.setId(oldOrder.getId());
                            order.setUpdateTime(date);
                            order.setUpdateBy(userName);
                            mesOrderMapper.updateMesOrder(order);
                            //根据工艺流程更新工序
                        }
                        if("10".equals(status)) {
                            MesTask mesTask=new MesTask();
                            mesTask.setOrderCode(order.getOrderCode());
                            List<MesTask> mesTaskList = iMesTaskService.selectMesTaskList(mesTask);

                            for (MesTask task : mesTaskList) {
                                iMesTaskService.deleteMesTaskById(task.getId());
                            }

                            MesProcess mesProcess=new MesProcess();
                            mesProcess.setProcessCode(order.getProcessCode());
                            List<MesProcess> mesProcessList = iMesProcessService.selectMesProcessList(mesProcess);
                            if(mesProcessList.size()>0){
                                mesProcess=mesProcessList.get(0);
                                //获取工艺流程中得工序清单，并为生产订单创建工序任务
                                if(!"".equals(mesProcess.getCraftList())) {
                                    if(StringUtils.startsWith(mesProcess.getCraftList(),"[")&&StringUtils.endsWith(mesProcess.getCraftList(),"]")) {
                                        List<Craft> mesCraftList = JSON.parseArray(mesProcess.getCraftList(), Craft.class);
                                        for (Craft craft : mesCraftList) {
                                            MesTask mesTask1 = new MesTask();
                                            mesTask1.setSaleOrderCode(order.getSaleOrderCode());
                                            List<MesTask> taskList = iMesTaskService.selectMesTaskList(mesTask1);
                                            if (taskList != null && taskList.size() > 0){
                                                mesTask1.setRealOutput(taskList.get(0).getRealOutput());
                                            } else {
                                                mesTask1.setRealOutput(BigDecimal.ZERO);
                                            }
                                            mesTask1.setOrderCode(order.getOrderCode());
                                            mesTask1.setCraft(craft.getCraft());
                                            mesTask1.setCraftCode(craft.getCraftId());
                                            mesTask1.setPlanOutput(order.getPlanOutput());
                                            if(StringUtils.isNotEmpty(craft.getWorkhour())) {
                                                mesTask1.setWorkTime(Integer.parseInt(craft.getWorkhour()));
                                            }else{
                                                mesTask1.setWorkTime(1);
                                            }
                                            mesTask1.setCustomer(order.getCustomer());
                                            mesTask1.setMaterial(order.getMaterial());
                                            //mesTask1.setRealOutput(BigDecimal.ZERO);
                                            mesTask1.setPost(craft.getPost());
                                            mesTask1.setPostCode(craft.getPostCode());

                                            mesTask1.setPlanStartdate(order.getPlanStartdate());
                                            mesTask1.setPlanEnddate(order.getPlanEnddate());
                                            mesTask1.setCreateTime(new Date());
                                            mesTask1.setStatus("0");
                                            mesTask1.setAuditor(order.getAuditor());
                                            mesTask1.setAuditorCode(order.getAuditorCode());
                                            mesTask1.setEquNameCode(craft.getEquNameCode());
                                            mesTask1.setEquName(craft.getEquName());

                                            //班组班次
                                            List<MesBanzu> banzuList = mesBanzuService.selectMesBanzuList(null);
                                            List<Group> groupList = groupService.selectGroupList(null);
                                            if (banzuList !=null && banzuList.size() > 0){
                                                mesTask1.setBanzuNameCode(banzuList.get(0).getId()+"");
                                                mesTask1.setBanzuName(banzuList.get(0).getBanzuName());
                                            }
                                            if (groupList !=null && groupList.size() > 0){
                                                mesTask1.setGroupNameCode(groupList.get(0).getId() + "");
                                                mesTask1.setGroupName(groupList.get(0).getGroupName());
                                            }

                                            Craft craft2 = craftService.selectCraftById(Long.valueOf(craft.getCraftId()));
                                            if (craft2 != null && StringUtils.isNotEmpty(craft2.getStation())){
                                                mesTask1.setStation(craft2.getStation());
                                            }
                                            iMesTaskService.insertMesTask(mesTask1);
                                            //System.out.println(mesOrderJob.toString());
                                        }
                                        success=1;
                                    }
                                }
                            }
                        }
                    }
                }
            }catch (Exception e){
                System.out.println("---------生产订单保存错误------");
                e.printStackTrace();
            }
        }
        return success;
    }




    @Override
    public int batchUpdate2(MesPlan mesPlan){
        int success=0;
        if(StringUtils.isNotEmpty(mesPlan.getMaterialList())){
            try {
                String userName= ShiroUtils.getLoginName();
                Date date=DateUtils.getNowDate();
                List<MesOrder> orderList = JSON.parseArray(mesPlan.getMaterialList(), MesOrder.class);
                if(orderList.size()>0) {
                    for (MesOrder order : orderList) {
                        MesOrder oldOrder = mesOrderMapper.selectMesOrderByOne(order);
                        String status="10";
                        if (oldOrder == null) {
                            order.setCreateTime(date);
                            order.setCreateBy(userName);
                            order.setStatus("10");
                            mesOrderMapper.insertMesOrder(order);
                            //根据工艺流程创建工序
                        } else {
                            status=oldOrder.getStatus();
                            order.setId(oldOrder.getId());
                            order.setUpdateTime(date);
                            order.setUpdateBy(userName);
                            mesOrderMapper.updateMesOrder(order);
                            //根据工艺流程更新工序
                        }
                        if("10".equals(status)) {
                            MesTask mesTask=new MesTask();
                            mesTask.setOrderCode(order.getOrderCode());
                            List<MesTask> mesTaskList = iMesTaskService.selectMesTaskList(mesTask);

                            for (MesTask task : mesTaskList) {
                                iMesTaskService.deleteMesTaskById(task.getId());
                            }

                            MesProcess mesProcess=new MesProcess();
                            mesProcess.setProcessCode(order.getProcessCode());
                            List<MesProcess> mesProcessList = iMesProcessService.selectMesProcessList(mesProcess);
                            if(mesProcessList.size()>0){
                                mesProcess=mesProcessList.get(0);
                                //获取工艺流程中得工序清单，并为生产订单创建工序任务
                                if(!"".equals(mesProcess.getCraftList())) {
                                    if(StringUtils.startsWith(mesProcess.getCraftList(),"[")&&StringUtils.endsWith(mesProcess.getCraftList(),"]")) {
                                        List<Craft> mesCraftList = JSON.parseArray(mesProcess.getCraftList(), Craft.class);
                                        for (Craft craft : mesCraftList) {
                                            MesTask mesTask1 = new MesTask();
                                            mesTask1.setSaleOrderCode(order.getSaleOrderCode());
                                            mesTask1.setLineId(mesPlan.getLineId());
                                            mesTask1.setLineName(mesPlan.getLineName());
                                            List<MesTask> taskList = iMesTaskService.selectMesTaskList(mesTask1);
                                            if (taskList != null && taskList.size() > 0){
                                                mesTask1.setRealOutput(taskList.get(0).getRealOutput());
                                            } else {
                                                mesTask1.setRealOutput(BigDecimal.ZERO);
                                            }
                                            mesTask1.setOrderCode(order.getOrderCode());
                                            mesTask1.setCraft(craft.getCraft());
                                            mesTask1.setCraftCode(craft.getCraftId());
                                            mesTask1.setPlanOutput(order.getPlanOutput());
                                            if(StringUtils.isNotEmpty(craft.getWorkhour())) {
                                                mesTask1.setWorkTime(Integer.parseInt(craft.getWorkhour()));
                                            }else{
                                                mesTask1.setWorkTime(1);
                                            }
                                            mesTask1.setCustomer(order.getCustomer());
                                            mesTask1.setMaterial(order.getMaterial());
                                            //mesTask1.setRealOutput(BigDecimal.ZERO);
                                            mesTask1.setPost(craft.getPost());
                                            mesTask1.setPostCode(craft.getPostCode());

                                            mesTask1.setPlanStartdate(order.getPlanStartdate());
                                            mesTask1.setPlanEnddate(order.getPlanEnddate());
                                            mesTask1.setCreateTime(new Date());
                                            mesTask1.setStatus("0");
                                            mesTask1.setAuditor(order.getAuditor());
                                            mesTask1.setAuditorCode(order.getAuditorCode());
                                            mesTask1.setEquNameCode(craft.getEquNameCode());
                                            mesTask1.setEquName(craft.getEquName());

                                            //班组班次
                                            List<MesBanzu> banzuList = mesBanzuService.selectMesBanzuList(null);
                                            List<Group> groupList = groupService.selectGroupList(null);
                                            if (banzuList !=null && banzuList.size() > 0){
                                                mesTask1.setBanzuNameCode(banzuList.get(0).getId()+"");
                                                mesTask1.setBanzuName(banzuList.get(0).getBanzuName());
                                            }
                                            if (groupList !=null && groupList.size() > 0){
                                                mesTask1.setGroupNameCode(groupList.get(0).getId() + "");
                                                mesTask1.setGroupName(groupList.get(0).getGroupName());
                                            }

                                            Craft craft2 = craftService.selectCraftById(Long.valueOf(craft.getCraftId()));
                                            if (craft2 != null && StringUtils.isNotEmpty(craft2.getStation())){
                                                mesTask1.setStation(craft2.getStation());
                                            }
                                            iMesTaskService.insertMesTask(mesTask1);
                                            //System.out.println(mesOrderJob.toString());
                                        }
                                        success=1;
                                    }
                                }
                            }
                        }
                    }
                }
            }catch (Exception e){
                System.out.println("---------生产订单保存错误------");
                e.printStackTrace();
            }
        }
        return success;
    }





    /**
     * 查询销售产品清单
     *
     * @return 销售产品清单
     */
    @Override
    public MesOrder selectMesOrderByOne(MesOrder mesOrder)
    {
        return mesOrderMapper.selectMesOrderByOne(mesOrder);
    }
    @Autowired
    IMesTaskService mesTaskService;

    @Override
    public void updateMesOrderStatus(Long id){

    }

    @Autowired
    IMesStockInService iMesStockInService;
    @Override
    public int updateMesOrder4Task(MesTask mesTask){
        String orderCode=mesTask.getOrderCode();
        mesTask=new MesTask();
        mesTask.setStatus("4");
        mesTask.setOrderCode(orderCode);
        //查询所有已完成的任务
        List<MesTask> mesTaskList=iMesTaskService.selectMesTaskList(mesTask);
        if(mesTaskList.size()>0){
            mesTask=new MesTask();
            mesTask.setOrderCode(orderCode);
            //根据生产订单号找到所有任务
            List<MesTask> mesTasks=iMesTaskService.selectMesTaskList(mesTask);
            //如果相等，说明生产订单中的所有工序任务已经处理完毕，即生产订单完成
            if(mesTaskList.size()==mesTasks.size()){
                MesOrder mesOrder=new MesOrder();
                mesOrder.setOrderCode(orderCode);
                MesOrder mesOrder1=this.selectMesOrderByOne(mesOrder);
                if(mesOrder1==null){
                    return 0;
                }else{
                    mesOrder1.setUpdateTime(DateUtils.getNowDate());
                    mesOrder1.setRealEnddate(DateUtils.getDate());
                    mesOrder1.setStatus("40");
                    if(mesOrderMapper.updateMesOrder(mesOrder1)>0){
                        //生产订单完成，生成对应产品的入库单
                        if(iMesStockInService.insertMesStockIn4Order(orderCode,Long.valueOf(mesOrder1.getMaterialCode()),mesOrder1.getPlanOutput())>0){

                        }
                    }
                }
            }
        }
        return 1;
    }
}
