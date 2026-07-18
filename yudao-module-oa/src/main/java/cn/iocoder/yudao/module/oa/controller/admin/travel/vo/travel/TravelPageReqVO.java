package cn.iocoder.yudao.module.oa.controller.admin.travel.vo.travel;

import lombok.*;

import java.time.LocalDate;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 出差管理分页 Request VO")
@Data
public class TravelPageReqVO extends PageParam {

    @Schema(description = "出差事由", example = "客户拜访")
    private String title;

    @Schema(description = "出差人姓名", example = "张三")
    private String travelerName;

    @Schema(description = "目的地城市", example = "北京")
    private String destination;

    @Schema(description = "开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate[] startDate;

    @Schema(description = "结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate[] endDate;

    @Schema(description = "状态：draft-草稿, active-出差中, completed-已完成, cancelled-已取消", example = "draft")
    private String status;

    @Schema(description = "出行方式：plane-飞机, train-火车, car-汽车, self-drive-自驾", example = "plane")
    private String transportType;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
