package cn.iocoder.yudao.module.fire.controller.admin.devicecontact.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 设备联系人批量关联 Request VO")
@Data
public class DeviceContactBatchReqVO {

    @Schema(description = "企业联系人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3072")
    @NotNull(message = "企业联系人编号不能为空")
    private Long companyContactId;

    @Schema(description = "设备级短信通知开关")
    private Boolean smsNotify;

    @Schema(description = "设备级电话通知开关")
    private Boolean phoneNotify;

}
