package cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 订单操作日志新增/修改 Request VO")
@Data
public class OrderOperateLogSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31405")
    private Long id;

    @Schema(description = "订单id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5484")
    @NotNull(message = "订单id不能为空")
    private Long orderId;

    @Schema(description = "操作记录")
    private String msg;

    @Schema(description = "操作记录来源0系统1api")
    private String msgSource;

    @Schema(description = "0成功 1失败", example = "2")
    private String msgType;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "部门ID", example = "1533")
    private Long deptId;

}