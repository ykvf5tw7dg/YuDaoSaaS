package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentStageDO;
import lombok.Data;

// TODO @AI：是不是可以去掉哈？或者真的需要放到 VO 里；减少 service 里的 pojo
/**
 * HRM 绩效评分任务
 *
 * @author 芋道源码
 */
@Data
public class HrmPerformanceReviewTask {

    /**
     * 员工绩效考核
     */
    private HrmPerformanceAssessmentDO assessment;

    /**
     * 当前评分阶段编号
     *
     * 关联 {@link HrmPerformanceAssessmentStageDO#getId()}
     */
    private Long stageId;

}
