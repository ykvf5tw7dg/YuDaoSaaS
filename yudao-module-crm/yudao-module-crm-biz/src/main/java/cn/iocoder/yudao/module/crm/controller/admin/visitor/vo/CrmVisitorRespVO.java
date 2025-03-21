package cn.iocoder.yudao.module.crm.controller.admin.visitor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - CRM 访客 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CrmVisitorRespVO {

    @Schema(description = "编号，主键自增", requiredMode = Schema.RequiredMode.REQUIRED, example = "28894")
    @ExcelProperty("编号，主键自增")
    private Long id;

    @Schema(description = "所属客户", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("所属客户")
    private String customerName;

    @Schema(description = "访客姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("访客姓名")
    private String visitorName;

    @Schema(description = "被访人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("被访人")
    private Long visitorWho;

    @Schema(description = "手机")
    @ExcelProperty("手机")
    private String mobile;

    @Schema(description = "邮箱")
    @ExcelProperty("邮箱")
    private String email;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "访问开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("访问开始时间")
    private LocalDateTime visitorStartTime;

    @Schema(description = "访问结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("访问结束时间")
    private LocalDateTime visitorEndTime;

    @Schema(description = "信息来源")
    @ExcelProperty("信息来源")
    private Integer source;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}