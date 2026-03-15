package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 简历 Mapper
 */
@Mapper
public interface ResumeMapper extends BaseMapper<ResumeDO> {

    /**
     * 根据ID软删除简历
     * @param id 简历ID
     * @return 影响行数
     */
    int softDeleteById(@Param("id") Integer id);

    /**
     * 根据ID列表批量软删除简历
     * @param ids 简历ID列表
     * @return 影响行数
     */
    int softDeleteByIds(@Param("ids") java.util.List<Integer> ids);
}
