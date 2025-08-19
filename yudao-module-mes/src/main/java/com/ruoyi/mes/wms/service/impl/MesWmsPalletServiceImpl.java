package com.ruoyi.mes.wms.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesWmsPallet;
import com.ruoyi.mes.wms.mapper.MesWmsPalletMapper;
import com.ruoyi.mes.wms.service.IMesWmsPalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * (MesWmsPallet)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-09-02 11:25:36
 */
@Service
public class MesWmsPalletServiceImpl implements IMesWmsPalletService {
    @Autowired
    private MesWmsPalletMapper mesWmsPalletMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesWmsPallet selectById(Long id) {
        return mesWmsPalletMapper.selectById(id);
    }

    /**
     * 查询列表
     *
     * @param mesWmsPallet 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesWmsPallet> selectList(MesWmsPallet mesWmsPallet) {
        return mesWmsPalletMapper.selectList(mesWmsPallet);
    }

    /**
     * 新增数据
     *
     * @param mesWmsPallet 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesWmsPallet mesWmsPallet) {
        mesWmsPallet.setCreateTime(DateUtils.getNowDate());
        return mesWmsPalletMapper.insert(mesWmsPallet);
    }

    /**
     * 修改数据
     *
     * @param mesWmsPallet 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesWmsPallet mesWmsPallet) {
        mesWmsPallet.setUpdateTime(DateUtils.getNowDate());
        return mesWmsPalletMapper.update(mesWmsPallet);
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesWmsPalletMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesWmsPalletMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesWmsPallet> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }

    @Override
    public String getMaxNo() {
        return mesWmsPalletMapper.getMaxNo();
    }
}
