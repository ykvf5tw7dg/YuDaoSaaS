package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.util.collection.ArrayUtils;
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
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.*;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_INTERVIEW_NOT_EXISTS;
import static java.util.Arrays.asList;
import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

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
        // mock 数据
        Long candidateId = randomLongId();
        HrmRecruitInterviewDO firstInterview = randomRecruitInterviewDO(o -> o
                .setCandidateId(candidateId).setStageNumber(1)
                .setResult(HrmRecruitInterviewResultEnum.PASS.getResult()));
        recruitInterviewMapper.insert(firstInterview);
        // 准备参数
        HrmRecruitInterviewSaveReqVO reqVO = randomRecruitInterviewSaveReqVO(o -> o
                .setCandidateId(candidateId).setStageNumber(null));
        // mock 方法
        when(recruitCandidateService.validateRecruitCandidateExists(eq(candidateId)))
                .thenReturn(randomPojo(HrmRecruitCandidateDO.class, o -> o.setId(candidateId)));

        // 调用
        Long interviewId = recruitInterviewService.createRecruitInterview(reqVO);

        // 断言
        assertNotNull(interviewId);
        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(interviewId);
        assertPojoEquals(reqVO, interview, "id", "stageNumber");
        assertEquals(firstInterview.getStageNumber() + 1, interview.getStageNumber());
        assertEquals(HrmRecruitInterviewResultEnum.UNFINISHED.getResult(), interview.getResult());
        verify(recruitCandidateService).updateRecruitCandidateInterview(candidateId, 2);
    }

    @Test
    public void testUpdateRecruitInterview_success() {
        // mock 数据
        HrmRecruitInterviewDO dbInterview = randomRecruitInterviewDO();
        recruitInterviewMapper.insert(dbInterview);
        // 准备参数
        Long newCandidateId = randomLongId();
        HrmRecruitInterviewSaveReqVO reqVO = randomRecruitInterviewSaveReqVO(o -> o
                .setId(dbInterview.getId()).setCandidateId(newCandidateId).setStageNumber(randomInteger()));

        // 调用
        recruitInterviewService.updateRecruitInterview(reqVO);

        // 断言
        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(dbInterview.getId());
        assertPojoEquals(reqVO, interview);
        verify(recruitCandidateService).validateRecruitCandidateExists(dbInterview.getCandidateId());
        verify(recruitCandidateService).validateRecruitCandidateExists(newCandidateId);
    }

    @Test
    public void testDeleteRecruitInterview_success() {
        // mock 数据
        HrmRecruitInterviewDO dbInterview = randomRecruitInterviewDO();
        recruitInterviewMapper.insert(dbInterview);

        // 调用
        recruitInterviewService.deleteRecruitInterview(dbInterview.getId());

        // 断言
        assertNull(recruitInterviewMapper.selectById(dbInterview.getId()));
        verify(recruitCandidateService).validateRecruitCandidateExists(dbInterview.getCandidateId());
    }

    @Test
    public void testDeleteRecruitInterview_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用，并断言异常
        assertServiceException(() -> recruitInterviewService.deleteRecruitInterview(id),
                RECRUIT_INTERVIEW_NOT_EXISTS);
        verifyNoInteractions(recruitCandidateService);
    }

    @Test
    public void testGetRecruitInterview() {
        // mock 数据
        HrmRecruitInterviewDO dbInterview = randomRecruitInterviewDO();
        recruitInterviewMapper.insert(dbInterview);

        // 调用
        HrmRecruitInterviewDO interview = recruitInterviewService.getRecruitInterview(dbInterview.getId());

        // 断言
        assertPojoEquals(dbInterview, interview);
        verify(recruitCandidateService).validateRecruitCandidateExists(dbInterview.getCandidateId());
    }

    @Test
    public void testGetRecruitInterviewListByCandidateId() {
        // mock 数据
        Long candidateId = randomLongId();
        HrmRecruitInterviewDO firstInterview = randomRecruitInterviewDO(o -> o
                .setCandidateId(candidateId).setStageNumber(1));
        recruitInterviewMapper.insert(firstInterview);
        HrmRecruitInterviewDO secondInterview = randomRecruitInterviewDO(o -> o
                .setCandidateId(candidateId).setStageNumber(2));
        recruitInterviewMapper.insert(secondInterview);
        // 测试 candidateId 不匹配
        recruitInterviewMapper.insert(randomRecruitInterviewDO());

        // 调用
        List<HrmRecruitInterviewDO> interviews = recruitInterviewService
                .getRecruitInterviewListByCandidateId(candidateId);

        // 断言
        assertEquals(asList(secondInterview.getId(), firstInterview.getId()),
                convertList(interviews, HrmRecruitInterviewDO::getId));
        verify(recruitCandidateService).validateRecruitCandidateExists(candidateId);
    }

    @Test
    public void testGetLatestRecruitInterviewMapByCandidateIds() {
        // mock 数据
        Long firstCandidateId = randomLongId();
        HrmRecruitInterviewDO historyInterview = randomRecruitInterviewDO(o -> o
                .setCandidateId(firstCandidateId).setStageNumber(1));
        recruitInterviewMapper.insert(historyInterview);
        HrmRecruitInterviewDO latestInterview = randomRecruitInterviewDO(o -> o
                .setCandidateId(firstCandidateId).setStageNumber(2));
        recruitInterviewMapper.insert(latestInterview);
        Long secondCandidateId = randomLongId();
        HrmRecruitInterviewDO secondInterview = randomRecruitInterviewDO(o -> o
                .setCandidateId(secondCandidateId).setStageNumber(1));
        recruitInterviewMapper.insert(secondInterview);

        // 调用
        Map<Long, HrmRecruitInterviewDO> interviewMap = recruitInterviewService
                .getLatestRecruitInterviewMapByCandidateIds(asList(firstCandidateId, secondCandidateId));

        // 断言
        assertEquals(2, interviewMap.size());
        assertPojoEquals(latestInterview, interviewMap.get(firstCandidateId));
        assertPojoEquals(secondInterview, interviewMap.get(secondCandidateId));
    }

    @Test
    public void testGetLatestRecruitInterviewMapByCandidateIds_empty() {
        // 调用
        Map<Long, HrmRecruitInterviewDO> interviewMap = recruitInterviewService
                .getLatestRecruitInterviewMapByCandidateIds(emptyList());

        // 断言
        assertTrue(interviewMap.isEmpty());
    }

    @Test
    public void testDeleteRecruitInterviewByCandidateId() {
        // mock 数据
        Long candidateId = randomLongId();
        HrmRecruitInterviewDO firstInterview = randomRecruitInterviewDO(o -> o.setCandidateId(candidateId));
        recruitInterviewMapper.insert(firstInterview);
        HrmRecruitInterviewDO secondInterview = randomRecruitInterviewDO(o -> o.setCandidateId(candidateId));
        recruitInterviewMapper.insert(secondInterview);
        // 测试 candidateId 不匹配
        HrmRecruitInterviewDO retainedInterview = randomRecruitInterviewDO();
        recruitInterviewMapper.insert(retainedInterview);

        // 调用
        recruitInterviewService.deleteRecruitInterviewByCandidateId(candidateId);

        // 断言
        assertNull(recruitInterviewMapper.selectById(firstInterview.getId()));
        assertNull(recruitInterviewMapper.selectById(secondInterview.getId()));
        assertNotNull(recruitInterviewMapper.selectById(retainedInterview.getId()));
    }

    @Test
    public void testSetRecruitInterviewResult_pass() {
        testSetRecruitInterviewResult(HrmRecruitInterviewResultEnum.PASS.getResult(),
                HrmRecruitCandidateStatusEnum.INTERVIEW_PASS.getStatus());
    }

    @Test
    public void testSetRecruitInterviewResult_notPass() {
        testSetRecruitInterviewResult(HrmRecruitInterviewResultEnum.NOT_PASS.getResult(),
                HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus());
    }

    private void testSetRecruitInterviewResult(Integer interviewResult, Integer candidateStatus) {
        // mock 数据
        HrmRecruitInterviewDO dbInterview = randomRecruitInterviewDO();
        recruitInterviewMapper.insert(dbInterview);
        // 准备参数
        HrmRecruitInterviewResultReqVO reqVO = randomPojo(HrmRecruitInterviewResultReqVO.class, o -> o
                .setId(dbInterview.getId()).setResult(interviewResult));

        // 调用
        recruitInterviewService.setRecruitInterviewResult(reqVO);

        // 断言
        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(dbInterview.getId());
        assertPojoEquals(reqVO, interview);
        ArgumentCaptor<HrmRecruitCandidateUpdateStatusReqVO> statusCaptor =
                ArgumentCaptor.forClass(HrmRecruitCandidateUpdateStatusReqVO.class);
        verify(recruitCandidateService).updateRecruitCandidateStatus(statusCaptor.capture());
        assertEquals(dbInterview.getCandidateId(), statusCaptor.getValue().getId());
        assertEquals(candidateStatus, statusCaptor.getValue().getStatus());
    }

    @Test
    public void testSetRecruitInterviewResult_cancel() {
        // mock 数据
        HrmRecruitInterviewDO dbInterview = randomRecruitInterviewDO();
        recruitInterviewMapper.insert(dbInterview);
        // 准备参数
        HrmRecruitInterviewResultReqVO reqVO = randomPojo(HrmRecruitInterviewResultReqVO.class, o -> o
                .setId(dbInterview.getId()).setResult(HrmRecruitInterviewResultEnum.CANCEL.getResult()));

        // 调用
        recruitInterviewService.setRecruitInterviewResult(reqVO);

        // 断言
        HrmRecruitInterviewDO interview = recruitInterviewMapper.selectById(dbInterview.getId());
        assertPojoEquals(reqVO, interview);
        verify(recruitCandidateService, never()).updateRecruitCandidateStatus(any());
    }

    // ========== 随机对象 ==========

    @SafeVarargs
    private static HrmRecruitInterviewDO randomRecruitInterviewDO(Consumer<HrmRecruitInterviewDO>... consumers) {
        Consumer<HrmRecruitInterviewDO> consumer = o -> o.setType(1).setStageNumber(1)
                .setOtherInterviewEmployeeIds(emptyList())
                .setResult(HrmRecruitInterviewResultEnum.UNFINISHED.getResult());
        return randomPojo(HrmRecruitInterviewDO.class, ArrayUtils.append(consumer, consumers));
    }

    @SafeVarargs
    private static HrmRecruitInterviewSaveReqVO randomRecruitInterviewSaveReqVO(
            Consumer<HrmRecruitInterviewSaveReqVO>... consumers) {
        Consumer<HrmRecruitInterviewSaveReqVO> consumer = o -> o.setId(null).setType(1).setStageNumber(null)
                .setOtherInterviewEmployeeIds(singletonList(randomLongId()));
        return randomPojo(HrmRecruitInterviewSaveReqVO.class, ArrayUtils.append(consumer, consumers));
    }

}
