package cn.iocoder.yudao.module.hrm.dal.mysql.recruit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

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

    default List<HrmRecruitCandidateDO> selectListByStatusAndStatusUpdateTimeBefore(
            Integer status, LocalDateTime statusUpdateTime) {
        return selectList(new LambdaQueryWrapperX<HrmRecruitCandidateDO>()
                .eq(HrmRecruitCandidateDO::getStatus, status)
                .lt(HrmRecruitCandidateDO::getStatusUpdateTime, statusUpdateTime)
                .orderByDesc(HrmRecruitCandidateDO::getId));
    }

}
