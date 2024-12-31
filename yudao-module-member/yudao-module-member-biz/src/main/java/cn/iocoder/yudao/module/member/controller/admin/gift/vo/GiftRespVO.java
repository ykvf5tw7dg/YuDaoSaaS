package cn.iocoder.yudao.module.member.controller.admin.gift.vo;

import cn.iocoder.yudao.module.infra.enums.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.member.enums.gift.MemberGiftCardStatusEnum;

@Schema(description = "管理后台 - 礼品卡 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GiftRespVO {

    @Schema(description = "礼品卡编码", example = "27205")
    @ExcelProperty("礼品卡编码")
    private String cardId;

    @Schema(description = "礼品卡密钥")
    private String cardKey;

    @Schema(description = "礼品卡名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("礼品卡名")
    private String name;

    @Schema(description = "金额，单位：分", requiredMode = Schema.RequiredMode.REQUIRED, example = "24934")
    @ExcelProperty("金额，单位：分")
    private Integer price;

    @Schema(description = "生效开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("生效开始时间")
    private LocalDateTime validStartTime;

    @Schema(description = "生效结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("生效结束时间")
    private LocalDateTime validEndTime;

    @Schema(description = "状态", example = "1")
    @ExcelProperty(value = "状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.GIFT_STATUS)
    private Integer status;

    @Schema(description = "激活用户编号", example = "15369")
    @ExcelProperty("激活用户编号")
    private Long activeUserId;

    @Schema(description = "激活时间")
    @ExcelProperty("激活时间")
    private LocalDateTime activeTime;

    @Schema(description = "使用用户编号", example = "10231")
    @ExcelProperty("使用用户编号")
    private Long useUserId;

    @Schema(description = "使用时间")
    @ExcelProperty("使用时间")
    private LocalDateTime useTime;

    @Schema(description = "领取类型", example = "2")
    @ExcelProperty(value = "领取类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.GIFT_TAKE)
    private Integer takeType;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}