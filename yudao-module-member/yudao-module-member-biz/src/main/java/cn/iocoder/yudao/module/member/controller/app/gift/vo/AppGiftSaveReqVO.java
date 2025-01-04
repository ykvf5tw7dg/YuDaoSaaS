package cn.iocoder.yudao.module.member.controller.app.gift.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Schema(description = "用户 APP - 礼品卡新增/修改 Request VO")
@Data
public class AppGiftSaveReqVO {

    @Schema(description = "礼品卡id", example = "27205")
    private String id;

    @Schema(description = "礼品卡编码", example = "27205")
    private String cardId;

    @Schema(description = "礼品卡名", example = "张三")
    @NotEmpty(message = "礼品卡名不能为空")
    private String name;

    @Schema(description = "金额，单位：分", requiredMode = Schema.RequiredMode.REQUIRED, example = "24934")
    @NotNull(message = "金额，单位：分不能为空")
    private Integer price;

    @Schema(description = "生效开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "生效开始时间不能为空")
    private LocalDateTime validStartTime;

    @Schema(description = "生效结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "生效结束时间不能为空")
    private LocalDateTime validEndTime;

    @Schema(description = "状态", example = "1")  //状态11未领取21已领取31已充值41已作废
    private Integer status;

    @Schema(description = "激活类型", example = "2")    //激活类型11卡密兑换21在线购买
    private Integer takeType;

    @Schema(description = "激活用户编号", example = "15369")
    private Long activeUserId;

    @Schema(description = "激活时间")
    private LocalDateTime activeTime;

    @Schema(description = "使用用户编号", example = "10231")
    private Long useUserId;

    @Schema(description = "使用时间")
    private LocalDateTime useTime;

}