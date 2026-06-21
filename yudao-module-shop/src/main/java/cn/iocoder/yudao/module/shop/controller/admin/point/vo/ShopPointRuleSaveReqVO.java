package cn.iocoder.yudao.module.shop.controller.admin.point.vo;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 积分规则新增/修改 Request VO")
@Data
public class ShopPointRuleSaveReqVO {

    @Schema(description = "规则编号", example = "1024")
    private Long id;

    @Schema(description = "规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "默认积分规则")
    @NotBlank(message = "规则名称不能为空")
    @Size(max = 100, message = "规则名称不能超过 100 个字符")
    private String name;

    @Schema(description = "积分比例，例如每 1 元获得多少积分", requiredMode = Schema.RequiredMode.REQUIRED, example = "1.0000")
    @NotNull(message = "积分比例不能为空")
    @DecimalMin(value = "0.0000", message = "积分比例不能小于 0")
    private BigDecimal rate;

    @Schema(description = "舍入方式：10 向下取整，20 四舍五入，30 向上取整", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "舍入方式不能为空")
    private Integer roundingMode;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "状态不能为空")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

    @Schema(description = "生效开始时间，便于后续节日活动自动启停")
    private LocalDateTime effectiveStartTime;

    @Schema(description = "生效结束时间，便于后续节日活动自动启停")
    private LocalDateTime effectiveEndTime;

    @Schema(description = "备注", example = "订单结算时保存快照")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

}
