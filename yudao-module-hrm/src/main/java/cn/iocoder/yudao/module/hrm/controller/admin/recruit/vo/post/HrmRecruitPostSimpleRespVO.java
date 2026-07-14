package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - HRM 招聘职位精简 Response VO")
@Data
public class HrmRecruitPostSimpleRespVO {

    @Schema(description = "招聘职位编号", example = "1024")
    private Long id;

    @Schema(description = "职位名称", example = "Java 开发工程师")
    private String postName;

    @Schema(description = "职位状态", example = "1")
    private Integer status;

}
