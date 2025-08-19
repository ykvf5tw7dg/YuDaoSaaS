package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesStockOutMaterialAllocation;
import com.ruoyi.mes.wms.mapper.MesStockOutMaterialAllocationMapper;
import com.ruoyi.mes.wms.service.IMesStockOutMaterialAllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 出库预分配(MesStockOutMaterialAllocation)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-09-22 00:00:11
 */
@Service
public class MesStockOutMaterialAllocationServiceImpl implements IMesStockOutMaterialAllocationService {
    @Autowired
    private MesStockOutMaterialAllocationMapper mesStockOutMaterialAllocationMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockOutMaterialAllocation selectById(Long id) {
        return mesStockOutMaterialAllocationMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockOutMaterialAllocation 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockOutMaterialAllocation> selectList(MesStockOutMaterialAllocation mesStockOutMaterialAllocation) {
        return mesStockOutMaterialAllocationMapper.selectList(mesStockOutMaterialAllocation);
    }

    /**
     * 新增数据
     *
     * @param mesStockOutMaterialAllocation 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockOutMaterialAllocation mesStockOutMaterialAllocation) {
        mesStockOutMaterialAllocation.setCreateTime(DateUtils.getNowDate());
        return mesStockOutMaterialAllocationMapper.insert(mesStockOutMaterialAllocation);
    }

    /**
     * 修改数据
     *
     * @param mesStockOutMaterialAllocation 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockOutMaterialAllocation mesStockOutMaterialAllocation) {
        mesStockOutMaterialAllocation.setUpdateTime(DateUtils.getNowDate());
        return mesStockOutMaterialAllocationMapper.update(mesStockOutMaterialAllocation);
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesStockOutMaterialAllocationMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockOutMaterialAllocationMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesStockOutMaterialAllocation> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
