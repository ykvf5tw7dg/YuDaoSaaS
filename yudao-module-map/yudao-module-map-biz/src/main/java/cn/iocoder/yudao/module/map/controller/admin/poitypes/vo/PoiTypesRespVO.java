package cn.iocoder.yudao.module.map.controller.admin.poitypes.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - POI类型 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PoiTypesRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18981")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "描述", example = "随便")
    @ExcelProperty("描述")
    private String description;

    @Schema(description = "类别编号", example = "2")
    @ExcelProperty("类别编号")
    private String newType;

    @Schema(description = "大类_中文")
    @ExcelProperty("大类_中文")
    private String bigCategoryCn;

    @Schema(description = "中类_中文")
    @ExcelProperty("中类_中文")
    private String midCategoryCn;

    @Schema(description = "小类_中文")
    @ExcelProperty("小类_中文")
    private String subCategoryCn;

    @Schema(description = "大类_英文")
    @ExcelProperty("大类_英文")
    private String bigCategoryEn;

    @Schema(description = "中类_英文")
    @ExcelProperty("中类_英文")
    private String midCategoryEn;

    @Schema(description = "小类_英文")
    @ExcelProperty("小类_英文")
    private String subCategoryEn;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}