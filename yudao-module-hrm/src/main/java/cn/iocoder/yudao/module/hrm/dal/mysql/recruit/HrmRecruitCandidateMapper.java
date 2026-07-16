package cn.iocoder.yudao.module.hrm.dal.mysql.recruit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.QueryWrapperX;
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

    default PageResult<HrmRecruitCandidateDO> selectPage(HrmRecruitCandidatePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmRecruitCandidateDO>()
                .likeIfPresent(HrmRecruitCandidateDO::getName, reqVO.getName())
                .likeIfPresent(HrmRecruitCandidateDO::getMobile, reqVO.getMobile())
                .eqIfPresent(HrmRecruitCandidateDO::getPostId, reqVO.getPostId())
                .eqIfPresent(HrmRecruitCandidateDO::getChannelId, reqVO.getChannelId())
                .eqIfPresent(HrmRecruitCandidateDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(HrmRecruitCandidateDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(HrmRecruitCandidateDO::getId));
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

}
