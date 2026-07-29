package cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 报警日志分页 Request VO")
@Data
public class AlarmlogPageReqVO extends PageParam {

    @Schema(description = "场所编码")
    private String tenantCode;

    @Schema(description = "所属企业ID")
    private Long companyId;

    @Schema(description = "企业名称冗余")
    private String companyName;

    @Schema(description = "报警类型名称冗余")
    private String alarmTypeName;

    @Schema(description = "报警发生时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] alarmTime;

    @Schema(description = "消警状态 0未消警 1已消警，关联字典fire_alarm_status")
    private Integer alarmStatus;

    @Schema(description = "处置确认状态 0未确认 1已确认 2核实中 9主机复位，关联fire_alarm_confirm_status")
    private Integer confirmStatus;

}