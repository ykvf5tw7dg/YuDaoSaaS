package cn.iocoder.yudao.module.report.controller.admin.goview.vo.projectmember;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - GoView 项目协作者添加 Request VO")
@Data
public class GoViewProjectMemberSaveReqVO {

    @NotNull(message = "项目编号不能为空")
    private Long projectId;

    @NotEmpty(message = "用户编号不能为空")
    private String userId;

    @NotEmpty(message = "协作权限不能为空")
    private String permission;
}
