package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewResultReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitInterviewMapper;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitInterviewResultEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_INTERVIEW_NOT_EXISTS;

/**
 * 招聘面试 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmRecruitInterviewServiceImpl implements HrmRecruitInterviewService {

    @Resource
    private HrmRecruitInterviewMapper recruitInterviewMapper;
    @Resource
    private HrmRecruitCandidateService recruitCandidateService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createRecruitInterview(HrmRecruitInterviewSaveReqVO createReqVO) {
        // 校验候选人是否存在
        recruitCandidateService.validateRecruitCandidateExists(createReqVO.getCandidateId());

        // 创建面试记录
        HrmRecruitInterviewDO recruitInterview = BeanUtils.toBean(createReqVO, HrmRecruitInterviewDO.class);
        return createRecruitInterview(recruitInterview);
    }

    @Override
    public void updateRecruitInterview(HrmRecruitInterviewSaveReqVO updateReqVO) {
        // 校验面试记录、候选人是否存在
        HrmRecruitInterviewDO recruitInterview = validateRecruitInterviewExists(updateReqVO.getId());
        if (!Objects.equals(recruitInterview.getCandidateId(), updateReqVO.getCandidateId())) {
            recruitCandidateService.validateRecruitCandidateExists(updateReqVO.getCandidateId());
        }

        // 更新面试记录
        recruitInterviewMapper.updateById(BeanUtils.toBean(updateReqVO, HrmRecruitInterviewDO.class));
    }

    @Override
    public void deleteRecruitInterview(Long id) {
        // 校验面试记录是否存在
        validateRecruitInterviewExists(id);

        // 删除面试记录
        recruitInterviewMapper.deleteById(id);
    }

    @Override
    public HrmRecruitInterviewDO getRecruitInterview(Long id) {
        return validateRecruitInterviewExists(id);
    }

    @Override
    public List<HrmRecruitInterviewDO> getRecruitInterviewListByCandidateId(Long candidateId) {
        recruitCandidateService.validateRecruitCandidateExists(candidateId);
        return recruitInterviewMapper.selectListByCandidateId(candidateId);
    }

    @Override
    public Map<Long, HrmRecruitInterviewDO> getLatestRecruitInterviewMapByCandidateIds(Collection<Long> candidateIds) {
        if (CollUtil.isEmpty(candidateIds)) {
            return Collections.emptyMap();
        }
        Map<Long, HrmRecruitInterviewDO> interviewMap = new LinkedHashMap<>();
        recruitInterviewMapper.selectListByCandidateIds(candidateIds).forEach(interview ->
                interviewMap.putIfAbsent(interview.getCandidateId(), interview));
        return interviewMap;
    }

    @Override
    public void deleteRecruitInterviewByCandidateId(Long candidateId) {
        recruitInterviewMapper.deleteByCandidateId(candidateId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void setRecruitInterviewResult(HrmRecruitInterviewResultReqVO reqVO) {
        // 1. 校验面试记录是否存在，并更新面试结果
        HrmRecruitInterviewDO interview = validateRecruitInterviewExists(reqVO.getId());
        recruitInterviewMapper.updateById(new HrmRecruitInterviewDO()
                .setId(reqVO.getId())
                .setResult(reqVO.getResult())
                .setEvaluate(reqVO.getEvaluate())
                .setCancelReason(reqVO.getCancelReason()));

        // 2. 根据面试结果更新候选人状态
        Integer candidateStatus = null;
        if (HrmRecruitInterviewResultEnum.PASS.getResult().equals(reqVO.getResult())) {
            candidateStatus = HrmRecruitCandidateStatusEnum.INTERVIEW_PASS.getStatus();
        } else if (HrmRecruitInterviewResultEnum.NOT_PASS.getResult().equals(reqVO.getResult())) {
            candidateStatus = HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus();
        }
        if (candidateStatus != null) {
            recruitCandidateService.updateRecruitCandidateStatus(new HrmRecruitCandidateUpdateStatusReqVO()
                    .setId(interview.getCandidateId())
                    .setStatus(candidateStatus));
        }
    }

    private Long createRecruitInterview(HrmRecruitInterviewDO recruitInterview) {
        // 1. 计算面试轮次，并插入面试记录
        if (recruitInterview.getStageNumber() == null) {
            HrmRecruitInterviewDO latestInterview = recruitInterviewMapper
                    .selectLatestByCandidateId(recruitInterview.getCandidateId());
            recruitInterview.setStageNumber(latestInterview == null ? 1 : latestInterview.getStageNumber() + 1);
        }
        recruitInterview.setResult(HrmRecruitInterviewResultEnum.UNFINISHED.getResult());
        recruitInterviewMapper.insert(recruitInterview);

        // 2. 更新候选人的面试状态和轮次
        recruitCandidateService.updateRecruitCandidateInterview(
                recruitInterview.getCandidateId(), recruitInterview.getStageNumber());
        return recruitInterview.getId();
    }

    private HrmRecruitInterviewDO validateRecruitInterviewExists(Long id) {
        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(id);
        if (interview == null) {
            throw exception(RECRUIT_INTERVIEW_NOT_EXISTS);
        }
        recruitCandidateService.validateRecruitCandidateExists(interview.getCandidateId());
        return interview;
    }

}
