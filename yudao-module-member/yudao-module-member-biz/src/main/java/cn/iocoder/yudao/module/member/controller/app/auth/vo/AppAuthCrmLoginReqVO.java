package cn.iocoder.yudao.module.member.controller.app.auth.vo;


import cn.iocoder.yudao.framework.common.validation.Mobile;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import jakarta.validation.constraints.NotEmpty;

@Schema(description = "用户 APP - 手机 + 密码登录 Request VO，客户登录手机号密码必填，邀请码选填")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppAuthCrmLoginReqVO {
    @Schema(description = "手机号", requiredMode = Schema.RequiredMode.REQUIRED, example = "15601691300")
    @NotEmpty(message = "手机号不能为空")
    @Mobile
    private String mobile;

    @Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED, example = "buzhidao")
    @NotEmpty(message = "密码不能为空")
    @Length(min = 4, max = 16, message = "密码长度为 4-16 位")
    private String password;


    @Schema(description = "邀请码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1230")
    private String  inviteCode;
}
