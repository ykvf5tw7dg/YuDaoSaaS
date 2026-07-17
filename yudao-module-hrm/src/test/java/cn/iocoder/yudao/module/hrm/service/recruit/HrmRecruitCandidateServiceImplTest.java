package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateEliminateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEntryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdatePostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateStatusReqVO;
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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CANDIDATE_CONVERTED;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CANDIDATE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_POST_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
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
    @MockitoBean
    private HrmRecruitChannelService recruitChannelService;
    @MockitoBean
    private HrmRecruitPostService recruitPostService;
    @MockitoBean
    private HrmRecruitInterviewService recruitInterviewService;

    @BeforeEach
    public void setUp() {
        when(recruitPostService.validateRecruitPostExists(any())).thenAnswer(invocation -> {
            HrmRecruitPostDO post = recruitPostMapper.selectById(invocation.<Long>getArgument(0));
            if (post == null) {
                throw exception(RECRUIT_POST_NOT_EXISTS);
            }
            return post;
        });
        when(recruitPostService.getRecruitPostList()).thenAnswer(invocation -> recruitPostMapper.selectList());
        when(recruitChannelService.validateRecruitChannelExists(any())).thenAnswer(invocation -> {
            HrmRecruitChannelDO channel = recruitChannelMapper.selectById(invocation.<Long>getArgument(0));
            if (channel == null) {
                throw exception(RECRUIT_CHANNEL_NOT_EXISTS);
            }
            return channel;
        });
        when(employeeService.getEmployeeByCandidateId(any())).thenAnswer(invocation ->
                employeeMapper.selectByCandidateId(invocation.getArgument(0)));
        doAnswer(invocation -> {
            recruitInterviewMapper.deleteByCandidateId(invocation.getArgument(0));
            return null;
        }).when(recruitInterviewService).deleteRecruitInterviewByCandidateId(any());
    }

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
        verify(recruitChannelService).validateRecruitChannelExists(channel.getId());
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
    public void testUpdateRecruitCandidate_clearNullableFields() {
        HrmRecruitCandidateDO dbCandidate = createCandidate("张三", null, createChannel("内推").getId(),
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitPostDO newPost = createPost("产品经理");
        HrmRecruitCandidateSaveReqVO updateReqVO = createCandidateReqVO(newPost.getId(), null);
        updateReqVO.setId(dbCandidate.getId());
        updateReqVO.setAge(null);
        updateReqVO.setEmail(null);
        updateReqVO.setWorkTime(null);
        updateReqVO.setGraduateSchool(null);
        updateReqVO.setLatestWorkPlace(null);
        updateReqVO.setRemark(null);
        updateReqVO.setResumeUrl(null);

        recruitCandidateService.updateRecruitCandidate(updateReqVO);

        HrmRecruitCandidateDO candidate = recruitCandidateMapper.selectById(dbCandidate.getId());
        assertPojoEquals(updateReqVO, candidate, "status", "eliminate", "statusUpdateTime", "entryTime");
        assertNull(candidate.getChannelId());
    }

    @Test
    public void testGetRecruitCandidate_notExists() {
        assertNull(recruitCandidateService.getRecruitCandidate(Long.MAX_VALUE));
    }

    @Test
    public void testUpdateRecruitCandidateStatus_success() {
        HrmRecruitCandidateDO candidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateUpdateStatusReqVO statusReqVO = new HrmRecruitCandidateUpdateStatusReqVO();
        statusReqVO.setId(candidate.getId());
        statusReqVO.setStatus(HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus());

        recruitCandidateService.updateRecruitCandidateStatus(statusReqVO);

        assertEquals(HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(),
                recruitCandidateMapper.selectById(candidate.getId()).getStatus());
    }

    @Test
    public void testUpdateRecruitCandidatePostAndChannel_success() {
        HrmRecruitCandidateDO candidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitPostDO post = createPost("产品经理");
        HrmRecruitChannelDO channel = createChannel("猎聘网");
        HrmRecruitCandidateUpdatePostReqVO postReqVO = new HrmRecruitCandidateUpdatePostReqVO();
        postReqVO.setId(candidate.getId());
        postReqVO.setPostId(post.getId());
        recruitCandidateService.updateRecruitCandidatePost(postReqVO);

        HrmRecruitCandidateUpdateChannelReqVO channelReqVO = new HrmRecruitCandidateUpdateChannelReqVO();
        channelReqVO.setId(candidate.getId());
        channelReqVO.setChannelId(channel.getId());
        recruitCandidateService.updateRecruitCandidateChannel(channelReqVO);

        assertEquals(post.getId(), recruitCandidateMapper.selectById(candidate.getId()).getPostId());
        assertEquals(channel.getId(), recruitCandidateMapper.selectById(candidate.getId()).getChannelId());
    }

    @Test
    public void testUpdateRecruitCandidateChannelByChannelId() {
        HrmRecruitCandidateDO firstCandidate = createCandidate("张三", null, 10L,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateDO secondCandidate = createCandidate("李四", null, 10L,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        HrmRecruitCandidateDO retainedCandidate = createCandidate("王五", null, 30L,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());

        recruitCandidateService.updateRecruitCandidateChannelByChannelId(10L, 20L);

        assertEquals(20L, recruitCandidateMapper.selectById(firstCandidate.getId()).getChannelId());
        assertEquals(20L, recruitCandidateMapper.selectById(secondCandidate.getId()).getChannelId());
        assertEquals(30L, recruitCandidateMapper.selectById(retainedCandidate.getId()).getChannelId());
    }

    @Test
    public void testGetRecruitCandidateList() {
        HrmRecruitCandidateDO expiredCandidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(), LocalDateTime.now().minusDays(5));
        createCandidate("李四", null, null, HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(),
                LocalDateTime.now().minusDays(1));
        createCandidate("王五", null, null, HrmRecruitCandidateStatusEnum.NEW.getStatus(),
                LocalDateTime.now().minusDays(5));

        List<HrmRecruitCandidateDO> candidates = recruitCandidateService.getRecruitCandidateList(
                List.of(HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus()), LocalDateTime.now().minusDays(3));

        assertEquals(List.of(expiredCandidate.getId()), convertList(candidates, HrmRecruitCandidateDO::getId));
    }

    @Test
    public void testGetJoinedCandidateCountMap() {
        HrmRecruitPostDO javaPost = createPost("Java 开发工程师");
        HrmRecruitPostDO productPost = createPost("产品经理");
        HrmRecruitPostDO testPost = createPost("测试工程师");
        createCandidate("张三", javaPost.getId(), null, HrmRecruitCandidateStatusEnum.JOINED.getStatus(),
                LocalDateTime.now());
        createCandidate("李四", javaPost.getId(), null, HrmRecruitCandidateStatusEnum.JOINED.getStatus(),
                LocalDateTime.now());
        createCandidate("王五", javaPost.getId(), null, HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus(),
                LocalDateTime.now());
        createCandidate("赵六", productPost.getId(), null, HrmRecruitCandidateStatusEnum.JOINED.getStatus(),
                LocalDateTime.now());

        Map<Long, Long> countMap = recruitCandidateService.getJoinedCandidateCountMap(
                List.of(javaPost.getId(), productPost.getId(), testPost.getId()));

        assertEquals(2L, countMap.get(javaPost.getId()));
        assertEquals(1L, countMap.get(productPost.getId()));
        assertNull(countMap.get(testPost.getId()));
    }

    @Test
    public void testGetRecruitCandidateStatusCount() {
        HrmRecruitPostDO post = createPost("Java 开发工程师");
        HrmRecruitChannelDO targetChannel = createChannel("内推");
        HrmRecruitChannelDO otherChannel = createChannel("招聘网站");
        createCandidate("张三", post.getId(), targetChannel.getId(),
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        createCandidate("李四", post.getId(), targetChannel.getId(),
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        createCandidate("王五", post.getId(), targetChannel.getId(),
                HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(), LocalDateTime.now());
        createCandidate("赵六", post.getId(), otherChannel.getId(),
                HrmRecruitCandidateStatusEnum.JOINED.getStatus(), LocalDateTime.now());
        HrmRecruitCandidatePageReqVO pageReqVO = new HrmRecruitCandidatePageReqVO()
                .setChannelId(targetChannel.getId())
                .setStatus(HrmRecruitCandidateStatusEnum.NEW.getStatus());

        Map<Integer, Long> countMap = recruitCandidateService.getRecruitCandidateStatusCount(pageReqVO);

        assertEquals(2L, countMap.get(HrmRecruitCandidateStatusEnum.NEW.getStatus()));
        assertEquals(1L, countMap.get(HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus()));
        assertNull(countMap.get(HrmRecruitCandidateStatusEnum.JOINED.getStatus()));
    }

    @Test
    public void testEliminateRecruitCandidate_success() {
        HrmRecruitCandidateDO dbCandidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus(), LocalDateTime.now());
        HrmEmployeeDO employee = new HrmEmployeeDO()
                .setEmployeeName("张三")
                .setCandidateId(dbCandidate.getId());
        employeeMapper.insert(employee);
        HrmRecruitCandidateUpdateEliminateReqVO reqVO = new HrmRecruitCandidateUpdateEliminateReqVO();
        reqVO.setId(dbCandidate.getId());
        reqVO.setEliminate("薪资不匹配");
        reqVO.setRemark("候选人期望过高");

        recruitCandidateService.eliminateRecruitCandidate(reqVO);

        HrmRecruitCandidateDO candidate = recruitCandidateMapper.selectById(dbCandidate.getId());
        assertEquals(HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus(), candidate.getStatus());
        assertEquals("薪资不匹配", candidate.getEliminate());
        assertEquals("候选人期望过高", candidate.getRemark());
        verify(employeeService).deleteEmployee(employee.getId());
    }

    @Test
    public void testDeleteRecruitCandidate_success() {
        HrmRecruitCandidateDO candidate = createCandidate("张三", null, null,
                HrmRecruitCandidateStatusEnum.NEW.getStatus(), LocalDateTime.now());
        createInterview(candidate.getId());

        recruitCandidateService.deleteRecruitCandidate(candidate.getId());

        assertNull(recruitCandidateMapper.selectById(candidate.getId()));
        assertTrue(recruitInterviewMapper.selectListByCandidateId(candidate.getId()).isEmpty());
    }

    @Test
    public void testDeleteRecruitCandidate_notExists() {
        assertServiceException(() -> recruitCandidateService.deleteRecruitCandidate(Long.MAX_VALUE),
                RECRUIT_CANDIDATE_NOT_EXISTS);
    }

    @Test
    public void testUpdateRecruitCandidateStatus_postNotExists() {
        HrmRecruitCandidateDO candidate = new HrmRecruitCandidateDO()
                .setName("历史脏数据")
                .setMobile("15601691300")
                .setSex(1)
                .setPostId(null)
                .setStageNumber(0)
                .setEducation(5)
                .setStatus(HrmRecruitCandidateStatusEnum.NEW.getStatus());
        recruitCandidateMapper.insert(candidate);
        HrmRecruitCandidateUpdateStatusReqVO reqVO = new HrmRecruitCandidateUpdateStatusReqVO()
                .setId(candidate.getId())
                .setStatus(HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus());

        assertServiceException(() -> recruitCandidateService.updateRecruitCandidateStatus(reqVO),
                RECRUIT_POST_NOT_EXISTS);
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
        assertEquals("上海市 上海市", employeeReqVO.getWorkCity());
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
                .setAreaId(310100)
                .setRecruitNum(2)
                .setStatus(HrmRecruitPostStatusEnum.RECRUITING.getStatus());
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
        Long candidatePostId = postId != null ? postId : createPost("默认职位-" + name).getId();
        HrmRecruitCandidateDO candidate = new HrmRecruitCandidateDO()
                .setName(name)
                .setMobile("15601691300")
                .setSex(1)
                .setAge(28)
                .setEducation(5)
                .setPostId(candidatePostId)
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
