package cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 出入库记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OfficeStockRecordRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "物品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("物品ID")
    private Long supplyId;

    @Schema(description = "记录类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "out")
    @ExcelProperty("记录类型")
    private String recordType;

    @Schema(description = "数量变化", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @ExcelProperty("数量变化")
    private Integer quantity;

    @Schema(description = "变动前库存", example = "100")
    @ExcelProperty("变动前库存")
    private Integer beforeStock;

    @Schema(description = "变动后库存", example = "90")
    @ExcelProperty("变动后库存")
    private Integer afterStock;

    @Schema(description = "领用部门ID", example = "1")
    @ExcelProperty("领用部门ID")
    private Long useDeptId;

    @Schema(description = "领用人ID", example = "1")
    @ExcelProperty("领用人ID")
    private Long useUserId;

    @Schema(description = "领用人姓名", example = "张三")
    @ExcelProperty("领用人姓名")
    private String useUserName;

    @Schema(description = "用途", example = "日常办公使用")
    @ExcelProperty("用途")
    private String useReason;

    @Schema(description = "备注", example = "领用办公用品")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "操作人ID", example = "1")
    @ExcelProperty("操作人ID")
    private Long operatorId;

    @Schema(description = "操作人姓名", example = "李四")
    @ExcelProperty("操作人姓名")
    private String operatorName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
