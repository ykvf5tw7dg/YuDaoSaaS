package com.jyc.module.recruit.controller.admin.vo.poster;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 海报模板分页请求VO
 */
@Schema(description = "管理后台 - 海报模板分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class PosterTemplatePageReqVO extends PageParam {

    @Schema(description = "模板名称，模糊匹配", example = "岗位分享")
    private String name;

    @Schema(description = "状态：1-启用，0-禁用", example = "1")
    private Boolean status;
}