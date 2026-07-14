package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 招聘候选人 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmRecruitCandidateRespVO extends HrmRecruitCandidateBaseVO {

    @Schema(description = "候选人编号", example = "1024")
    private Long id;

    @Schema(description = "候选人状态", example = "1")
    private Integer status;

    @Schema(description = "淘汰原因", example = "技能不匹配")
    private String eliminate;

    @Schema(description = "状态更新时间")
    private LocalDateTime statusUpdateTime;

    @Schema(description = "入职时间")
    private LocalDateTime entryTime;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
