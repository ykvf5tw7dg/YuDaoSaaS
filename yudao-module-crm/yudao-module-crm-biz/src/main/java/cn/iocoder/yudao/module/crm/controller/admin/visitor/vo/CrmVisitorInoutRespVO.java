package cn.iocoder.yudao.module.crm.controller.admin.visitor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - CRM 访客出入记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CrmVisitorInoutRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24896")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "访客码", requiredMode = Schema.RequiredMode.REQUIRED, example = "4272")
    @ExcelProperty("访客码")
    private Long qrId;

    @Schema(description = "访客", requiredMode = Schema.RequiredMode.REQUIRED, example = "28009")
    @ExcelProperty("访客")
    private Long visitorId;

    @Schema(description = "门禁", requiredMode = Schema.RequiredMode.REQUIRED, example = "5655")
    @ExcelProperty("门禁")
    private Long deviceId;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态")
    private String status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    /**
     * 补充字段
     */
    @Schema(description = "访客", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("访客名")
    private String visitorName;

    @Schema(description = "门禁", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("门禁名")
    private String deviceName;


}