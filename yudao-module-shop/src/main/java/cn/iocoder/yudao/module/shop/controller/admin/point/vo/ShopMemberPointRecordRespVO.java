package cn.iocoder.yudao.module.shop.controller.admin.point.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 会员积分流水 Response VO")
@Data
public class ShopMemberPointRecordRespVO {

    @Schema(description = "流水编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "会员编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long memberId;

    @Schema(description = "业务类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer bizType;

    @Schema(description = "业务编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private String bizId;

    @Schema(description = "业务单号", example = "XS202606081200000001")
    private String bizNo;

    @Schema(description = "变动积分", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer pointDelta;

    @Schema(description = "变动后积分", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    private Integer pointAfter;

    @Schema(description = "变动原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "购买商品获得积分")
    private String reason;

    @Schema(description = "参与积分计算的实付金额", example = "10.00")
    private BigDecimal paidAmount;

    @Schema(description = "积分规则编号快照")
    private Long ruleId;

    @Schema(description = "积分规则名称快照")
    private String ruleName;

    @Schema(description = "积分比例快照")
    private BigDecimal ruleRate;

    @Schema(description = "舍入方式快照")
    private Integer roundingMode;

    @Schema(description = "积分规则完整快照 JSON")
    private String ruleSnapshot;

    @Schema(description = "操作人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long operatorId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
