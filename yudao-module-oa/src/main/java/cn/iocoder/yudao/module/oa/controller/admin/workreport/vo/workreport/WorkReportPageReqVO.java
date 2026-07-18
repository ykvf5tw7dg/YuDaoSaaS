package cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.workreport;

import lombok.*;

import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 工作汇报 分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class WorkReportPageReqVO extends PageParam {

    @Schema(description = "标题")
    private String title;

    @Schema(description = "报告类型：daily-日报, weekly-周报, monthly-月报", example = "daily")
    private String reportType;

    @Schema(description = "状态：draft-草稿, submitted-已提交", example = "submitted")
    private String status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
