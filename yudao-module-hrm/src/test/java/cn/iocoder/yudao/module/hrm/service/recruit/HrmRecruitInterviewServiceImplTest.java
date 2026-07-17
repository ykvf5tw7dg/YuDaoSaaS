package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewResultReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitInterviewMapper;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitInterviewResultEnum;
import jakarta.annotation.Resource;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_INTERVIEW_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * {@link HrmRecruitInterviewServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(HrmRecruitInterviewServiceImpl.class)
public class HrmRecruitInterviewServiceImplTest extends BaseDbUnitTest {

    @Resource
    private HrmRecruitInterviewServiceImpl recruitInterviewService;

    @Resource
    private HrmRecruitInterviewMapper recruitInterviewMapper;

    @MockitoBean
    private HrmRecruitCandidateService recruitCandidateService;

    @Test
    public void testCreateRecruitInterview_success() {
        Long candidateId = 1L;
        HrmRecruitInterviewDO firstInterview = createInterview(candidateId, 1,
                HrmRecruitInterviewResultEnum.PASS.getResult());
        HrmRecruitInterviewSaveReqVO createReqVO = createInterviewReqVO(candidateId);
        when(recruitCandidateService.validateRecruitCandidateExists(candidateId))
                .thenReturn(new HrmRecruitCandidateDO().setId(candidateId));

        Long interviewId = recruitInterviewService.createRecruitInterview(createReqVO);

        assertNotNull(interviewId);
        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(interviewId);
        assertPojoEquals(createReqVO, interview, "id", "stageNumber", "result");
        assertEquals(firstInterview.getStageNumber() + 1, interview.getStageNumber());
        assertEquals(HrmRecruitInterviewResultEnum.UNFINISHED.getResult(), interview.getResult());
        verify(recruitCandidateService).validateRecruitCandidateExists(candidateId);
        verify(recruitCandidateService).updateRecruitCandidateInterview(candidateId, 2);
    }

    @Test
    public void testUpdateRecruitInterview_success() {
        HrmRecruitInterviewDO dbInterview = createInterview(1L, 1,
                HrmRecruitInterviewResultEnum.UNFINISHED.getResult());
        HrmRecruitInterviewSaveReqVO updateReqVO = createInterviewReqVO(2L);
        updateReqVO.setId(dbInterview.getId());
        updateReqVO.setType(3);
        updateReqVO.setStageNumber(2);

        recruitInterviewService.updateRecruitInterview(updateReqVO);

        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(dbInterview.getId());
        assertPojoEquals(updateReqVO, interview);
        verify(recruitCandidateService).validateRecruitCandidateExists(1L);
        verify(recruitCandidateService).validateRecruitCandidateExists(2L);
    }

    @Test
    public void testDeleteRecruitInterview_success() {
        HrmRecruitInterviewDO dbInterview = createInterview(1L, 1,
                HrmRecruitInterviewResultEnum.UNFINISHED.getResult());

        recruitInterviewService.deleteRecruitInterview(dbInterview.getId());

        assertNull(recruitInterviewMapper.selectById(dbInterview.getId()));
        verify(recruitCandidateService).validateRecruitCandidateExists(1L);
    }

    @Test
    public void testDeleteRecruitInterview_notExists() {
        assertServiceException(() -> recruitInterviewService.deleteRecruitInterview(Long.MAX_VALUE),
                RECRUIT_INTERVIEW_NOT_EXISTS);
    }

    @Test
    public void testGetRecruitInterviewListByCandidateId() {
        HrmRecruitInterviewDO firstInterview = createInterview(1L, 1,
                HrmRecruitInterviewResultEnum.PASS.getResult());
        HrmRecruitInterviewDO secondInterview = createInterview(1L, 2,
                HrmRecruitInterviewResultEnum.UNFINISHED.getResult());
        createInterview(2L, 1, HrmRecruitInterviewResultEnum.UNFINISHED.getResult());

        List<HrmRecruitInterviewDO> list = recruitInterviewService.getRecruitInterviewListByCandidateId(1L);

        assertEquals(List.of(secondInterview.getId(), firstInterview.getId()),
                list.stream().map(HrmRecruitInterviewDO::getId).toList());
        verify(recruitCandidateService).validateRecruitCandidateExists(1L);
    }

    @Test
    public void testSetRecruitInterviewResult_pass() {
        HrmRecruitInterviewDO dbInterview = createInterview(1L, 1,
                HrmRecruitInterviewResultEnum.UNFINISHED.getResult());
        HrmRecruitInterviewResultReqVO reqVO = new HrmRecruitInterviewResultReqVO();
        reqVO.setId(dbInterview.getId());
        reqVO.setResult(HrmRecruitInterviewResultEnum.PASS.getResult());
        reqVO.setEvaluate("基础扎实");

        recruitInterviewService.setRecruitInterviewResult(reqVO);

        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(dbInterview.getId());
        assertEquals(HrmRecruitInterviewResultEnum.PASS.getResult(), interview.getResult());
        assertEquals("基础扎实", interview.getEvaluate());
        verify(recruitCandidateService).validateRecruitCandidateExists(1L);
        ArgumentCaptor<HrmRecruitCandidateUpdateStatusReqVO> statusCaptor =
                ArgumentCaptor.forClass(HrmRecruitCandidateUpdateStatusReqVO.class);
        verify(recruitCandidateService).updateRecruitCandidateStatus(statusCaptor.capture());
        assertEquals(1L, statusCaptor.getValue().getId());
        assertEquals(HrmRecruitCandidateStatusEnum.INTERVIEW_PASS.getStatus(),
                statusCaptor.getValue().getStatus());
    }

    @Test
    public void testSetRecruitInterviewResult_cancel() {
        HrmRecruitInterviewDO dbInterview = createInterview(1L, 1,
                HrmRecruitInterviewResultEnum.UNFINISHED.getResult());
        HrmRecruitInterviewResultReqVO reqVO = new HrmRecruitInterviewResultReqVO();
        reqVO.setId(dbInterview.getId());
        reqVO.setResult(HrmRecruitInterviewResultEnum.CANCEL.getResult());
        reqVO.setCancelReason("候选人取消");

        recruitInterviewService.setRecruitInterviewResult(reqVO);

        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(dbInterview.getId());
        assertEquals(HrmRecruitInterviewResultEnum.CANCEL.getResult(), interview.getResult());
        assertEquals("候选人取消", interview.getCancelReason());
        verify(recruitCandidateService).validateRecruitCandidateExists(1L);
        verify(recruitCandidateService, never()).updateRecruitCandidateStatus(any());
    }

    @Test
    public void testSetRecruitInterviewResult_textTooLong() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        HrmRecruitInterviewResultReqVO reqVO = new HrmRecruitInterviewResultReqVO();
        reqVO.setId(1L);
        reqVO.setResult(HrmRecruitInterviewResultEnum.PASS.getResult());
        reqVO.setEvaluate("a".repeat(255));
        reqVO.setCancelReason("b".repeat(255));
        assertTrue(validator.validate(reqVO).isEmpty());

        reqVO.setEvaluate("a".repeat(256));
        reqVO.setCancelReason("b".repeat(256));
        assertEquals(2, validator.validate(reqVO).size());
    }

    private HrmRecruitInterviewDO createInterview(Long candidateId, Integer stageNumber, Integer result) {
        HrmRecruitInterviewDO interview = new HrmRecruitInterviewDO()
                .setCandidateId(candidateId)
                .setType(2)
                .setStageNumber(stageNumber)
                .setInterviewEmployeeId(10L)
                .setInterviewTime(LocalDateTime.of(2026, 7, 10, 14, 30))
                .setResult(result);
        recruitInterviewMapper.insert(interview);
        return interview;
    }

    private HrmRecruitInterviewSaveReqVO createInterviewReqVO(Long candidateId) {
        HrmRecruitInterviewSaveReqVO reqVO = new HrmRecruitInterviewSaveReqVO();
        reqVO.setCandidateId(candidateId);
        reqVO.setType(2);
        reqVO.setInterviewEmployeeId(10L);
        reqVO.setOtherInterviewEmployeeIds(List.of(11L, 12L));
        reqVO.setInterviewTime(LocalDateTime.of(2026, 7, 10, 14, 30));
        reqVO.setAddress("线上会议室");
        return reqVO;
    }

}
