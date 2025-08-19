package com.ruoyi.mes.task.service;

import com.ruoyi.mes.customer.domain.Customer;
import com.ruoyi.mes.task.domain.GswTask;

import java.util.List;
import java.util.Map;

public interface GswTaskService {

    public List<GswTask> selectList(GswTask gswTask);


    String importData(List<GswTask> list, Boolean isUpdateSupport, String operName);



    String importData2(Map<String,List<GswTask>> map, Boolean isUpdateSupport, String operName,String month);



    int countLoss(List<Map<String,Object>> mapList,String restartTime,String time,String saleOrderCode);


}
