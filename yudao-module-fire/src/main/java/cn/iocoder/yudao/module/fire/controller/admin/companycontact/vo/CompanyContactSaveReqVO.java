package cn.iocoder.yudao.module.fire.controller.admin.companycontact.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 企业联系人新增/修改 Request VO")
@Data
public class CompanyContactSaveReqVO {

    @Schema(description = "编号", example = "1024")
    private Long id;

    @Schema(description = "设备编号（用于推导企业编号）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotNull(message = "设备编号不能为空")
    private Long deviceId;

    @Schema(description = "联系人姓名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "联系人姓名不能为空")
    @Size(max = 50, message = "联系人姓名长度不能超过50个字符")
    private String name;

    @Schema(description = "联系电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "联系电话不能为空")
    private String phone;

    @Schema(description = "企业级短信通知总开关")
    private Boolean smsNotify;

    @Schema(description = "企业级电话通知总开关")
    private Boolean phoneNotify;

}
