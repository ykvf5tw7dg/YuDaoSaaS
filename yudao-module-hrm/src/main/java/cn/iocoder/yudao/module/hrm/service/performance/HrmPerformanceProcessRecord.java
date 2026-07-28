package cn.iocoder.yudao.module.hrm.service.performance;

import lombok.Data;

import java.time.LocalDateTime;

// TODO @AI：是不是可以去掉哈？或者真的需要放到 VO 里；减少 service 里的 pojo
/**
 * HRM 绩效流程记录
 *
 * @author 芋道源码
 */
@Data
public class HrmPerformanceProcessRecord {

    private String title;
    private String content;
    private String source;
    private Integer status;
    private Long operatorUserId;
    private String operatorName;
    private LocalDateTime operateTime;

}
