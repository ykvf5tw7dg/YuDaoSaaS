package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesStockPickingMaterialPicking;
import com.ruoyi.mes.wms.mapper.MesStockPickingMaterialPickingMapper;
import com.ruoyi.mes.wms.service.IMesStockPickingMaterialPickingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 出库预分配明细(MesStockPickingMaterialPicking)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:33
 */
@Service
public class MesStockPickingMaterialPickingServiceImpl implements IMesStockPickingMaterialPickingService {
    @Autowired
    private MesStockPickingMaterialPickingMapper mesStockPickingMaterialPickingMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockPickingMaterialPicking selectById(Long id) {
        return mesStockPickingMaterialPickingMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockPickingMaterialPicking 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockPickingMaterialPicking> selectList(MesStockPickingMaterialPicking mesStockPickingMaterialPicking) {
        return mesStockPickingMaterialPickingMapper.selectList(mesStockPickingMaterialPicking);
    }

    /**
     * 新增数据
     *
     * @param mesStockPickingMaterialPicking 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockPickingMaterialPicking mesStockPickingMaterialPicking) {
        mesStockPickingMaterialPicking.setCreateTime(DateUtils.getNowDate());
        return mesStockPickingMaterialPickingMapper.insert(mesStockPickingMaterialPicking);
    }

    /**
     * 修改数据
     *
     * @param mesStockPickingMaterialPicking 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockPickingMaterialPicking mesStockPickingMaterialPicking) {
        mesStockPickingMaterialPicking.setUpdateTime(DateUtils.getNowDate());
        return mesStockPickingMaterialPickingMapper.update(mesStockPickingMaterialPicking);
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesStockPickingMaterialPickingMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockPickingMaterialPickingMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesStockPickingMaterialPicking> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
