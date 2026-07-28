package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchiveEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.archive.HrmPerformanceArchivePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment.HrmPerformanceAssessmentPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentAppealRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDimensionDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentQuotaScoreDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformancePlanDO;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * HRM 员工绩效考核 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmPerformanceAssessmentService {

    // TODO @AI：没使用，是不是可以删除噢？
    HrmPerformanceAssessmentDO getAssessment(Long id);

    /**
     * 获得指定员工的参评记录列表
     *
     * @param employeeId 员工编号
     * @param limit 最大数量
     * @return 参评记录列表
     */
    List<HrmPerformanceAssessmentDO> getAssessmentListByEmployeeId(Long employeeId, int limit);

    /**
     * 校验参评记录属于指定员工
     *
     * @param id 参评记录编号
     * @param employeeId 员工编号
     * @return 参评记录
     */
    HrmPerformanceAssessmentDO validateAssessmentByEmployeeId(Long id, Long employeeId);

    PageResult<HrmPerformanceAssessmentDO> getAssessmentPage(
            HrmPerformanceAssessmentPageReqVO reqVO);

    PageResult<HrmPerformanceAssessmentDO> getArchivePage(HrmPerformanceArchivePageReqVO reqVO);

    HrmPerformanceAssessmentDO getArchiveAssessment(Long id);

    /**
     * 获得员工绩效档案分页
     *
     * @param reqVO 分页条件
     * @return 员工绩效档案分页
     */
    PageResult<HrmEmployeeDO> getArchiveEmployeePage(
            HrmPerformanceArchiveEmployeePageReqVO reqVO);

    /**
     * 获得指定员工和状态的绩效考核列表
     *
     * @param employeeIds 员工编号集合
     * @param status 考核状态
     * @return 绩效考核列表
     */
    List<HrmPerformanceAssessmentDO> getAssessmentListByEmployeeIdsAndStatus(
            Collection<Long> employeeIds, Integer status);

    /**
     * 获得绩效考核维度列表
     *
     * @param assessmentIds 员工绩效考核编号集合
     * @return 绩效考核维度列表
     */
    List<HrmPerformanceAssessmentDimensionDO> getAssessmentDimensionList(
            Collection<Long> assessmentIds);

    /**
     * 获得绩效考核指标列表
     *
     * @param assessmentIds 员工绩效考核编号集合
     * @return 绩效考核指标列表
     */
    List<HrmPerformanceAssessmentQuotaDO> getAssessmentQuotaList(
            Collection<Long> assessmentIds);

    /**
     * 获得绩效考核阶段列表
     *
     * @param assessmentIds 员工绩效考核编号集合
     * @return 绩效考核阶段列表
     */
    List<HrmPerformanceAssessmentStageDO> getAssessmentStageList(
            Collection<Long> assessmentIds);

    /**
     * 获得绩效考核指标评分列表
     *
     * @param assessmentStageIds 员工绩效考核阶段编号集合
     * @return 绩效考核指标评分列表
     */
    List<HrmPerformanceAssessmentQuotaScoreDO> getAssessmentQuotaScoreList(
            Collection<Long> assessmentStageIds);

    /**
     * 获得绩效考核申诉记录列表
     *
     * @param assessmentIds 员工绩效考核编号集合
     * @param status 处理状态
     * @return 绩效考核申诉记录列表
     */
    List<HrmPerformanceAssessmentAppealRecordDO> getAssessmentAppealRecordList(
            Collection<Long> assessmentIds, Integer status);

    /**
     * 获得存在归档考核记录的绩效计划列表
     *
     * @return 绩效计划列表
     */
    List<HrmPerformancePlanDO> getArchivePlanList();

    void deleteArchiveRecords(Collection<Long> ids);

    /**
     * 删除员工的全部绩效归档记录
     *
     * @param employeeIds 员工编号集合
     */
    void deleteArchiveRecordsByEmployeeIds(Collection<Long> employeeIds);

    BigDecimal getCoefficient(Long assessmentId);

    /**
     * 获得指定计薪月份的已归档绩效系数
     *
     * @param paidForMonth 计薪月份
     * @param employeeIds 员工编号集合
     * @return 员工编号与绩效系数的映射
     */
    Map<Long, BigDecimal> getArchivedEmployeeCoefficientMap(String paidForMonth, Collection<Long> employeeIds);

    List<Long> getUnassignedEmployeeIdList(Long planId);

}
