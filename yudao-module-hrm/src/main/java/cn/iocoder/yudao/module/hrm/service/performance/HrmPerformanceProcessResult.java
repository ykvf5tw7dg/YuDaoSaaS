package cn.iocoder.yudao.module.hrm.service.performance;

import lombok.Data;

// TODO @AI：是不是可以去掉哈？或者真的需要放到 VO 里；减少 service 里的 pojo
/**
 * HRM 绩效流程操作结果
 *
 * @author 芋道源码
 */
@Data
public class HrmPerformanceProcessResult {

    /**
     * 员工绩效考核编号
     */
    private Long id;

    /**
     * 下一阶段编号
     */
    private Long nextStageId;

}
