package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 招聘职位 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmRecruitPostRespVO extends HrmRecruitPostBaseVO {

    @Schema(description = "招聘职位编号", example = "1024")
    private Long id;

    @Schema(description = "职位状态", example = "1")
    private Integer status;

    @Schema(description = "停止原因", example = "岗位暂停")
    private String stopReason;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
