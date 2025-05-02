package com.jyc.module.pms.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 项目列表分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProjectPageRequest extends PageParam {

    @Schema(description = "项目名称", example = "xxx项目")
    private String name;

    @Schema(description = "项目类型", example = "100")
    private String type; // 项目类型，为 null 时则表示全部

    @Schema(description = "项目状态", example = "true")
    private String status;

}
