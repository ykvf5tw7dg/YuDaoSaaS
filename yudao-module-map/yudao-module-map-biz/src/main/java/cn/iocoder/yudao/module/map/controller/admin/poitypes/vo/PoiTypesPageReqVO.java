package cn.iocoder.yudao.module.map.controller.admin.poitypes.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - POI类型分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PoiTypesPageReqVO extends PageParam {

    @Schema(description = "描述", example = "随便")
    private String description;

    @Schema(description = "类别编号", example = "2")
    private String newType;

    @Schema(description = "大类_中文")
    private String bigCategoryCn;

    @Schema(description = "中类_中文")
    private String midCategoryCn;

    @Schema(description = "小类_中文")
    private String subCategoryCn;

    @Schema(description = "大类_英文")
    private String bigCategoryEn;

    @Schema(description = "中类_英文")
    private String midCategoryEn;

    @Schema(description = "小类_英文")
    private String subCategoryEn;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}