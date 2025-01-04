package cn.iocoder.yudao.module.member.controller.admin.giftrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 礼品卡记录新增/修改 Request VO")
@Data
public class MemberGiftRecordSaveReqVO {

    @Schema(description = "自增主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24535")
    private Long id;

    @Schema(description = "用户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "30402")
    @NotNull(message = "用户编号不能为空")
    private Long userId;

    @Schema(description = "业务编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "22706")
    private String bizId;

    @Schema(description = "业务类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer bizType;

    @Schema(description = "变动标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "变动标题不能为空")
    private String title;

    @Schema(description = "变动描述", example = "你猜")
    private String description;

    @Schema(description = "变动值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "变动值不能为空")
    private Integer gift;

    @Schema(description = "变动后的余额分", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "变动后的余额分不能为空")
    private Integer totalGift;

}