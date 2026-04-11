package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.JobTagRelationDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 职位标签关联 Mapper
 */
@Mapper
public interface JobTagRelationMapper extends BaseMapper<JobTagRelationDO> {

    /**
     * 根据职位ID删除所有关联
     * @param jobId 职位ID
     * @return 影响行数
     */
    int deleteByJobId(@Param("jobId") Integer jobId);

    /**
     * 根据标签ID删除所有关联
     * @param tagId 标签ID
     * @return 影响行数
     */
    int deleteByTagId(@Param("tagId") Long tagId);

    /**
     * 根据职位ID查询标签ID列表
     * @param jobId 职位ID
     * @return 标签ID列表
     */
    List<Long> selectTagIdsByJobId(@Param("jobId") Integer jobId);

    /**
     * 根据标签ID查询职位ID列表
     * @param tagId 标签ID
     * @return 职位ID列表
     */
    List<Integer> selectJobIdsByTagId(@Param("tagId") Long tagId);

    /**
     * 批量插入关联
     * @param relations 关联列表
     * @return 影响行数
     */
    int insertBatch(@Param("relations") List<JobTagRelationDO> relations);
}