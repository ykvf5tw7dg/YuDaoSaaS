package cn.iocoder.yudao.module.fire.controller.admin.feedbacklog.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 反馈日志分页 Request VO")
@Data
public class FeedbacklogPageReqVO extends PageParam {

    @Schema(description = "设备ID", example = "1001")
    private Long deviceId;

    @Schema(description = "设备名称", example = "烟感探测器")
    private String deviceName;

    @Schema(description = "企业名称", example = "东莞泰恒")
    private String companyName;

    @Schema(description = "反馈类型（事件 eventType hex，如 0001/0009/000a 等）", example = "0001")
    private String feedbackType;

    @Schema(description = "来源 0设备上报 1平台手动", example = "0")
    private Integer source;

    @Schema(description = "反馈发生时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] feedbackTime;

}
