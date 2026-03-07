package com.jyc.module.labor.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "考勤分页请求")
public class AttendancePageRequest extends PageParam {
    @Schema(description = "身份证号码", example = "110101199001011234")
    private String idCardNumber;

    @Schema(description = "员工姓名", example = "张三")
    private String username;

    @Schema(description = "派遣单位", example = "XX劳务派遣公司")
    private String dispatchCompany;

    @Schema(description = "考勤周期(YYYY-MM)", example = "2025-06")
    private String attendancePeriod;
}
