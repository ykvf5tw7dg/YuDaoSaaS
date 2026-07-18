package cn.iocoder.yudao.module.report.controller.admin.goview.vo.projectmember;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - GoView 项目协作者权限更新 Request VO")
@Data
public class GoViewProjectMemberUpdateReqVO {

    @NotNull(message = "协作者编号不能为空")
    private Long id;

    @NotEmpty(message = "协作权限不能为空")
    private String permission;
}
