package com.ruoyi.mes.wms.service.impl;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesStockInInspect;
import com.ruoyi.mes.wms.domain.MesStockInMaterial;
import com.ruoyi.mes.wms.domain.MesStockReject;
import com.ruoyi.mes.wms.mapper.MesStockRejectMapper;
import com.ruoyi.mes.wms.service.IMesStockInInspectService;
import com.ruoyi.mes.wms.service.IMesStockRejectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 入库表(MesStockReject)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-12-14 06:09:37
 */
@Service
public class MesStockRejectServiceImpl implements IMesStockRejectService {
    @Autowired
    private MesStockRejectMapper mesStockRejectMapper;

    @Autowired
    private IMesStockInInspectService mesStockInInspectService;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockReject selectById(Long id) {
        return mesStockRejectMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockReject 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockReject> selectList(MesStockReject mesStockReject) {
        return mesStockRejectMapper.selectList(mesStockReject);
    }

    /**
     * 新增数据
     *
     * @param mesStockReject 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockReject mesStockReject) {
        mesStockReject.setCreateTime(DateUtils.getNowDate());
        int row = mesStockRejectMapper.insert(mesStockReject);
        //处理物料明细
        List<MesStockInInspect> list = JSON.parseArray(mesStockReject.getMaterialList(),MesStockInInspect.class);
        if(list!=null){
            for (int i = 0; i < list.size(); i++) {
                MesStockInInspect mesStockInInspect = list.get(i);
                mesStockInInspect.setStockRejectId(mesStockReject.getId());
                mesStockInInspectService.update(mesStockInInspect);
            }
        }
        return row;
    }

    /**
     * 修改数据
     *
     * @param mesStockReject 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockReject mesStockReject) {
        mesStockReject.setUpdateTime(DateUtils.getNowDate());
        int row = mesStockRejectMapper.update(mesStockReject);
        //处理物料明细
        List<MesStockInInspect> list = JSON.parseArray(mesStockReject.getMaterialList(),MesStockInInspect.class);
        if(list!=null){
            for (int i = 0; i < list.size(); i++) {
                MesStockInInspect mesStockInInspect = list.get(i);
                mesStockInInspect.setStockRejectId(mesStockReject.getId());
                mesStockInInspectService.update(mesStockInInspect);
            }
        }
        return row;
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesStockRejectMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockRejectMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesStockReject> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
