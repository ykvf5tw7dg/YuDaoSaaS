package cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply;

import lombok.*;

import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 办公用品分页 Request VO")
@Data
public class OfficeSupplyPageReqVO extends PageParam {

    @Schema(description = "名称", example = "A4打印纸")
    private String name;

    @Schema(description = "分类", example = "stationery")
    private String category;

    @Schema(description = "状态（0正常 1停用）")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
