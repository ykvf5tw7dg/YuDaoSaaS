package cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 搜索记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class KeywordSearchRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4769")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "描述", example = "描述")
    @ExcelProperty("描述")
    private String description;

    @Schema(description = "状态（1成功，0失败）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（1成功，0失败）")
    private String status;

    @Schema(description = "状态描述", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("状态描述")
    private String info;

    @Schema(description = "错误码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("错误码")
    private String infocode;

    @Schema(description = "返回POI数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "9210")
    @ExcelProperty("返回POI数量")
    private Integer count;

    @Schema(description = "搜索关键字", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("搜索关键字")
    private String keywords;

    @Schema(description = "地点类型（key二选一，对应分类表,|分隔）", requiredMode = Schema.RequiredMode.REQUIRED, example = "120000")
    @ExcelProperty("地点类型（key二选一，对应分类表,|分隔）")
    private String types;

    @Schema(description = "搜索区域", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("搜索区域")
    private String region;

    @Schema(description = "城市限制（0否，1是）", example = "0")
    @ExcelProperty("城市限制（0否，1是）")
    private Boolean cityLimit;

    @Schema(description = "每页大小（25）", example = "25")
    @ExcelProperty("每页大小（25）")
    private Integer pageSize;

    @Schema(description = "页码（1-100）", example = "1")
    @ExcelProperty("页码（1-100）")
    private Integer pageNum;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}