package cn.iocoder.yudao.module.note.controller.admin.publishconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 发布配置新增/修改 Request VO")
@Data
public class PublishConfigSaveReqVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4871")
    private Long id;

    @Schema(description = "配置名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "配置名称不能为空")
    private String name;

    @Schema(description = "关联店铺id", example = "6226")
    private Long shopId;

    @Schema(description = "笔记场景", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "笔记场景不能为空")
    private String scene;

    @Schema(description = "发布模式(1.智能，2.手动)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发布模式(1.智能，2.手动)不能为空")
    private Integer publishMode;

    @Schema(description = "自定义提示词")
    private String prompt;

}