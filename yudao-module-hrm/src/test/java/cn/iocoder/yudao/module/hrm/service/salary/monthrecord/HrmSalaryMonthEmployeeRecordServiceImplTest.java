package cn.iocoder.yudao.module.hrm.service.salary.monthrecord;

import cn.iocoder.yudao.module.hrm.service.salary.config.HrmSalaryGroupService;
import cn.iocoder.yudao.module.hrm.service.salary.config.HrmSalaryOptionService;
import cn.iocoder.yudao.module.hrm.service.salary.config.HrmSalaryTaxRuleService;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option.HrmSalaryOptionValueVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryEmployeeMonthRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryPerformanceCoefficientReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.employment.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.info.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.plan.HrmPerformancePlanDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.monthrecord.HrmSalaryMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.monthrecord.HrmSalaryMonthRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.config.HrmSalaryOptionDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.monthrecord.HrmSalaryMonthEmployeeRecordMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.employment.HrmEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.salary.employee.HrmSalaryEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.employment.HrmEmployeeChangeRecordService;
import cn.iocoder.yudao.module.hrm.service.employee.info.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.performance.assessment.HrmPerformanceAssessmentService;
import cn.iocoder.yudao.module.hrm.service.performance.plan.HrmPerformancePlanService;
import cn.iocoder.yudao.module.hrm.enums.salary.monthrecord.HrmSalaryMonthRecordStatusEnum;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.randomPojo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * {@link HrmSalaryMonthEmployeeRecordServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(HrmSalaryMonthEmployeeRecordServiceImpl.class)
public class HrmSalaryMonthEmployeeRecordServiceImplTest extends BaseDbUnitTest {

    @Resource
    private HrmSalaryMonthEmployeeRecordServiceImpl monthEmployeeRecordService;

    @Resource
    private HrmSalaryMonthEmployeeRecordMapper monthEmployeeRecordMapper;

    @MockitoBean
    private HrmSalaryMonthRecordService monthRecordService;
    @MockitoBean
    private HrmEmployeeService employeeService;
    @MockitoBean
    private HrmEmployeeChangeRecordService employeeChangeRecordService;
    @MockitoBean
    private HrmPerformanceAssessmentService performanceAssessmentService;
    @MockitoBean
    private HrmPerformancePlanService performancePlanService;
    @MockitoBean
    private HrmSalaryOptionService salaryOptionService;
    @MockitoBean
    private HrmSalaryGroupService salaryGroupService;
    @MockitoBean
    private HrmSalaryTaxRuleService salaryTaxRuleService;

    @Test
    public void testUpdateMonthEmployeeRecordList_success() {
        // mock 数据
        HrmSalaryMonthEmployeeRecordDO firstRecord = randomMonthEmployeeRecord(2001L, 1001L);
        HrmSalaryMonthEmployeeRecordDO secondRecord = randomMonthEmployeeRecord(2001L, 1002L);
        monthEmployeeRecordMapper.insert(firstRecord);
        monthEmployeeRecordMapper.insert(secondRecord);
        when(monthRecordService.validateMonthRecordEditable(2001L))
                .thenReturn(new HrmSalaryMonthRecordDO().setId(2001L));
        when(salaryOptionService.getSalaryOptionList(false)).thenReturn(Collections.singletonList(
                new HrmSalaryOptionDO().setCode(10101).setName("基本工资").setParentCode(10)));
        HrmSalaryOptionValueVO salaryOption = new HrmSalaryOptionValueVO()
                .setCode(10101).setName("基本工资").setValue(BigDecimal.valueOf(9000));
        // 准备参数
        HrmSalaryMonthEmployeeRecordUpdateReqVO firstReqVO = new HrmSalaryMonthEmployeeRecordUpdateReqVO();
        firstReqVO.setId(firstRecord.getId()).setOptionValues(Collections.singletonList(salaryOption));
        HrmSalaryMonthEmployeeRecordUpdateReqVO secondReqVO = new HrmSalaryMonthEmployeeRecordUpdateReqVO();
        secondReqVO.setId(secondRecord.getId()).setOptionValues(Collections.singletonList(salaryOption));

        // 调用
        monthEmployeeRecordService.updateMonthEmployeeRecordList(Arrays.asList(firstReqVO, secondReqVO));

        // 断言
        assertEquals(0, BigDecimal.valueOf(9000).compareTo(
                monthEmployeeRecordMapper.selectById(firstRecord.getId()).getExpectedPaySalary()));
        assertEquals(0, BigDecimal.valueOf(9000).compareTo(
                monthEmployeeRecordMapper.selectById(secondRecord.getId()).getExpectedPaySalary()));
        verify(monthRecordService).updateMonthRecordSummary(2001L);
    }

    @Test
    public void testGetMonthEmployeeRecordPage_filtersEmployee() {
        // mock 数据
        HrmSalaryMonthEmployeeRecordDO matchedRecord = randomMonthEmployeeRecord(2001L, 1001L);
        HrmSalaryMonthEmployeeRecordDO anotherRecord = randomMonthEmployeeRecord(2001L, 1002L);
        monthEmployeeRecordMapper.insert(matchedRecord);
        monthEmployeeRecordMapper.insert(anotherRecord);
        HrmSalaryMonthRecordDO monthRecord = randomMonthRecord(2001L);
        when(monthRecordService.validateMonthRecordExists(monthRecord.getId())).thenReturn(monthRecord);
        Map<Long, HrmEmployeeDO> employeeMap = new HashMap<>();
        employeeMap.put(matchedRecord.getEmployeeId(), new HrmEmployeeDO().setId(matchedRecord.getEmployeeId())
                .setName("张三").setJobNumber("HRM-001").setDeptId(3001L).setPostName("开发工程师"));
        employeeMap.put(anotherRecord.getEmployeeId(), new HrmEmployeeDO().setId(anotherRecord.getEmployeeId())
                .setName("李四").setJobNumber("HRM-002").setDeptId(3002L).setPostName("测试工程师"));
        when(employeeService.getEmployeeMap(anyCollection())).thenReturn(employeeMap);
        // 准备参数
        HrmSalaryMonthEmployeeRecordPageReqVO reqVO = new HrmSalaryMonthEmployeeRecordPageReqVO();
        reqVO.setMonthRecordId(monthRecord.getId());
        reqVO.setEmployeeName("张");
        reqVO.setDeptId(3001L);

        // 调用
        PageResult<HrmSalaryMonthEmployeeRecordDO> pageResult =
                monthEmployeeRecordService.getMonthEmployeeRecordPage(reqVO);

        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(matchedRecord.getEmployeeId(), pageResult.getList().get(0).getEmployeeId());
    }

    @Test
    public void testGetMonthEmployeeChangeCount() {
        // mock 数据
        HrmSalaryMonthRecordDO monthRecord = randomMonthRecord(2001L);
        when(monthRecordService.validateMonthRecordExists(monthRecord.getId())).thenReturn(monthRecord);
        List<HrmSalaryMonthEmployeeRecordDO> employeeRecords = Arrays.asList(
                randomMonthEmployeeRecord(monthRecord.getId(), 1001L),
                randomMonthEmployeeRecord(monthRecord.getId(), 1002L),
                randomMonthEmployeeRecord(monthRecord.getId(), 1003L),
                randomMonthEmployeeRecord(monthRecord.getId(), 1004L));
        employeeRecords.forEach(monthEmployeeRecordMapper::insert);
        Map<Long, HrmEmployeeDO> employeeMap = new HashMap<>();
        employeeMap.put(1001L, new HrmEmployeeDO().setId(1001L)
                .setEntryTime(LocalDate.of(2026, 7, 3).atStartOfDay()));
        employeeMap.put(1002L, new HrmEmployeeDO().setId(1002L)
                .setLeaveTime(LocalDate.of(2026, 7, 20).atStartOfDay()));
        employeeMap.put(1003L, new HrmEmployeeDO().setId(1003L));
        employeeMap.put(1004L, new HrmEmployeeDO().setId(1004L));
        when(employeeService.getEmployeeMap(anyCollection())).thenReturn(employeeMap);
        List<HrmEmployeeChangeRecordDO> changeRecords = Arrays.asList(
                new HrmEmployeeChangeRecordDO().setEmployeeId(1003L)
                        .setType(HrmEmployeeChangeTypeEnum.REGULAR.getType()),
                new HrmEmployeeChangeRecordDO().setEmployeeId(1004L)
                        .setType(HrmEmployeeChangeTypeEnum.TRANSFER.getType()));
        when(employeeChangeRecordService.getEmployeeChangeRecordListByEmployeeIdsAndEffectTimeBetween(
                anyCollection(), any(LocalDateTime[].class)))
                .thenReturn(changeRecords);
        // 准备参数
        HrmSalaryMonthEmployeeRecordPageReqVO reqVO = new HrmSalaryMonthEmployeeRecordPageReqVO();
        reqVO.setMonthRecordId(monthRecord.getId());

        // 调用
        Map<Integer, Long> countMap = monthEmployeeRecordService.getMonthEmployeeChangeCount(reqVO);

        // 断言
        assertEquals(4L, countMap.get(HrmSalaryEmployeeChangeTypeEnum.ALL.getType()));
        assertEquals(1L, countMap.get(HrmSalaryEmployeeChangeTypeEnum.ENTRY.getType()));
        assertEquals(1L, countMap.get(HrmSalaryEmployeeChangeTypeEnum.LEAVE.getType()));
        assertEquals(1L, countMap.get(HrmSalaryEmployeeChangeTypeEnum.REGULAR.getType()));
        assertEquals(1L, countMap.get(HrmSalaryEmployeeChangeTypeEnum.TRANSFER.getType()));
    }

    @Test
    public void testGetPerformanceCoefficientMap() {
        // mock 方法
        when(performancePlanService.getPerformancePlanListByPaidForMonth("2026-07"))
                .thenReturn(Collections.singletonList(new HrmPerformancePlanDO().setId(2001L)));
        when(performanceAssessmentService.getPerformanceArchiveEmployeeCoefficientMap(
                eq(Collections.singleton(2001L)), anyCollection()))
                .thenReturn(Collections.singletonMap(1001L, BigDecimal.valueOf(1.1)));
        // 准备参数
        HrmSalaryPerformanceCoefficientReqVO reqVO = new HrmSalaryPerformanceCoefficientReqVO();
        reqVO.setYear(2026);
        reqVO.setMonth(7);
        reqVO.setEmployeeIds(Collections.singletonList(1001L));

        // 调用
        Map<Long, BigDecimal> coefficientMap = monthEmployeeRecordService.getPerformanceCoefficientMap(reqVO);

        // 断言
        assertEquals(0, BigDecimal.valueOf(1.1).compareTo(coefficientMap.get(1001L)));
    }

    @Test
    public void testGetEmployeeMonthRecordPage() {
        // mock 数据
        HrmSalaryMonthRecordDO historyMonthRecord = randomMonthRecord(2001L).setStatus(HrmSalaryMonthRecordStatusEnum.HISTORY.getStatus());
        when(monthRecordService.getMonthRecordListByStatus(HrmSalaryMonthRecordStatusEnum.HISTORY.getStatus()))
                .thenReturn(Collections.singletonList(historyMonthRecord));
        HrmSalaryMonthEmployeeRecordDO employeeRecord = randomMonthEmployeeRecord(historyMonthRecord.getId(), 1001L);
        monthEmployeeRecordMapper.insert(employeeRecord);
        // 准备参数
        HrmSalaryEmployeeMonthRecordPageReqVO reqVO = new HrmSalaryEmployeeMonthRecordPageReqVO();
        reqVO.setEmployeeId(employeeRecord.getEmployeeId());
        reqVO.setMonthRecordStatus(HrmSalaryMonthRecordStatusEnum.HISTORY.getStatus());

        // 调用
        PageResult<HrmSalaryMonthEmployeeRecordDO> pageResult =
                monthEmployeeRecordService.getEmployeeMonthRecordPage(reqVO);

        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(employeeRecord.getId(), pageResult.getList().get(0).getId());
    }

    // ========== 随机对象 ==========

    private HrmSalaryMonthEmployeeRecordDO randomMonthEmployeeRecord(Long monthRecordId, Long employeeId) {
        return randomPojo(HrmSalaryMonthEmployeeRecordDO.class, record -> record.setId(null)
                .setMonthRecordId(monthRecordId).setEmployeeId(employeeId).setYear(2026).setMonth(7)
                .setActualWorkDay(BigDecimal.valueOf(20)).setNeedWorkDay(BigDecimal.valueOf(22))
                .setExpectedPaySalary(BigDecimal.valueOf(8000)).setTaxableSalary(BigDecimal.valueOf(7000))
                .setPersonalTax(BigDecimal.valueOf(200)).setRealPaySalary(BigDecimal.valueOf(7800))
                .setOptionValues(Collections.emptyList()));
    }

    private HrmSalaryMonthRecordDO randomMonthRecord(Long id) {
        return randomPojo(HrmSalaryMonthRecordDO.class, record -> record.setId(id).setYear(2026).setMonth(7)
                .setStartTime(LocalDate.of(2026, 7, 1).atStartOfDay())
                .setEndTime(LocalDate.of(2026, 7, 31).atStartOfDay()));
    }

}
