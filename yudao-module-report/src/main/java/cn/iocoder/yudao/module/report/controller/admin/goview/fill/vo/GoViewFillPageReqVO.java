package cn.iocoder.yudao.module.report.controller.admin.goview.fill.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - GoView 数据填报分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class GoViewFillPageReqVO extends PageParam {
    private Long workspaceId;
    private Long categoryId;
    private String name;
    private Integer status;
}
