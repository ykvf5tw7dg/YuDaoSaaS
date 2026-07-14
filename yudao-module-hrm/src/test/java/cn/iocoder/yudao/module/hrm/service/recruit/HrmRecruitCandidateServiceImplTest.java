package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateBatchChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateBatchStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEliminateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEntryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateStatusReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitCandidateMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitChannelMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitInterviewMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitPostMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitInterviewResultEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitPostStatusEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import jakarta.annotation.Resource;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CANDIDATE_CONVERTED;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CANDIDATE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * {@link HrmRecruitCandidateServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(HrmRecruitCandidateServiceImpl.class)
public class HrmRecruitCandidateServiceImplTest extends BaseDbUnitTest {

    @Resource
    private HrmRecruitCandidateServiceImpl recruitCandidateService;

    @Resource
    private HrmRecruitCandidateMapper recruitCandidateMapper;
    @Resource
    private HrmRecruitInterviewMapper recruitInterviewMapper;
    @Resource
    private HrmRecruitPostMapper recruitPostMapper;
    @Resource
    private HrmRecruitChannelMapper recruitChannelMapper;
    @Resource
    private HrmEmployeeMapper employeeMapper;

    @MockitoBean
    private HrmEmployeeService employeeService;

    @Test
    public void testCreateRecruitCandidate_success() {
        HrmRecruitPostDO post = createPost("Java 开发工程师");
        HrmRecruitChannelDO channel = createChannel("BOSS 直聘");
        HrmRecruitCandidateSaveReqVO createReqVO = createCandidateReqVO(post.getId(), channel.getId());

        Long candidateId = recruitCandidateService.createRecruitCandidate(createReqVO);

        assertNotNull(candidateId);
        HrmRecruitCandidateDO candidate = recruitCandidateMapper.selectById(candidateId);
        assertPojoEquals(createReqVO, candidate, "id", "status", "statusUpdateTime");
        assertEquals(HrmRecruitCandidateStatusEnum.NEW.getStatus(), candidate.getStatus());
        assertNotNull(candidate.getStatusUpdateTime());
    }

    @Test
    public void testCreateRecruitCandidate_stageNumberRequired() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        HrmRecruitCandidateSaveReqVO reqVO = createCandidateReqVO(1L, 1L);
        reqVO.setStageNumber(null);

        assertEquals(1, validator.validate(reqVO).size());

        reqVO.setStageNumber(0);
        assertTrue(validator.validate(reqVO).isEmpty());
    }

    @Test
    public void testUpdateRecruitCandidateStatus_success() {
        HrmRecruitCandidateDO firstCandidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateDO secondCandidate = createCandidate("李四", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateStatusReqVO statusReqVO = new HrmRecruitCandidateStatusReqVO();
        statusReqVO.setId(firstCandidate.getId());
        statusReqVO.setStatus(HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus());
        recruitCandidateService.updateRecruitCandidateStatus(statusReqVO);

        HrmRecruitCandidateBatchStatusReqVO batchReqVO = new HrmRecruitCandidateBatchStatusReqVO();
        batchReqVO.setIds(List.of(firstCandidate.getId(), secondCandidate.getId()));
        batchReqVO.setStatus(HrmRecruitCandidateStatusEnum.OFFER_SENT.getStatus());
        recruitCandidateService.batchUpdateRecruitCandidateStatus(batchReqVO);

        assertEquals(HrmRecruitCandidateStatusEnum.OFFER_SENT.getStatus(),
                recruitCandidateMapper.selectById(firstCandidate.getId()).getStatus());
        assertEquals(HrmRecruitCandidateStatusEnum.OFFER_SENT.getStatus(),
                recruitCandidateMapper.selectById(secondCandidate.getId()).getStatus());
    }

    @Test
    public void testUpdateRecruitCandidatePostAndChannel_success() {
        HrmRecruitCandidateDO firstCandidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateDO secondCandidate = createCandidate("李四", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitPostDO post = createPost("产品经理");
        HrmRecruitChannelDO channel = createChannel("猎聘网");
        HrmRecruitCandidatePostReqVO postReqVO = new HrmRecruitCandidatePostReqVO();
        postReqVO.setId(firstCandidate.getId());
        postReqVO.setPostId(post.getId());
        recruitCandidateService.updateRecruitCandidatePost(postReqVO);

        HrmRecruitCandidateBatchChannelReqVO channelReqVO = new HrmRecruitCandidateBatchChannelReqVO();
        channelReqVO.setIds(List.of(firstCandidate.getId(), secondCandidate.getId()));
        channelReqVO.setChannelId(channel.getId());
        recruitCandidateService.batchUpdateRecruitCandidateChannel(channelReqVO);

        assertEquals(post.getId(), recruitCandidateMapper.selectById(firstCandidate.getId()).getPostId());
        assertEquals(channel.getId(), recruitCandidateMapper.selectById(firstCandidate.getId()).getChannelId());
        assertEquals(channel.getId(), recruitCandidateMapper.selectById(secondCandidate.getId()).getChannelId());
    }

    @Test
    public void testGetCleanRecruitCandidateIds() {
        HrmRecruitCandidateDO expiredCandidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(), LocalDateTime.now().minusDays(5));
        createCandidate("李四", null, null, HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(),
                LocalDateTime.now().minusDays(1));
        createCandidate("王五", null, null, HrmRecruitCandidateStatusEnum.NEW.getStatus(),
                LocalDateTime.now().minusDays(5));

        List<Long> candidateIds = recruitCandidateService.getCleanRecruitCandidateIds(
                HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(), 3);

        assertEquals(List.of(expiredCandidate.getId()), candidateIds);
    }

    @Test
    public void testEliminateRecruitCandidate_success() {
        HrmRecruitCandidateDO dbCandidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateEliminateReqVO reqVO = new HrmRecruitCandidateEliminateReqVO();
        reqVO.setId(dbCandidate.getId());
        reqVO.setEliminate("薪资不匹配");
        reqVO.setRemark("候选人期望过高");

        recruitCandidateService.eliminateRecruitCandidate(reqVO);

        HrmRecruitCandidateDO candidate = recruitCandidateMapper.selectById(dbCandidate.getId());
        assertEquals(HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus(), candidate.getStatus());
        assertEquals("薪资不匹配", candidate.getEliminate());
        assertEquals("候选人期望过高", candidate.getRemark());
    }

    @Test
    public void testDeleteRecruitCandidateList_success() {
        HrmRecruitCandidateDO firstCandidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateDO secondCandidate = createCandidate("李四", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        createInterview(firstCandidate.getId());
        createInterview(secondCandidate.getId());

        recruitCandidateService.deleteRecruitCandidateList(List.of(firstCandidate.getId(), secondCandidate.getId()));

        assertNull(recruitCandidateMapper.selectById(firstCandidate.getId()));
        assertNull(recruitCandidateMapper.selectById(secondCandidate.getId()));
        assertTrue(recruitInterviewMapper.selectListByCandidateId(firstCandidate.getId()).isEmpty());
        assertTrue(recruitInterviewMapper.selectListByCandidateId(secondCandidate.getId()).isEmpty());
    }

    @Test
    public void testDeleteRecruitCandidateList_notExists() {
        HrmRecruitCandidateDO dbCandidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());

        assertServiceException(() -> recruitCandidateService.deleteRecruitCandidateList(
                List.of(dbCandidate.getId(), Long.MAX_VALUE)), RECRUIT_CANDIDATE_NOT_EXISTS);
        assertNotNull(recruitCandidateMapper.selectById(dbCandidate.getId()));
    }

    @Test
    public void testConvertRecruitCandidateToEmployee_success() {
        HrmRecruitPostDO post = createPost("Java 开发工程师");
        HrmRecruitChannelDO channel = createChannel("内推");
        HrmRecruitCandidateDO candidate = createCandidate("张三", post.getId(), channel.getId(),
                HrmRecruitCandidateStatusEnum.OFFER_SENT.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateEntryReqVO reqVO = createEntryReqVO(candidate.getId());
        when(employeeService.createEmployee(any())).thenReturn(100L);

        Long employeeId = recruitCandidateService.convertRecruitCandidateToEmployee(reqVO);

        assertEquals(100L, employeeId);
        ArgumentCaptor<HrmEmployeeSaveReqVO> employeeCaptor = ArgumentCaptor.forClass(HrmEmployeeSaveReqVO.class);
        verify(employeeService).createEmployee(employeeCaptor.capture());
        HrmEmployeeSaveReqVO employeeReqVO = employeeCaptor.getValue();
        assertEquals("张三", employeeReqVO.getEmployeeName());
        assertEquals("HRM-CAND-001", employeeReqVO.getJobNumber());
        assertEquals(100L, employeeReqVO.getDeptId());
        assertEquals("Java 开发工程师", employeeReqVO.getPostName());
        assertEquals("上海", employeeReqVO.getWorkCity());
        assertEquals(channel.getId(), employeeReqVO.getChannelId());
        assertEquals(candidate.getId(), employeeReqVO.getCandidateId());
        HrmRecruitCandidateDO updatedCandidate = recruitCandidateMapper.selectById(candidate.getId());
        assertEquals(HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus(), updatedCandidate.getStatus());
        assertEquals(LocalDateTime.of(2026, 8, 1, 0, 0), updatedCandidate.getEntryTime());
    }

    @Test
    public void testConvertRecruitCandidateToEmployee_converted() {
        HrmRecruitCandidateDO candidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.OFFER_SENT.getStatus(), LocalDateTime.now());
        HrmEmployeeDO employee = new HrmEmployeeDO()
                .setEmployeeName("张三")
                .setCandidateId(candidate.getId());
        employeeMapper.insert(employee);
        HrmRecruitCandidateEntryReqVO reqVO = createEntryReqVO(candidate.getId());

        assertServiceException(() -> recruitCandidateService.convertRecruitCandidateToEmployee(reqVO),
                EMPLOYEE_CANDIDATE_CONVERTED);
        verify(employeeService, never()).createEmployee(any());
    }

    private HrmRecruitPostDO createPost(String postName) {
        HrmRecruitPostDO post = new HrmRecruitPostDO()
                .setPostName(postName)
                .setDeptId(100L)
                .setCity("上海")
                .setRecruitNum(2)
                .setStatus(HrmRecruitPostStatusEnum.ENABLED.getStatus());
        recruitPostMapper.insert(post);
        return post;
    }

    private HrmRecruitChannelDO createChannel(String name) {
        HrmRecruitChannelDO channel = new HrmRecruitChannelDO()
                .setName(name)
                .setSort(1)
                .setSystemFlag(Boolean.FALSE)
                .setStatus(0);
        recruitChannelMapper.insert(channel);
        return channel;
    }

    private HrmRecruitCandidateDO createCandidate(String name, Long postId, Long channelId, Integer status,
                                                    LocalDateTime statusUpdateTime) {
        HrmRecruitCandidateDO candidate = new HrmRecruitCandidateDO()
                .setName(name)
                .setMobile("15601691300")
                .setSex(1)
                .setAge(28)
                .setEducation(5)
                .setPostId(postId)
                .setChannelId(channelId)
                .setStageNumber(0)
                .setStatus(status)
                .setStatusUpdateTime(statusUpdateTime);
        recruitCandidateMapper.insert(candidate);
        return candidate;
    }

    private void createInterview(Long candidateId) {
        recruitInterviewMapper.insert(new HrmRecruitInterviewDO()
                .setCandidateId(candidateId)
                .setStageNumber(1)
                .setResult(HrmRecruitInterviewResultEnum.UNFINISHED.getResult()));
    }

    private HrmRecruitCandidateSaveReqVO createCandidateReqVO(Long postId, Long channelId) {
        HrmRecruitCandidateSaveReqVO reqVO = new HrmRecruitCandidateSaveReqVO();
        reqVO.setName("张三");
        reqVO.setMobile("15601691300");
        reqVO.setSex(1);
        reqVO.setAge(28);
        reqVO.setEmail("candidate@example.com");
        reqVO.setPostId(postId);
        reqVO.setStageNumber(0);
        reqVO.setWorkTime(5);
        reqVO.setEducation(5);
        reqVO.setGraduateSchool("浙江大学");
        reqVO.setLatestWorkPlace("某科技公司");
        reqVO.setChannelId(channelId);
        reqVO.setRemark("沟通意向强");
        reqVO.setResumeUrl("https://example.com/resume.pdf");
        return reqVO;
    }

    private HrmRecruitCandidateEntryReqVO createEntryReqVO(Long candidateId) {
        HrmRecruitCandidateEntryReqVO reqVO = new HrmRecruitCandidateEntryReqVO();
        reqVO.setId(candidateId);
        reqVO.setJobNumber("HRM-CAND-001");
        reqVO.setEntryDate(LocalDate.of(2026, 8, 1));
        reqVO.setEntryStatus(HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus());
        reqVO.setEmployeeStatus(2);
        reqVO.setEmploymentForm(1);
        reqVO.setProbation(6);
        return reqVO;
    }

}
