package cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - 语音渠道创建/修改 Request VO")
@Data
public class VoiceChannelSaveReqVO {

    @Schema(description = "编号", example = "1024")
    private Long id;

    @Schema(description = "渠道名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "阿里云语音")
    @NotBlank(message = "渠道名称不能为空")
    private String name;

    @Schema(description = "服务商", requiredMode = Schema.RequiredMode.REQUIRED, example = "ALIYUN")
    @NotBlank(message = "服务商不能为空")
    private String provider;

    @Schema(description = "启用状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "启用状态不能为空")
    private Integer status;

    @Schema(description = "AccessKeyId", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @NotBlank(message = "AccessKeyId 不能为空")
    private String accessKeyId;

    @Schema(description = "AccessKeySecret", example = "yuanma")
    private String accessKeySecret;

    @Schema(description = "被叫显号", example = "12345678")
    private String calledShowNumber;

    @Schema(description = "备注", example = "好吃！")
    private String remark;

}
