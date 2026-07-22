package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.rule;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 考勤规则 Response VO")
@Data
public class HrmAttendanceRuleRespVO {

    @Schema(description = "规则编号", example = "1024")
    private Long id;

    @Schema(description = "规则名称", example = "标准考勤规则")
    private String name;

    @Schema(description = "迟到规则方式")
    private Integer lateRuleMethod;

    @Schema(description = "迟到扣款金额")
    private BigDecimal lateDeductMoney;

    @Schema(description = "早退规则方式")
    private Integer earlyRuleMethod;

    @Schema(description = "早退扣款金额")
    private BigDecimal earlyDeductMoney;

    @Schema(description = "缺卡规则方式")
    private Integer misscardRuleMethod;

    @Schema(description = "缺卡扣款金额")
    private BigDecimal misscardDeductMoney;

    @Schema(description = "旷工规则方式")
    private Integer absenteeismRuleMethod;

    @Schema(description = "旷工扣款金额")
    private BigDecimal absenteeismDeductMoney;

    @Schema(description = "个性化设置")
    private Boolean personalization;

    @Schema(description = "迟到分钟数或次数")
    private Integer lateMinutesOrCounts;

    @Schema(description = "早退分钟数或次数")
    private Integer earlyMinutesOrCounts;

    @Schema(description = "是否默认规则")
    private Boolean defaultSetting;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
