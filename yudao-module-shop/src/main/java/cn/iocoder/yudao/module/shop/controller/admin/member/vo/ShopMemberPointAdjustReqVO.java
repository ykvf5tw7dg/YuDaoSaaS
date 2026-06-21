package cn.iocoder.yudao.module.shop.controller.admin.member.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "管理后台 - 会员积分调整 Request VO")
@Data
public class ShopMemberPointAdjustReqVO {

    @Schema(description = "会员编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "会员编号不能为空")
    private Long memberId;

    @Schema(description = "积分变动值，正数增加，负数减少", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "积分变动值不能为空")
    private Integer pointDelta;

    @Schema(description = "调整原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "手动修正")
    @NotBlank(message = "调整原因不能为空")
    @Size(max = 500, message = "调整原因不能超过 500 个字符")
    private String reason;

}
