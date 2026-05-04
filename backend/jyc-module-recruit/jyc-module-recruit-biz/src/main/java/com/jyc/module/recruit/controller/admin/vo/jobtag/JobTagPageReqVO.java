package com.jyc.module.recruit.controller.admin.vo.jobtag;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 职位标签分页请求VO
 */
@Schema(description = "管理后台 - 职位标签分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class JobTagPageReqVO extends PageParam {

    @Schema(description = "标签名称，模糊匹配", example = "急招")
    private String name;

    @Schema(description = "标签类型，模糊匹配", example = "filter")
    private String tagType;
}