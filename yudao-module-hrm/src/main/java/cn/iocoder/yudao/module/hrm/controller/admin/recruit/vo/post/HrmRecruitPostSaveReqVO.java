package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - HRM 招聘职位新增/修改 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmRecruitPostSaveReqVO extends HrmRecruitPostBaseVO {

    @Schema(description = "招聘职位编号", example = "1024")
    private Long id;

}
