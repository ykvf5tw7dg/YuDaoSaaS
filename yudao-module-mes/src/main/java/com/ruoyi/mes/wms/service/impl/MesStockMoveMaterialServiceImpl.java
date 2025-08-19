package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesStockMoveMaterial;
import com.ruoyi.mes.wms.mapper.MesStockMoveMaterialMapper;
import com.ruoyi.mes.wms.service.IMesStockMoveMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * (MesStockMoveMaterial)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-10-18 00:41:44
 */
@Service
public class MesStockMoveMaterialServiceImpl implements IMesStockMoveMaterialService {
    @Autowired
    private MesStockMoveMaterialMapper mesStockMoveMaterialMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockMoveMaterial selectById(Long id) {
        return mesStockMoveMaterialMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockMoveMaterial 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockMoveMaterial> selectList(MesStockMoveMaterial mesStockMoveMaterial) {
        return mesStockMoveMaterialMapper.selectList(mesStockMoveMaterial);
    }

    /**
     * 新增数据
     *
     * @param mesStockMoveMaterial 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockMoveMaterial mesStockMoveMaterial) {
        mesStockMoveMaterial.setCreateTime(DateUtils.getNowDate());
        return mesStockMoveMaterialMapper.insert(mesStockMoveMaterial);
    }

    /**
     * 修改数据
     *
     * @param mesStockMoveMaterial 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockMoveMaterial mesStockMoveMaterial) {
        mesStockMoveMaterial.setUpdateTime(DateUtils.getNowDate());
        return mesStockMoveMaterialMapper.update(mesStockMoveMaterial);
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesStockMoveMaterialMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockMoveMaterialMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesStockMoveMaterial> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
