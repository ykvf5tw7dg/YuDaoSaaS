package cn.iocoder.yudao.module.fire.controller.admin.devicecontact.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 设备联系人新增/修改 Request VO")
@Data
public class DeviceContactSaveReqVO {

    @Schema(description = "编号", example = "1024")
    private Long id;

    @Schema(description = "设备编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    @NotNull(message = "设备编号不能为空")
    private Long deviceId;

    @Schema(description = "企业联系人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3072")
    @NotNull(message = "企业联系人编号不能为空")
    private Long companyContactId;

    @Schema(description = "联系人姓名（快照，自动从企业联系人填充）")
    private String name;

    @Schema(description = "联系电话（快照，自动从企业联系人填充）")
    private String phone;

    @Schema(description = "设备级短信通知开关")
    private Boolean smsNotify;

    @Schema(description = "设备级电话通知开关")
    private Boolean phoneNotify;

}
