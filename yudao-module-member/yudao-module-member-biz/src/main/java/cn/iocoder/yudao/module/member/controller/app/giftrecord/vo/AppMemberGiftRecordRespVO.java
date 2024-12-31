package cn.iocoder.yudao.module.member.controller.app.giftrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "用户 APP - 礼品卡记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AppMemberGiftRecordRespVO {

    @Schema(description = "自增主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24535")
    @ExcelProperty("自增主键")
    private Long id;

    @Schema(description = "变动标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("变动标题")
    private String title;

    @Schema(description = "变动描述", example = "你猜")
    @ExcelProperty("变动描述")
    private String description;

    @Schema(description = "变动值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("变动值")
    private Integer gift;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}