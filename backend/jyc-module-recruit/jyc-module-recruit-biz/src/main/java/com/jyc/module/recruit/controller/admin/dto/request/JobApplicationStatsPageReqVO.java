package com.jyc.module.recruit.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "职位申请统计分页查询")
public class JobApplicationStatsPageReqVO extends PageParam {

    @Schema(description = "开始日期 yyyy-MM-dd", example = "2026-01-01")
    private String startDate;

    @Schema(description = "结束日期 yyyy-MM-dd", example = "2026-12-31")
    private String endDate;

    @Schema(description = "公司ID筛选", example = "1")
    private Integer companyId;
}
