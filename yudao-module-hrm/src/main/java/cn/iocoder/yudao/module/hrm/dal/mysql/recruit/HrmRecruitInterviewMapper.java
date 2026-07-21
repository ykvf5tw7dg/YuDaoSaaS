package cn.iocoder.yudao.module.hrm.dal.mysql.recruit;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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

    // TODO @AI：是不是使用 update 默认方法就行
    default int updateRecruitInterviewArrangement(HrmRecruitInterviewDO updateObj) {
        int result = updateById(updateObj);
        update(new LambdaUpdateWrapper<HrmRecruitInterviewDO>()
                .set(HrmRecruitInterviewDO::getEvaluate, null)
                .set(HrmRecruitInterviewDO::getCancelReason, null)
                .eq(HrmRecruitInterviewDO::getId, updateObj.getId()));
        return result;
    }

    // TODO @AI：是不是使用 update 默认方法就行
    default int updateRecruitInterviewResult(HrmRecruitInterviewDO updateObj) {
        return update(new LambdaUpdateWrapper<HrmRecruitInterviewDO>()
                .set(HrmRecruitInterviewDO::getResult, updateObj.getResult())
                .set(HrmRecruitInterviewDO::getEvaluate, updateObj.getEvaluate())
                .set(HrmRecruitInterviewDO::getCancelReason, updateObj.getCancelReason())
                .eq(HrmRecruitInterviewDO::getId, updateObj.getId()));
    }

}
