package cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 语音渠道精简 Response VO")
@Data
public class VoiceChannelSimpleRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "渠道名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "阿里云语音")
    private String name;

    @Schema(description = "服务商", requiredMode = Schema.RequiredMode.REQUIRED, example = "ALIYUN")
    private String provider;

}
