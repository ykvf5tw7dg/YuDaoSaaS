package cn.iocoder.yudao.module.report.controller.admin.goview.vo.fill;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "管理后台 - GoView 数据填报保存 Request VO")
@Data
public class GoViewFillSaveReqVO {
    private Long id;
    @NotNull(message = "工作空间不能为空")
    private Long workspaceId;
    private Long categoryId;
    @NotBlank(message = "填报名称不能为空")
    @Size(max = 100, message = "填报名称不能超过 100 个字符")
    private String name;
    @NotBlank(message = "填报配置不能为空")
    private String options;
    @NotNull(message = "状态不能为空")
    private Integer status;
    private Integer sort;
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;
}
