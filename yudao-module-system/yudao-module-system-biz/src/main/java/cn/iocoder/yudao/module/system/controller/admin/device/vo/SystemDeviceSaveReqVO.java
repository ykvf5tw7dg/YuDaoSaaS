package cn.iocoder.yudao.module.system.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 系统设备新增/修改 Request VO")
@Data
public class SystemDeviceSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "6403")
    private Long id;

    @Schema(description = "设备名", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "设备名不能为空")
    private String name;

    @Schema(description = "序列号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "序列号不能为空")
    private String sn;

    @Schema(description = "品牌", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "品牌不能为空")
    private String brand;

    @Schema(description = "型号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "型号不能为空")
    private String model;

    @Schema(description = "授权", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "授权不能为空")
    private Boolean allowed;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}