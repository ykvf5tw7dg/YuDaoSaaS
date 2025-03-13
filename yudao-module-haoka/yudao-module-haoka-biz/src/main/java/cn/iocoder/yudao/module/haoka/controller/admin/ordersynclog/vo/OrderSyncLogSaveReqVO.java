package cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 抓单记录新增/修改 Request VO")
@Data
public class OrderSyncLogSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28786")
    private Long id;

    @Schema(description = "同步类型(电商渠道)", example = "1")
    private String syncType;

    @Schema(description = "同步店铺ID", example = "13239")
    private String syncShopId;

    @Schema(description = "同步结束时间")
    private Long syncEndTime;

    @Schema(description = "同步开始时间")
    private Long syncCreateTime;

}