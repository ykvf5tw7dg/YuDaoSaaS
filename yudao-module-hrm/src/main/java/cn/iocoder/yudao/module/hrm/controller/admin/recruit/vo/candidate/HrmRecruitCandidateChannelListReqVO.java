package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

// TODO @AI：应该带上 Update 关键字
@Schema(description = "管理后台 - HRM 招聘候选人渠道批量修改 Request VO")
@Data
public class HrmRecruitCandidateChannelListReqVO {

    @Schema(description = "候选人编号数组", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1024, 1025]")
    @NotEmpty(message = "候选人编号不能为空")
    private List<Long> ids;

    @Schema(description = "招聘渠道编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "招聘渠道编号不能为空")
    private Long channelId;

}
