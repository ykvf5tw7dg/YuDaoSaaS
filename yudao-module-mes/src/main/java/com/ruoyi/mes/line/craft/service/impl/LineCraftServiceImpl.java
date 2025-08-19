package com.ruoyi.mes.line.craft.service.impl;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.bom.domain.MesBom;
import com.ruoyi.mes.bom.domain.MesBomMaterial;
import com.ruoyi.mes.bom.mapper.MesBomMapper;
import com.ruoyi.mes.line.craft.domain.LineCraft;
import com.ruoyi.mes.line.craft.service.ILineCraftService;
import com.ruoyi.mes.line.issue.domain.LineIssue;
import com.ruoyi.mes.line.issue.mapper.LineIssueMapper;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.mapper.MesOrderMapper;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.mapper.MesTaskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;


@Service
public class LineCraftServiceImpl implements ILineCraftService
{
    @Autowired
    private MesTaskMapper mesTaskMapper;


    @Autowired
    private LineIssueMapper lineIssueMapper;

    @Autowired
    private MesOrderMapper mesOrderMapper;

    @Autowired
    private MesBomMapper mesBomMapper;

    /**
     * 查询
     * 
     * @param lineCraft
     * @return
     */
    @Override
    public List<LineCraft> selectList(LineCraft lineCraft) {
        List<LineCraft> list = new ArrayList<LineCraft>();
        LineIssue lineIssue = new LineIssue();
        lineIssue.setMaterialName(lineCraft.getMaterialName());
        List<LineIssue> issueList = lineIssueMapper.selectList(lineIssue);
        Set<String> set = new HashSet<String>();
        if (issueList != null && issueList.size() > 0) {

            for (LineIssue li : issueList) {
                MesTask mesTask = new MesTask();
                mesTask.setCraftCode(li.getCraftId());
                List<MesTask> mesTaskList = mesTaskMapper.selectMesTaskList(mesTask);
                if (mesTaskList != null && mesTaskList.size() > 0){
                    String useNum = "";
                    for (MesTask mt : mesTaskList) {
                        //计划产量
                        BigDecimal realOutput = mt.getPlanOutput();
                        if (realOutput.compareTo(new BigDecimal(0)) == 1) {
                            MesOrder mesOrder = new MesOrder();
                            mesOrder.setOrderCode(mt.getOrderCode());
                            MesOrder mo = mesOrderMapper.selectMesOrderByOne(mesOrder);
                            if (mo != null) {
                                MesBom mesBom = new MesBom();
                                mesBom.setMaterialCode(mo.getMaterialCode());
                                List<MesBom> bomList = mesBomMapper.selectMesBomList(mesBom);
                                if (bomList != null && bomList.size() > 0) {
                                    String materialList = bomList.get(0).getMaterialList();
                                    if (StringUtils.isNotEmpty(materialList)) {
                                        List<MesBomMaterial> mesBomList = JSON.parseArray(materialList, MesBomMaterial.class);
                                        if (mesBomList != null && mesBomList.size() > 0) {
                                            for (MesBomMaterial mb : mesBomList) {
                                            /*if (li.getMaterialCode().equals(mb.getMaterialCode())){
                                                useNum = realOutput.multiply(new BigDecimal(mb.getMaterialNum())).toString();
                                            }*/
                                                useNum = realOutput.multiply(new BigDecimal(mb.getMaterialNum())).toString();
                                                if (set.contains(li.getCraftId()+li.getMaterialCode())){
                                                    continue;
                                                }
                                                set.add(li.getCraftId()+li.getMaterialCode());
                                                LineCraft lc = new LineCraft();
                                                lc.setCraftId(li.getCraftId());
                                                lc.setCraftName(li.getCraftName());
                                                lc.setMaterialCode(li.getMaterialCode());
                                                lc.setMaterialName(li.getMaterialName());
                                                lc.setStockNum(li.getIssueNum());
                                                lc.setBatchNumber(li.getBatchNumber());
                                                if (StringUtils.isNotEmpty(useNum)) {
                                                    lc.setUseableNum(new BigDecimal(li.getIssueNum())
                                                            .subtract(new BigDecimal(useNum))
                                                            .toString());
                                                    lc.setUseNum(useNum);
                                                } else {
                                                    lc.setUseableNum(new BigDecimal(li.getIssueNum()).toString());
                                                    lc.setUseNum("0");
                                                }

                                                list.add(lc);

                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    LineCraft lc = new LineCraft();
                    lc.setCraftId(li.getCraftId());
                    lc.setCraftName(li.getCraftName());
                    lc.setMaterialCode(li.getMaterialCode());
                    lc.setMaterialName(li.getMaterialName());
                    lc.setStockNum(li.getIssueNum());
                    lc.setBatchNumber(li.getBatchNumber());

                    lc.setUseableNum(new BigDecimal(li.getIssueNum()).toString());
                    lc.setUseNum("0");

                    list.add(lc);
                }


                /*LineCraft lc = new LineCraft();
                lc.setCraftId(li.getCraftId());
                lc.setCraftName(li.getCraftName());
                lc.setMaterialCode(li.getMaterialCode());
                lc.setMaterialName(li.getMaterialName());
                lc.setStockNum(li.getIssueNum());
                lc.setBatchNumber(li.getBatchNumber());
                if (StringUtils.isNotEmpty(useNum)){
                    lc.setUseableNum(new BigDecimal(li.getIssueNum())
                            .subtract(new BigDecimal(useNum))
                            .toString());
                    lc.setUseNum(useNum);
                } else {
                    lc.setUseableNum(new BigDecimal(li.getIssueNum()).toString());
                    lc.setUseNum("0");
                }

                list.add(lc);*/

            }

        }

        return list;

    }


}
