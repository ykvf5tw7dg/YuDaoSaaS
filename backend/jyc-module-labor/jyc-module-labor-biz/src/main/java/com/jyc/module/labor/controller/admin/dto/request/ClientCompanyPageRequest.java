package com.jyc.module.labor.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 用工单位列表分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ClientCompanyPageRequest extends PageParam {
    private Long id;

    @Schema(description = "用工单位名称", example = "某某公司")
    private String name;
}
