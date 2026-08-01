package cn.iocoder.yudao.module.hrm.service.performance.assessment;

import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.assessment.HrmPerformanceAssessmentActionRecordDO;
import cn.iocoder.yudao.module.hrm.enums.performance.assessment.HrmPerformanceAssessmentActionTypeEnum;

import java.util.Collection;
import java.util.List;

/**
 * HRM 员工绩效考核动作记录 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmPerformanceAssessmentActionRecordService {

    // TODO @AI：要不绩效动作，title、content 都在 HrmPerformanceAssessmentActionTypeEnum 里？然后传递参数进来？
    // TODO @AI：userid 需要么？还是 直接 employeeId？如果是系统自动动作，employeeId 为空即可。
    /**
     * 创建员工绩效考核动作记录
     *
     * @param userId 后台用户编号；系统自动动作时为空
     * @param assessmentId 员工绩效考核编号
     * @param stageId 员工绩效考核阶段编号
     * @param actionType 动作类型
     * @param title 动作标题
     * @param content 动作内容
     * @param fileUrls 附件地址列表
     * @param status 动作完成后的阶段状态
     */
    void createPerformanceAssessmentActionRecord(
            Long userId, Long assessmentId, Long stageId,
            HrmPerformanceAssessmentActionTypeEnum actionType,
            String title, String content, List<String> fileUrls, Integer status);

    /**
     * 获得员工绩效考核动作记录列表
     *
     * @param assessmentId 员工绩效考核编号
     * @return 动作记录列表
     */
    List<HrmPerformanceAssessmentActionRecordDO> getPerformanceAssessmentActionRecordList(Long assessmentId);

    /**
     * 删除员工绩效考核动作记录
     *
     * @param assessmentIds 员工绩效考核编号集合
     */
    void deletePerformanceAssessmentActionRecordList(Collection<Long> assessmentIds);

}
