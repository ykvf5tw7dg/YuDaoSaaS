package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - HRM 招聘渠道精简 Response VO")
@Data
public class HrmRecruitChannelSimpleRespVO {

    @Schema(description = "招聘渠道编号", example = "1024")
    private Long id;

    @Schema(description = "渠道名称", example = "BOSS直聘")
    private String name;

    @Schema(description = "状态，参见 common_status", example = "0")
    private Integer status;

}
