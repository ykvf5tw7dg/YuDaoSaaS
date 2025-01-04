package cn.iocoder.yudao.module.member.controller.admin.gift.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 礼品卡新增/修改 Request VO")
@Data
public class GiftSaveReqVO {

    @Schema(description = "礼品卡id", example = "27205")
    private String id;

    @Schema(description = "礼品卡编码", example = "27205")
    private String cardId;

    @Schema(description = "礼品卡名", example = "张三")
    private String name;

    @Schema(description = "金额，单位：分", requiredMode = Schema.RequiredMode.REQUIRED, example = "24934")
    @NotNull(message = "金额，单位：分不能为空")
    private Integer price;

    @Schema(description = "生效开始时间")
    private LocalDateTime validStartTime;

    @Schema(description = "生效结束时间")
    private LocalDateTime validEndTime;

    @Schema(description = "状态", example = "1")
    private Integer status;

    @Schema(description = "激活用户编号", example = "15369")
    private Long activeUserId;

    @Schema(description = "激活时间")
    private LocalDateTime activeTime;

    @Schema(description = "使用用户编号", example = "10231")
    private Long useUserId;

    @Schema(description = "使用时间")
    private LocalDateTime useTime;

    @Schema(description = "领取类型", example = "2")
    private Integer takeType;

}