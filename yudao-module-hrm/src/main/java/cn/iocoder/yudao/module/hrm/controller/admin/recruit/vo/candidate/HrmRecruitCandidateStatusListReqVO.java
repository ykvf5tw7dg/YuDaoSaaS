package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

// TODO @AI：应该带上 Update 关键字
@Schema(description = "管理后台 - HRM 招聘候选人状态批量修改 Request VO")
@Data
public class HrmRecruitCandidateStatusListReqVO {

    @Schema(description = "候选人编号数组", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1024, 1025]")
    @NotEmpty(message = "候选人编号不能为空")
    private List<Long> ids;

    @Schema(description = "候选人状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "候选人状态不能为空")
    @InEnum(value = HrmRecruitCandidateStatusEnum.class, message = "候选人状态必须是 {value}")
    private Integer status;

}
