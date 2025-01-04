package cn.iocoder.yudao.module.member.controller.admin.giftrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 礼品卡记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MemberGiftRecordRespVO {

    @Schema(description = "自增主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24535")
    @ExcelProperty("自增主键")
    private Long id;

    @Schema(description = "用户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "30402")
    @ExcelProperty("用户编号")
    private Long userId;

    @Schema(description = "昵称", example = "张三")
    private String nickname;

    @Schema(description = "业务编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "22706")
    private String bizId;

    @Schema(description = "业务类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer bizType;

    @Schema(description = "变动标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("变动标题")
    private String title;

    @Schema(description = "变动描述", example = "你猜")
    @ExcelProperty("变动描述")
    private String description;

    @Schema(description = "变动值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("变动值")
    private Integer gift;

    @Schema(description = "变动后的余额分", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("变动后的余额分")
    private Integer totalGift;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}