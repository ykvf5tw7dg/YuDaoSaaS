package com.jyc.module.pelegant.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - JD列表分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class JobDescriptionSearchRequest extends PageParam {

    @Schema(description = "职位描述，模糊匹配")
    private String keyword;
}
