package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.contract;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Schema(description = "管理后台 - HRM 员工合同保存 Request VO")
@Data
public class HrmEmployeeContractSaveReqVO {

    @Schema(description = "合同编号", example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工编号不能为空")
    private Long employeeId;

    @Schema(description = "合同编号", example = "HT-2026-001")
    private String no;

    @Schema(description = "合同类型", example = "1")
    private Integer type;

    @Schema(description = "合同开始时间")
    private LocalDate startTime;

    @Schema(description = "合同结束时间")
    private LocalDate endTime;

    @Schema(description = "期限", example = "36")
    private Integer term;

    @Schema(description = "合同状态", example = "1")
    private Integer status;

    @Schema(description = "签约公司")
    private String signCompany;

    @Schema(description = "合同签订日期")
    private LocalDate signTime;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "是否到期提醒", example = "true")
    private Boolean expireRemind;

    @Schema(description = "附件地址数组")
    private List<String> fileUrls;

    @Schema(description = "排序", example = "1")
    private Integer sort;

}
