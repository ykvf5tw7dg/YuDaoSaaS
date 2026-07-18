package cn.iocoder.yudao.module.report.controller.admin.goview.fill.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "管理后台 - GoView 填报数据保存 Request VO")
@Data
public class GoViewFillDataSaveReqVO {
    private Long id;
    @NotNull(message = "填报编号不能为空")
    private Long fillId;
    @NotBlank(message = "填报数据不能为空")
    private String dataJson;
    private Integer status;
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;
}
