package cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - erp商务预报价沟通新增/修改 Request VO")
@Data
public class ErpBdOrderPreQuoteCommunicateSaveReqVO {

    @Schema(description = "报价单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15490")
    private String orderId;

    @Schema(description = "类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "25714")
    @NotNull(message = "类型不能为空")
    private Integer typeId;

    @Schema(description = "评论者id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2407")
//    @NotNull(message = "评论者id不能为空")
    private Long speakerId;

    @Schema(description = "被回复者id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18962")
//    @NotNull(message = "被回复者id不能为空")
    private Long toId;

    @Schema(description = "内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "内容不能为空")
    private String content;

    @Schema(description = "流程实例编号", example = "19256")
    private String processInstanceId;

}