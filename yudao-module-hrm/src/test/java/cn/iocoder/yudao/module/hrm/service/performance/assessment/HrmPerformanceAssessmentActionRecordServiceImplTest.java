package cn.iocoder.yudao.module.hrm.service.performance.assessment;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.info.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.assessment.HrmPerformanceAssessmentActionRecordDO;
import cn.iocoder.yudao.module.hrm.enums.performance.assessment.HrmPerformanceAssessmentActionTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.assessment.HrmPerformanceAssessmentStageStatusEnum;
import cn.iocoder.yudao.module.hrm.service.employee.info.HrmEmployeeService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.randomLongId;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

/**
 * {@link HrmPerformanceAssessmentActionRecordServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(HrmPerformanceAssessmentActionRecordServiceImpl.class)
public class HrmPerformanceAssessmentActionRecordServiceImplTest extends BaseDbUnitTest {

    @Resource
    private HrmPerformanceAssessmentActionRecordServiceImpl actionRecordService;

    @MockitoBean
    private HrmEmployeeService employeeService;

    @Test
    public void testCreateListAndDeletePerformanceAssessmentActionRecord() {
        // mock 数据
        Long userId = randomLongId();
        Long employeeId = randomLongId();
        Long assessmentId = randomLongId();
        Long stageId = randomLongId();
        when(employeeService.getEmployeeByUserId(userId)).thenReturn(
                HrmEmployeeDO.builder().id(employeeId).userId(userId).build());

        // 调用
        actionRecordService.createPerformanceAssessmentActionRecord(
                userId, assessmentId, stageId,
                HrmPerformanceAssessmentActionTypeEnum.SUBMIT_APPEAL,
                "提交绩效申诉", "申请复核评分结果",
                Arrays.asList("https://example.com/a.pdf", "https://example.com/b.png"),
                HrmPerformanceAssessmentStageStatusEnum.APPEALED.getStatus());
        actionRecordService.createPerformanceAssessmentActionRecord(
                null, assessmentId, stageId,
                HrmPerformanceAssessmentActionTypeEnum.APPEAL_TIMEOUT,
                "自动处理绩效申诉", "申诉确认超期，系统自动驳回",
                null, HrmPerformanceAssessmentStageStatusEnum.REJECTED.getStatus());

        // 断言创建和查询
        List<HrmPerformanceAssessmentActionRecordDO> records = actionRecordService
                .getPerformanceAssessmentActionRecordList(assessmentId);
        assertEquals(2, records.size());
        assertEquals(employeeId, records.get(0).getEmployeeId());
        assertEquals(Arrays.asList("https://example.com/a.pdf", "https://example.com/b.png"),
                records.get(0).getFileUrls());
        assertEquals(HrmPerformanceAssessmentActionTypeEnum.APPEAL_TIMEOUT.getType(),
                records.get(1).getType());

        // 调用并断言删除
        actionRecordService.deletePerformanceAssessmentActionRecordList(
                Collections.singleton(assessmentId));
        assertTrue(actionRecordService.getPerformanceAssessmentActionRecordList(assessmentId).isEmpty());
    }

}
