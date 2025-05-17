package com.jyc.module.pelegant.dal.mysql;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.jyc.module.pelegant.controller.admin.dto.request.JobDescriptionPageRequest;
import com.jyc.module.pelegant.controller.admin.dto.request.JobSearchRequest;
import com.jyc.module.pelegant.controller.admin.dto.response.JobSearchResponse;

import com.jyc.module.pelegant.dal.dataobject.EmployerDO;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 岗位要求 Mapper
 */
@Mapper
public interface JobDescriptionMapper extends BaseMapperX<JobDescriptionDO> {

    /**
     * 根据岗位ID查询岗位要求
     *
     * @param positionId 岗位ID
     * @return 岗位要求列表
     */
    List<JobDescriptionDO> selectByPositionId(Long positionId);

    /**
     * 根据岗位ID删除岗位要求
     *
     * @param positionId 岗位ID
     * @return 删除数量
     */
    int deleteByPositionId(Long positionId);

    default PageResult<JobDescriptionDO> selectPageList(JobDescriptionPageRequest pageReqVO, List<Long> companyIds) {
        LambdaQueryWrapperX<JobDescriptionDO> query = new LambdaQueryWrapperX<>();
        if (CollectionUtils.isNotEmpty(companyIds)) {
            query.in(JobDescriptionDO::getCompanyId, companyIds);
        }

        query.likeIfPresent(JobDescriptionDO::getSummary, pageReqVO.getSummary());
        query.likeIfPresent(JobDescriptionDO::getJobTitle, pageReqVO.getJobTitle());
        query.likeIfPresent(JobDescriptionDO::getLocation, pageReqVO.getLocation());
        query.eqIfPresent(JobDescriptionDO::getEmploymentType, pageReqVO.getEmploymentType());

        return selectPage(pageReqVO, query);
    }

    default PageResult<JobSearchResponse> search(JobSearchRequest request, List<Long> companyIds) {
        MPJLambdaWrapperX<JobDescriptionDO> query = new MPJLambdaWrapperX<>();
        final String keyword = request.getKeyword();
        if (StringUtils.isNotEmpty(keyword)) {
            query.and(w -> {
                w.like(JobDescriptionDO::getJobTitle, keyword)
                        .or().like(JobDescriptionDO::getLocation, keyword);
                if (CollectionUtils.isNotEmpty(companyIds)) {
                    w.or().in(JobDescriptionDO::getCompanyId, companyIds);
                }
            });
        }
        final String employmentType = request.getEmploymentType();
        if (StringUtils.isNotEmpty(employmentType)) {
            query.and(w -> {
                w.eq(JobDescriptionDO::getEmploymentType, employmentType);
            });
        }
        query.leftJoin(EmployerDO.class, EmployerDO::getId, JobDescriptionDO::getCompanyId)
                .selectAll(JobDescriptionDO.class)
                .selectAs(EmployerDO::getName, "companyName");

        return selectJoinPage(request, JobSearchResponse.class, query);
    }

    /**
     * 查询推荐的职位
     * @param degree 求职者学历
     * @param major 求职者专业
     * @param location 期望工作地点
     * @return 匹配的职位列表
     */
    List<JobDescriptionDO> selectRecommendedJobs(@Param("degree") String degree, 
                                               @Param("major") String major,
                                               @Param("location") String location);

    default List<JobSearchResponse> queryByIds(List<Long> jobIds) {
        MPJLambdaWrapperX<JobDescriptionDO> query = new MPJLambdaWrapperX<>();
        query.in(JobDescriptionDO::getId, jobIds);
        query.leftJoin(EmployerDO.class, EmployerDO::getId, JobDescriptionDO::getCompanyId)
                .selectAll(JobDescriptionDO.class)
                .selectAs(EmployerDO::getName, "companyName");

        return selectJoinList(JobSearchResponse.class, query);
    }
}
