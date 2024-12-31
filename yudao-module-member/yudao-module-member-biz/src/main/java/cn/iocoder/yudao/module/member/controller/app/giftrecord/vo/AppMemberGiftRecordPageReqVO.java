package cn.iocoder.yudao.module.member.controller.app.giftrecord.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "用户 App - 礼品卡记录分页 Request VO")
@Data
public class AppMemberGiftRecordPageReqVO extends PageParam {

    @Schema(description = "是否增加余额", example = "true")
    private Boolean addStatus; // true - 增加；false - 减少；null - 不筛选

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @Schema(description = "创建时间范围")
    private LocalDateTime[] createTime;

}
