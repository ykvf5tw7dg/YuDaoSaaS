package cn.iocoder.yudao.module.crm.controller.admin.visitor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - CRM 访客新增/修改 Request VO")
@Data
public class CrmVisitorSaveReqVO {

    @Schema(description = "编号，主键自增", requiredMode = Schema.RequiredMode.REQUIRED, example = "28894")
    private Long id;

    @Schema(description = "所属客户", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "所属客户不能为空")
    private String customerName;

    @Schema(description = "访客姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "访客姓名不能为空")
    private String visitorName;

    @Schema(description = "被访人", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "被访人不能为空")
    private Long visitorWho;

    @Schema(description = "手机")
    private String mobile;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "访问开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "访问开始时间不能为空")
    private LocalDateTime visitorStartTime;

    @Schema(description = "访问结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "访问结束时间不能为空")
    private LocalDateTime visitorEndTime;

    @Schema(description = "信息来源")
    private Integer source;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

}