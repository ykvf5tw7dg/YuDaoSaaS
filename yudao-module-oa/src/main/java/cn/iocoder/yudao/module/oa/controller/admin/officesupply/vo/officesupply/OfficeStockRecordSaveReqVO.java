package cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 出入库记录新增/修改 Request VO")
@Data
public class OfficeStockRecordSaveReqVO {

    @Schema(description = "物品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "物品ID不能为空")
    private Long supplyId;

    @Schema(description = "记录类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "out")
    @NotEmpty(message = "记录类型不能为空")
    private String recordType;

    @Schema(description = "数量变化", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "数量变化不能为空")
    private Integer quantity;

    @Schema(description = "领用部门ID", example = "1")
    private Long useDeptId;

    @Schema(description = "领用人ID", example = "1")
    private Long useUserId;

    @Schema(description = "领用人姓名", example = "张三")
    private String useUserName;

    @Schema(description = "用途", example = "日常办公使用")
    private String useReason;

    @Schema(description = "备注", example = "领用办公用品")
    private String remark;

    @Schema(description = "操作人ID", example = "1")
    private Long operatorId;

    @Schema(description = "操作人姓名", example = "李四")
    private String operatorName;

}
