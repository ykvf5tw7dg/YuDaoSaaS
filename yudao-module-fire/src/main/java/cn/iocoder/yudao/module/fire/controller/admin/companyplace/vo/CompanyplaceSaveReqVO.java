package cn.iocoder.yudao.module.fire.controller.admin.companyplace.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 场所新增/修改 Request VO")
@Data
public class CompanyplaceSaveReqVO {

    @Schema(description = "场所主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "所属企业ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所属企业ID不能为空")
    private Long companyId;

    @Schema(description = "场所名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "场所名称不能为空")
    private String name;

    @Schema(description = "区域编码（行政区划编码）")
    private String addrCode;

    @Schema(description = "区域名称（如：广东省-东莞市-常平镇）")
    private String areaName;

    @Schema(description = "场所详细地址")
    private String address;

    @Schema(description = "纬度")
    private String latitude;

    @Schema(description = "经度")
    private String longitude;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "0停用 1正常")
    private String status;

}