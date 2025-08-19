package com.ruoyi.phase4.hz.mapper;

import com.ruoyi.phase4.hz.domain.MesHZ;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * MesHZ的Mapper接口
 */
public interface MesHZMapper {

    /**
     * 根据ID查询
     */
    MesHZ selectById(Long id);

    /**
     * 查询所有
     */
    List<MesHZ> selectAll();

    /**
     * 条件查询
     */
    List<MesHZ> selectByCondition(MesHZ mesHZ);

    /**
     * 新增
     */
    int insert(MesHZ mesHZ);

    /**
     * 更新
     */
    int update(MesHZ mesHZ);

    /**
     * 根据ID删除
     */
    int deleteById(Long id);

    /**
     * 批量删除
     */
    int deleteBatch(@Param("ids") List<Long> ids);
}
    