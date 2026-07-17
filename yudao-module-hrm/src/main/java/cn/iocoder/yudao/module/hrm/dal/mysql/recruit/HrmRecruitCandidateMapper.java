package cn.iocoder.yudao.module.hrm.dal.mysql.recruit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.QueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Mapper
public interface HrmRecruitCandidateMapper extends BaseMapperX<HrmRecruitCandidateDO> {

    default PageResult<HrmRecruitCandidateDO> selectPage(HrmRecruitCandidatePageReqVO reqVO,
                                                         Collection<Long> postIds) {
        if (CollUtil.isEmpty(postIds)) {
            return PageResult.empty();
        }
        return selectPage(reqVO, buildQueryWrapper(reqVO, postIds)
                .eqIfPresent("status", reqVO.getStatus())
                .orderByDesc("create_time")
                .orderByDesc("id"));
    }

    default List<HrmRecruitCandidateDO> selectListByStatusesAndStatusUpdateTimeBefore(
            Collection<Integer> statuses, LocalDateTime statusUpdateTime, Collection<Long> postIds) {
        if (CollUtil.isEmpty(statuses) || CollUtil.isEmpty(postIds)) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmRecruitCandidateDO>()
                .in(HrmRecruitCandidateDO::getStatus, statuses)
                .in(HrmRecruitCandidateDO::getPostId, postIds)
                .lt(HrmRecruitCandidateDO::getStatusUpdateTime, statusUpdateTime)
                .orderByDesc(HrmRecruitCandidateDO::getId));
    }

    default Map<Integer, Long> selectCountMapByStatus(HrmRecruitCandidatePageReqVO reqVO,
                                                       Collection<Long> postIds) {
        if (CollUtil.isEmpty(postIds)) {
            return Collections.emptyMap();
        }
        QueryWrapperX<HrmRecruitCandidateDO> query = buildQueryWrapper(reqVO, postIds);
        query.select("status", "COUNT(id) AS count").groupBy("status");
        return CollectionUtils.convertMap(selectMaps(query),
                record -> MapUtil.getInt(record, "status"),
                record -> MapUtil.getLong(record, "count"));
    }

    default int updateChannelIdByChannelId(Long channelId, Long newChannelId) {
        return update(new LambdaUpdateWrapper<HrmRecruitCandidateDO>()
                .eq(HrmRecruitCandidateDO::getChannelId, channelId)
                .set(HrmRecruitCandidateDO::getChannelId, newChannelId));
    }

    default int updateRecruitCandidate(HrmRecruitCandidateDO updateObj) {
        return update(new HrmRecruitCandidateDO(), new LambdaUpdateWrapper<HrmRecruitCandidateDO>()
                .set(HrmRecruitCandidateDO::getName, updateObj.getName())
                .set(HrmRecruitCandidateDO::getMobile, updateObj.getMobile())
                .set(HrmRecruitCandidateDO::getSex, updateObj.getSex())
                .set(HrmRecruitCandidateDO::getAge, updateObj.getAge())
                .set(HrmRecruitCandidateDO::getEmail, updateObj.getEmail())
                .set(HrmRecruitCandidateDO::getPostId, updateObj.getPostId())
                .set(HrmRecruitCandidateDO::getStageNumber, updateObj.getStageNumber())
                .set(HrmRecruitCandidateDO::getWorkTime, updateObj.getWorkTime())
                .set(HrmRecruitCandidateDO::getEducation, updateObj.getEducation())
                .set(HrmRecruitCandidateDO::getGraduateSchool, updateObj.getGraduateSchool())
                .set(HrmRecruitCandidateDO::getLatestWorkPlace, updateObj.getLatestWorkPlace())
                .set(HrmRecruitCandidateDO::getChannelId, updateObj.getChannelId())
                .set(HrmRecruitCandidateDO::getRemark, updateObj.getRemark())
                .set(HrmRecruitCandidateDO::getResumeUrl, updateObj.getResumeUrl())
                .eq(HrmRecruitCandidateDO::getId, updateObj.getId()));
    }

    default Map<Long, Long> selectCountMapByPostIdsAndStatus(Collection<Long> postIds, Integer status) {
        if (CollUtil.isEmpty(postIds)) {
            return Collections.emptyMap();
        }
        List<Map<String, Object>> result = selectMaps(new QueryWrapperX<HrmRecruitCandidateDO>()
                .select("post_id AS postId", "COUNT(id) AS count")
                .in("post_id", postIds)
                .eq("status", status)
                .groupBy("post_id"));
        return CollectionUtils.convertMap(result,
                record -> MapUtil.getLong(record, "postId"),
                record -> MapUtil.getLong(record, "count"));
    }

    private QueryWrapperX<HrmRecruitCandidateDO> buildQueryWrapper(HrmRecruitCandidatePageReqVO reqVO,
                                                                    Collection<Long> postIds) {
        QueryWrapperX<HrmRecruitCandidateDO> query = new QueryWrapperX<HrmRecruitCandidateDO>()
                .in("post_id", postIds)
                .eqIfPresent("post_id", reqVO.getPostId())
                .eqIfPresent("sex", reqVO.getSex())
                .geIfPresent("age", reqVO.getMinAge())
                .leIfPresent("age", reqVO.getMaxAge())
                .geIfPresent("work_time", reqVO.getMinWorkTime())
                .leIfPresent("work_time", reqVO.getMaxWorkTime())
                .eqIfPresent("education", reqVO.getEducation())
                .likeIfPresent("graduate_school", reqVO.getGraduateSchool())
                .likeIfPresent("latest_work_place", reqVO.getLatestWorkPlace())
                .eqIfPresent("channel_id", reqVO.getChannelId())
                .eqIfPresent("creator", reqVO.getCreator())
                .betweenIfPresent("create_time", reqVO.getCreateTime());
        if (StrUtil.isNotBlank(reqVO.getSearch())) {
            query.and(wrapper -> wrapper.like("name", reqVO.getSearch())
                    .or().like("mobile", reqVO.getSearch())
                    .or().like("email", reqVO.getSearch()));
        }
        if (reqVO.getInterviewEmployeeId() != null) {
            // 面试是一对多关系，使用 EXISTS 避免 JOIN 导致候选人分页和统计重复。
            query.apply("EXISTS (SELECT 1 FROM hrm_recruit_interview interview"
                            + " WHERE interview.candidate_id = hrm_recruit_candidate.id"
                            + " AND interview.deleted = 0"
                            + " AND (interview.interview_employee_id = {0}"
                            + " OR " + MyBatisUtils.findInSet("interview.other_interview_employee_ids") + "))",
                    reqVO.getInterviewEmployeeId());
        }
        LocalDateTime[] interviewTime = reqVO.getInterviewTime();
        if (interviewTime != null && interviewTime.length > 0) {
            LocalDateTime beginTime = interviewTime[0];
            LocalDateTime endTime = interviewTime.length > 1 ? interviewTime[1] : null;
            if (beginTime != null && endTime != null) {
                query.apply("EXISTS (SELECT 1 FROM hrm_recruit_interview interview"
                                + " WHERE interview.candidate_id = hrm_recruit_candidate.id"
                                + " AND interview.deleted = 0 AND interview.interview_time BETWEEN {0} AND {1})",
                        beginTime, endTime);
            } else if (beginTime != null) {
                query.apply("EXISTS (SELECT 1 FROM hrm_recruit_interview interview"
                                + " WHERE interview.candidate_id = hrm_recruit_candidate.id"
                                + " AND interview.deleted = 0 AND interview.interview_time >= {0})", beginTime);
            } else if (endTime != null) {
                query.apply("EXISTS (SELECT 1 FROM hrm_recruit_interview interview"
                                + " WHERE interview.candidate_id = hrm_recruit_candidate.id"
                                + " AND interview.deleted = 0 AND interview.interview_time <= {0})", endTime);
            }
        }
        return query;
    }

}
