package cn.iocoder.yudao.module.note.controller.admin.publishconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 发布配置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PublishConfigRespVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4871")
    @ExcelProperty("产品ID")
    private Long id;

    @Schema(description = "配置名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("配置名称")
    private String name;

    @Schema(description = "关联店铺id", example = "6226")
    @ExcelProperty("关联店铺id")
    private Long shopId;

    @Schema(description = "笔记场景", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("笔记场景")
    private String scene;

    @Schema(description = "发布模式(1.智能，2.手动)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("发布模式(1.智能，2.手动)")
    private Integer publishMode;

    @Schema(description = "自定义提示词")
    @ExcelProperty("自定义提示词")
    private String prompt;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}