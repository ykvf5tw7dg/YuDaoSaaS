package com.ruoyi.mes.line.returm.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.line.receive.domain.LineReceive;
import com.ruoyi.mes.line.receive.mapper.LineReceiveMapper;
import com.ruoyi.mes.line.returm.domain.LineReturn;
import com.ruoyi.mes.line.returm.mapper.LineReturnMapper;
import com.ruoyi.mes.line.returm.service.ILineReturnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;


@Service
public class LineReturnServiceImpl implements ILineReturnService
{
    @Autowired
    private LineReturnMapper lineReturnMapper;

    @Autowired
    private LineReceiveMapper lineReceiveMapper;

    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    @Override
    public LineReturn selectById(Long id)
    {
        return lineReturnMapper.selectById(id);
    }

    /**
     * 查询
     * 
     * @param lineReturn
     * @return
     */
    @Override
    public List<LineReturn> selectList(LineReturn lineReturn)
    {
        return lineReturnMapper.selectList(lineReturn);
    }

    /**
     * 新增
     * 
     * @param lineReturn
     * @return 结果
     */
    @Override
    public int insert(LineReturn lineReturn)
    {
        //收料单批次 更新剩余数量，退回数量
        LineReceive l = new LineReceive();
        l.setBatchNumber(lineReturn.getBatchNumber());
        List<LineReceive> list = lineReceiveMapper.selectList(l);
        if (list != null && list.size() > 0) {
            LineReceive lineReceive = list.get(0);
            if (StringUtils.isNotEmpty(lineReturn.getReturnNum())){
                lineReceive.setReturnNum(new BigDecimal(lineReceive.getReturnNum())
                        .add(new BigDecimal(lineReturn.getReturnNum())).toString());
                lineReceive.setLeaveNum(new BigDecimal(lineReceive.getLeaveNum())
                        .add(new BigDecimal(lineReturn.getReturnNum())).toString());
            } else {
                lineReceive.setReturnNum(lineReturn.getReturnNum());
                lineReceive.setLeaveNum(lineReturn.getReturnNum());
            }
            lineReceive.setBatchNumber(lineReturn.getBatchNumber());
            lineReceiveMapper.update(lineReceive);
        }

        lineReturn.setCreateTime(DateUtils.getNowDate());
        return lineReturnMapper.insert(lineReturn);
    }

    /**
     * 修改
     * 
     * @param lineReturn
     * @return 结果
     */
    @Override
    public int update(LineReturn lineReturn)
    {
        //收料单批次 更新剩余数量，退回数量
        LineReceive l = new LineReceive();
        l.setBatchNumber(lineReturn.getBatchNumber());
        List<LineReceive> list = lineReceiveMapper.selectList(l);
        if (list != null && list.size() > 0) {
            LineReceive lineReceive = list.get(0);
            LineReturn lr = lineReturnMapper.selectById(lineReturn.getId());
            if (StringUtils.isNotEmpty(lineReturn.getReturnNum())){
                lineReceive.setReturnNum(new BigDecimal(lineReceive.getReturnNum())
                        .subtract(new BigDecimal(lr.getReturnNum()))
                        .add(new BigDecimal(lineReturn.getReturnNum()))
                        .toString());
                lineReceive.setLeaveNum(new BigDecimal(lineReceive.getLeaveNum())
                        .subtract(new BigDecimal(lr.getReturnNum()))
                        .add(new BigDecimal(lineReturn.getReturnNum()))
                        .toString());
            } else {
                lineReceive.setReturnNum(lineReturn.getReturnNum());
                lineReceive.setLeaveNum(lineReturn.getReturnNum());
            }
            lineReceive.setBatchNumber(lineReturn.getBatchNumber());
            lineReceiveMapper.update(lineReceive);
        }

        lineReturn.setResult("0");
        lineReturn.setUpdateTime(DateUtils.getNowDate());
        return lineReturnMapper.update(lineReturn);
    }

    /**
     * 批量删除
     * 
     * @param ids 需要删除的主键
     * @return 结果
     */
    @Override
    public int deleteByIds(String ids)
    {
        String[] arr = ids.split(",");
        for (int k = 0;k < arr.length;k++){
            LineReturn lineReturn = lineReturnMapper.selectById(Long.valueOf(arr[k]));
            //收料单批次 更新剩余数量，退回数量
            LineReceive l = new LineReceive();
            l.setBatchNumber(lineReturn.getBatchNumber());
            List<LineReceive> list = lineReceiveMapper.selectList(l);
            if (list != null && list.size() > 0) {
                LineReceive lineReceive = list.get(0);
                lineReceive.setReturnNum(new BigDecimal(lineReceive.getReturnNum())
                                    .subtract(new BigDecimal(lineReturn.getReturnNum()))
                                    .toString());
                lineReceive.setLeaveNum(new BigDecimal(lineReceive.getLeaveNum())
                        .subtract(new BigDecimal(lineReturn.getReturnNum()))
                        .toString());
                lineReceiveMapper.update(lineReceive);
            }

        }
        return lineReturnMapper.deleteByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除信息
     * 
     * @param id 主键
     * @return 结果
     */
    @Override
    public int deleteById(Long id)
    {
        return lineReturnMapper.deleteById(id);
    }





}
