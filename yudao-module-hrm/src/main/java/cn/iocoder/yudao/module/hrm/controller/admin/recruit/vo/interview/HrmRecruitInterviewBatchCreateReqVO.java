package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - HRM 招聘面试批量创建 Request VO")
@Data
public class HrmRecruitInterviewBatchCreateReqVO {

    @Schema(description = "候选人编号数组", requiredMode = Schema.RequiredMode.REQUIRED,
            example = "[1024, 1025]")
    @NotEmpty(message = "候选人编号不能为空")
    private List<@NotNull(message = "候选人编号不能为空") Long> candidateIds;

    @Schema(description = "面试方式", example = "1")
    private Integer type;

    @Schema(description = "主面试官员工编号", example = "1")
    private Long interviewEmployeeId;

    @Schema(description = "其他面试官员工编号数组", example = "[2, 3]")
    private List<Long> otherInterviewEmployeeIds;

    @Schema(description = "面试时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime interviewTime;

    @Schema(description = "面试地址", example = "上海会议室 A")
    private String address;

    @Schema(description = "备注", example = "请带作品集")
    private String remark;

}
