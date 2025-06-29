package com.jyc.module.labor.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "社保信息分页请求")
public class InsurancePageRequest extends PageParam {

    @Schema(description = "员工ID")
    private Long employeeId;

    @Schema(description = "用工单位")
    private String company;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "身份证号")
    private String idNumber;
}
