package cn.iocoder.yudao.module.system.controller.admin.webhook.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.*;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - webhook Response VO")
@Data
@ExcelIgnoreUnannotated
public class WebhookRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21600")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "群名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("群名称")
    private String bizName;

    @Schema(description = "通证", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("通证")
    private String accessToken;

    @Schema(description = "加签密钥", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("加签密钥")
    private String secret;

    @Schema(description = "类型（0:钉钉,1:企微,2:飞书）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty(value = "类型（0:钉钉,1:企微,2:飞书）", converter = DictConvert.class)
    @DictFormat("webhook_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String type;

    @Schema(description = "状态（0正常 1关闭）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "状态（0正常 1关闭）", converter = DictConvert.class)
    @DictFormat("infra_boolean_string") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String status;
    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
}