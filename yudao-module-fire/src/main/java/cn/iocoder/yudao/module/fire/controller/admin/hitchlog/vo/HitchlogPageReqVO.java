package cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 主机点位故障日志分页 Request VO")
@Data
public class HitchlogPageReqVO extends PageParam {

    @Schema(description = "设备ID", example = "1001")
    private Long deviceId;

    @Schema(description = "故障状态（0未处理 1已处理 9主机复位）", example = "0")
    private Integer hitchStatus;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
