package cn.iocoder.yudao.module.iot.controller.admin.statistics.vo;

import cn.iocoder.yudao.framework.common.enums.DateIntervalEnum;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Schema(description = "管理后台 - IoT 设备上下行消息数量统计 Response VO")
@Data
public class IotStatisticsDeviceMessageSummaryRespVO {

    @Schema(description = "时间间隔类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @InEnum(value = DateIntervalEnum.class, message = "时间间隔类型")
    private Integer statType;

    @Schema(description = "上行数据数量统计")
    private List<Map<Long, Integer>> upstreamCounts;

    @Schema(description = "下行数据数量统计")
    private List<Map<Long, Integer>> downstreamCounts;

}
