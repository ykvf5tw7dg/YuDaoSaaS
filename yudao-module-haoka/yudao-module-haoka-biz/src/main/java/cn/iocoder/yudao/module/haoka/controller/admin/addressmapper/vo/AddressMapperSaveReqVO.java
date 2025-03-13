package cn.iocoder.yudao.module.haoka.controller.admin.addressmapper.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 打卡记录新增/修改 Request VO")
@Data
public class AddressMapperSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11232")
    private Long id;

    @Schema(description = "API来源", requiredMode = Schema.RequiredMode.REQUIRED, example = "22385")
    @NotNull(message = "API来源不能为空")
    private Long apiId;

    @Schema(description = "通用地址编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "通用地址编码不能为空")
    private String commonAddressCode;

    @Schema(description = "AIP地址编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "AIP地址编码不能为空")
    private String apiAddressCode;

}