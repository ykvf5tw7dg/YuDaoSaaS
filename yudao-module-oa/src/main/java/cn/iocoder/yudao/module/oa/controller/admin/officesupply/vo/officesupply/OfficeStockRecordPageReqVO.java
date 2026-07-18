package cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply;

import lombok.*;

import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 出入库记录分页 Request VO")
@Data
public class OfficeStockRecordPageReqVO extends PageParam {

    @Schema(description = "物品ID", example = "1")
    private Long supplyId;

    @Schema(description = "记录类型", example = "out")
    private String recordType;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
