package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitPostStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - HRM 招聘职位状态修改 Request VO")
@Data
public class HrmRecruitPostStatusReqVO {

    @Schema(description = "招聘职位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "招聘职位编号不能为空")
    private Long id;

    @Schema(description = "职位状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "职位状态不能为空")
    @InEnum(value = HrmRecruitPostStatusEnum.class, message = "职位状态必须是 {value}")
    private Integer status;

    @Schema(description = "停止原因", example = "岗位暂停")
    private String stopReason;

}
