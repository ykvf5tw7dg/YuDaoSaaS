package com.jyc.module.recruit.dal.mysql;

import com.jyc.module.recruit.controller.admin.dto.request.StatisticsQueryReqVO;
import com.jyc.module.recruit.controller.admin.dto.response.EducationStatsRespVO;
import com.jyc.module.recruit.controller.admin.dto.response.GenderStatsRespVO;
import com.jyc.module.recruit.controller.admin.dto.response.MajorStatsRespVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 简历统计 Mapper
 */
@Mapper
public interface ResumeStatisticsMapper {

    /**
     * 统计简历总数
     */
    Long selectResumeCount(@Param("req") StatisticsQueryReqVO req);

    /**
     * 学历分布统计
     */
    List<EducationStatsRespVO> selectEducationStats(@Param("req") StatisticsQueryReqVO req);

    /**
     * 专业分布统计
     */
    List<MajorStatsRespVO> selectMajorStats(@Param("req") StatisticsQueryReqVO req);

    /**
     * 性别分布统计
     */
    List<GenderStatsRespVO> selectGenderStats(@Param("req") StatisticsQueryReqVO req);
}
