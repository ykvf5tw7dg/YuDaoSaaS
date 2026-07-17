package cn.iocoder.yudao.module.hrm.dal.mysql.recruit;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmRecruitInterviewMapper extends BaseMapperX<HrmRecruitInterviewDO> {

    default List<HrmRecruitInterviewDO> selectListByCandidateId(Long candidateId) {
        return selectList(new LambdaQueryWrapperX<HrmRecruitInterviewDO>()
                .eq(HrmRecruitInterviewDO::getCandidateId, candidateId)
                .orderByDesc(HrmRecruitInterviewDO::getStageNumber)
                .orderByDesc(HrmRecruitInterviewDO::getId));
    }

    default HrmRecruitInterviewDO selectLatestByCandidateId(Long candidateId) {
        return selectOne(new LambdaQueryWrapperX<HrmRecruitInterviewDO>()
                .eq(HrmRecruitInterviewDO::getCandidateId, candidateId)
                .orderByDesc(HrmRecruitInterviewDO::getStageNumber)
                .orderByDesc(HrmRecruitInterviewDO::getId)
                .last("LIMIT 1"));
    }

    default void deleteByCandidateId(Long candidateId) {
        delete(new LambdaQueryWrapperX<HrmRecruitInterviewDO>()
                .eq(HrmRecruitInterviewDO::getCandidateId, candidateId));
    }

    default List<HrmRecruitInterviewDO> selectListByCandidateIds(Collection<Long> candidateIds) {
        return selectList(new LambdaQueryWrapperX<HrmRecruitInterviewDO>()
                .in(HrmRecruitInterviewDO::getCandidateId, candidateIds)
                .orderByAsc(HrmRecruitInterviewDO::getCandidateId)
                .orderByDesc(HrmRecruitInterviewDO::getStageNumber)
                .orderByDesc(HrmRecruitInterviewDO::getId));
    }

}
