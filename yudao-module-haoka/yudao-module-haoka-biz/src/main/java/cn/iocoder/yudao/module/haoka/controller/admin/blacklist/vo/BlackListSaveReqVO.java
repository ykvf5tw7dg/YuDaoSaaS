package cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 黑名单新增/修改 Request VO")
@Data
public class BlackListSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19320")
    private Long id;

    @Schema(description = "运营商")
    private Integer operation;

    @Schema(description = "收货地址电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "收货地址电话不能为空")
    private String addressPhone;

    @Schema(description = "身份证", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "身份证不能为空")
    private String personIdCard;

    @Schema(description = "部门ID", example = "21276")
    private Long deptId;

}