package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesStockInInspect;
import com.ruoyi.mes.wms.mapper.MesStockInInspectMapper;
import com.ruoyi.mes.wms.service.IMesStockInInspectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 设备台账表(MesStockInInspect)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-12-14 04:04:21
 */
@Service
public class MesStockInInspectServiceImpl implements IMesStockInInspectService {
    @Autowired
    private MesStockInInspectMapper mesStockInInspectMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockInInspect selectById(Long id) {
        return mesStockInInspectMapper.selectById(id);
    }

    @Override
    public MesStockInInspect selectByStockInMaterialId(Long id) {
        return mesStockInInspectMapper.selectByStockInMaterialId(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockInInspect 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockInInspect> selectList(MesStockInInspect mesStockInInspect) {
        return mesStockInInspectMapper.selectList(mesStockInInspect);
    }

    /**
     * 新增数据
     *
     * @param mesStockInInspect 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockInInspect mesStockInInspect) {
        mesStockInInspect.setCreateTime(DateUtils.getNowDate());
        return mesStockInInspectMapper.insert(mesStockInInspect);
    }

    /**
     * 修改数据
     *
     * @param mesStockInInspect 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockInInspect mesStockInInspect) {
        mesStockInInspect.setUpdateTime(DateUtils.getNowDate());
        return mesStockInInspectMapper.update(mesStockInInspect);
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesStockInInspectMapper.deleteById(id);
    }

    @Override
    public int deleteByStockInMaterialIds(String ids) {
        return mesStockInInspectMapper.deleteByStockInMaterialIds(Convert.toStrArray(ids));
    }

    @Override
    public int deleteByStockInId(Long id) {
        return mesStockInInspectMapper.deleteByStockInId(id);
    }

    @Override
    public int deleteByStockInIds(String ids) {
        return mesStockInInspectMapper.deleteByStockInIds(Convert.toStrArray(ids));
    }

    /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockInInspectMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesStockInInspect> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }
}
