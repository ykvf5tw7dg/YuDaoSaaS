package cn.iocoder.yudao.module.hrm.service.performance;

import lombok.Data;

import java.math.BigDecimal;

// TODO @AI：是不是可以去掉哈？或者真的需要放到 VO 里；减少 service 里的 pojo
/**
 * HRM 绩效评分试算结果
 *
 * @author 芋道源码
 */
@Data
public class HrmPerformanceScorePreview {

    /**
     * 当前阶段得分
     */
    private BigDecimal stageScore;

    /**
     * 当前阶段结果等级
     */
    private String stageResultLevel;

    /**
     * 预计总分
     */
    private BigDecimal projectedScore;

    /**
     * 预计结果等级
     */
    private String projectedResultLevel;

}
