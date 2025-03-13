package cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 订单操作日志 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OrderOperateLogRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31405")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "订单id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5484")
    @ExcelProperty("订单id")
    private Long orderId;

    @Schema(description = "操作记录")
    @ExcelProperty("操作记录")
    private String msg;

    @Schema(description = "操作记录来源0系统1api")
    @ExcelProperty("操作记录来源0系统1api")
    private String msgSource;

    @Schema(description = "0成功 1失败", example = "2")
    @ExcelProperty("0成功 1失败")
    private String msgType;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "部门ID", example = "1533")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}