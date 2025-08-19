package com.ruoyi.mes.line.opening.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.line.opening.domain.LineOpening;
import com.ruoyi.mes.line.opening.mapper.LineOpeningMapper;
import com.ruoyi.mes.line.opening.service.ILineOpeningService;
import com.ruoyi.mes.line.receive.domain.LineReceive;
import com.ruoyi.mes.line.receive.mapper.LineReceiveMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class LineOpeningServiceImpl implements ILineOpeningService
{
    @Autowired
    private LineOpeningMapper lineOpeningMapper;

    @Autowired
    private LineReceiveMapper lineReceiveMapper;

    /**
     * 查询
     * 
     * @param id 主键
     * @return
     */
    @Override
    public LineOpening selectById(Long id)
    {
        return lineOpeningMapper.selectById(id);
    }

    /**
     * 查询
     * 
     * @param lineOpening
     * @return
     */
    @Override
    public List<LineOpening> selectList(LineOpening lineOpening)
    {
        return lineOpeningMapper.selectList(lineOpening);
    }

    /**
     * 新增
     * 
     * @param lineOpening
     * @return 结果
     */
    @Override
    public int insert(LineOpening lineOpening)
    {
        LineReceive lineReceive = new LineReceive();
        lineReceive.setReceiveCode(this.getTIMEUUID());
        lineReceive.setMaterialCode(lineOpening.getMaterialCode());
        lineReceive.setMaterialName(lineOpening.getMaterialName());
        lineReceive.setReceiveNum(lineOpening.getOpeningNum());
        lineReceive.setReceiveType("3");
        lineReceive.setBatchNumber(lineOpening.getBatchNumber());
        lineReceive.setWarehouseTime(DateUtils.getDate());
        lineReceiveMapper.insert(lineReceive);
        //lineReceiveMapper
        lineOpening.setCreateTime(DateUtils.getNowDate());
        return lineOpeningMapper.insert(lineOpening);
    }

    public String getTIMEUUID (){
        String str = DateUtils.dateTimeNow("yyyyMMdd-HHmmss").substring(2)+"-"+ (Math.random()+"").substring(2,4);
        return str;
    }

    /**
     * 修改
     * 
     * @param lineOpening
     * @return 结果
     */
    @Override
    public int update(LineOpening lineOpening)
    {
        lineOpening.setUpdateTime(DateUtils.getNowDate());
        return lineOpeningMapper.update(lineOpening);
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
        return lineOpeningMapper.deleteByIds(Convert.toStrArray(ids));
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
        return lineOpeningMapper.deleteById(id);
    }



    @Override
    public String importData(List<LineOpening> openingList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(openingList) || openingList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (LineOpening lineOpening : openingList)
        {

            try
            {

                lineOpening.setCreateBy(operName);
                this.insert(lineOpening);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据 " + lineOpening.getMaterialName() + " 导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据 " + lineOpening.getMaterialName() + " 导入失败：";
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



}
