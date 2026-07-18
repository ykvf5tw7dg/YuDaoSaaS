package cn.iocoder.yudao.module.report.controller.admin.goview.vo.data;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - GoView 数据表预览 Request VO")
@Data
public class GoViewDataPreviewTableReqVO {

    @NotNull(message = "数据源编号不能为空")
    private Long datasourceId;

    @NotBlank(message = "数据表名不能为空")
    private String tableName;

    private Integer maxRows;

}
