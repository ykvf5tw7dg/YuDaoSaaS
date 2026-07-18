package cn.iocoder.yudao.module.oa.dal.dataobject.workreport;

import lombok.*;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 工作汇报 DO
 *
 * @author gnomeshgh
 */
@TableName("oa_work_report")
@KeySequence("oa_work_report_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkReportDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 报告类型：daily-日报, weekly-周报, monthly-月报
     *
     * 枚举 {@link TODO oa_work_report_type 对应的类}
     */
    private String reportType;

    /**
     * 报告周期，如 2026-07-05 / 2026-W27 / 2026-07
     */
    private String reportPeriod;

    /**
     * 内容（本周工作/下周计划/总结心得等，富文本）
     */
    private String content;

    /**
     * 附件URL，逗号分隔
     */
    private String attachmentUrls;

    /**
     * 状态：draft-草稿, submitted-已提交
     *
     * 枚举 {@link TODO oa_work_report_status 对应的类}
     */
    private String status;

    /**
     * 创建人姓名
     */
    private String creatorName;

    /**
     * 部门ID
     */
    private Long deptId;

}
