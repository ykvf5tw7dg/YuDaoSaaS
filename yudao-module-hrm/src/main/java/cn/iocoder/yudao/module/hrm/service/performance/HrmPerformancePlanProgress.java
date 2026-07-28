package cn.iocoder.yudao.module.hrm.service.performance;

import lombok.Data;

import java.util.Map;

// TODO @AI：是不是可以去掉哈？或者真的需要放到 VO 里；减少 service 里的 pojo
/**
 * HRM 绩效计划进度
 *
 * @author 芋道源码
 */
@Data
public class HrmPerformancePlanProgress {

    /**
     * 参评员工数量
     */
    private Integer employeeCount;
    /**
     * 已完成人数
     */
    private Integer finishedCount;
    /**
     * 阶段人数统计
     */
    private Map<Integer, Long> stageCountMap;
    /**
     * 是否可开启评分
     */
    private Boolean scoringReady;
    /**
     * 是否可发起面谈
     */
    private Boolean interviewReady;
    /**
     * 是否可归档
     */
    private Boolean archiveReady;

}
