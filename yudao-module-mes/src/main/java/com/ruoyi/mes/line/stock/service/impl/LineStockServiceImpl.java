package com.ruoyi.mes.line.stock.service.impl;


import com.ruoyi.mes.line.issue.domain.LineIssue;
import com.ruoyi.mes.line.issue.mapper.LineIssueMapper;
import com.ruoyi.mes.line.receive.domain.LineReceive;
import com.ruoyi.mes.line.receive.mapper.LineReceiveMapper;
import com.ruoyi.mes.line.returm.domain.LineReturn;
import com.ruoyi.mes.line.returm.mapper.LineReturnMapper;
import com.ruoyi.mes.line.stock.domain.LineStock;
import com.ruoyi.mes.line.stock.service.ILineStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class LineStockServiceImpl implements ILineStockService
{

    @Autowired
    private LineReceiveMapper lineReceiveMapper;

    @Autowired
    private LineReturnMapper lineReturnMapper;

    @Autowired
    private LineIssueMapper lineIssueMapper;

    /**
     * 查询
     * 
     * @param lineStock
     * @return
     */
    @Override
    public List<LineStock> selectList(LineStock lineStock)
    {

        LineReceive lineReceive = new LineReceive();
        lineReceive.setMaterialName(lineStock.getMaterialName());
        List<LineReceive> receiveList = lineReceiveMapper.selectList(lineReceive);//收料单

        LineIssue lineIssue = new LineIssue();
        lineIssue.setMaterialName(lineStock.getMaterialName());
        List<LineIssue> issueList = lineIssueMapper.selectList(lineIssue);//发料单

        LineReturn lineReturn = new LineReturn();
        lineReturn.setMaterialName(lineStock.getMaterialName());
        List<LineReturn> returnList = lineReturnMapper.selectList(lineReturn);//退料单

        List<LineStock> list = new ArrayList<LineStock>();
        if (receiveList != null && receiveList.size() > 0){

            Map<String,Object> map = new HashMap<>();
            for (LineReceive lr : receiveList){
                if (map.containsKey(lr.getMaterialCode())){
                    continue;
                }
                map.put(lr.getMaterialCode(),"");
                LineStock ls = new LineStock();
                BigDecimal bigDecimal = new BigDecimal(0);
                for (LineReceive lr2 : receiveList){
                    if (lr.getMaterialCode().equals(lr2.getMaterialCode())){
                        bigDecimal = bigDecimal.add(new BigDecimal(lr2.getReceiveNum()));
                    }
                }

                BigDecimal bigDecimal2 = new BigDecimal(0);
                if (issueList != null && issueList.size() > 0){
                    for (LineIssue li : issueList){
                        if (li.getMaterialCode().equals(lr.getMaterialCode())){
                            //bigDecimal2 = bigDecimal2.add(new BigDecimal(ln.getIssueNum()));
                            bigDecimal2 = bigDecimal2.add(new BigDecimal(li.getIssueNum()));
                        }
                    }
                }


                BigDecimal bigDecimal3 = new BigDecimal(0);
                if (returnList != null && returnList.size() > 0){
                    for (LineReturn ln : returnList){
                        if (ln.getMaterialCode().equals(lr.getMaterialCode())){
                            //bigDecimal2 = bigDecimal2.add(new BigDecimal(ln.getIssueNum()));
                            bigDecimal3 = bigDecimal3.add(new BigDecimal(ln.getReturnNum()));
                        }
                    }
                }


                ls.setMaterialCode(lr.getMaterialCode());
                ls.setMaterialName(lr.getMaterialName());
                ls.setStockNum(bigDecimal.toString());
                ls.setUseNum(bigDecimal2.subtract(bigDecimal3).toString());
                ls.setUseableNum(bigDecimal.subtract(bigDecimal2).add(bigDecimal3).toString());
                list.add(ls);
            }
        }


        return list;

    }






}
