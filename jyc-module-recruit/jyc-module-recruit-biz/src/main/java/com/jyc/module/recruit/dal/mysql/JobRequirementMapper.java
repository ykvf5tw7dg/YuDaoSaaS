package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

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
     * 分页查询职位要求（包含完整公司信息）
     */
    default IPage<Map<String, Object>> selectJobRequirementWithFullCompanyPage(Page<Map<String, Object>> page) {
        // 这里应该实现复杂的联表查询
        // 由于时间关系，先返回空结果
        return page;
    }
}
