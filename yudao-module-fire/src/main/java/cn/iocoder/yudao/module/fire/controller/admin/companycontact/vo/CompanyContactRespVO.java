package cn.iocoder.yudao.module.fire.controller.admin.companycontact.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 企业联系人 Response VO")
@Data
public class CompanyContactRespVO {

    @Schema(description = "编号", example = "1024")
    private Long id;

    @Schema(description = "企业编号", example = "2048")
    private Long enterpriseId;

    @Schema(description = "联系人姓名")
    private String name;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "企业级短信通知总开关")
    private Boolean smsNotify;

    @Schema(description = "企业级电话通知总开关")
    private Boolean phoneNotify;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
