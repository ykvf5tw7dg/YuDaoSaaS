package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 职位要求 Mapper
 */
@Mapper
public interface JobRequirementMapper extends BaseMapper<JobRequirementDO> {

    /**
     * 根据公司ID查询职位要求
     */
    default List<JobRequirementDO> selectByCompanyId(Integer companyId) {
        LambdaQueryWrapper<JobRequirementDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(JobRequirementDO::getCompanyInfoId, companyId)
               .eq(JobRequirementDO::getDeleted, 0);
        return selectList(wrapper);
    }

    /**
     * 根据ID软删除职位要求
     * @param id 职位ID
     * @return 影响行数
     */
    int softDeleteById(@Param("id") Integer id);

}
