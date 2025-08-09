package cn.iocoder.yudao.module.business.controller.admin.product.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产品管理分页 Request VO")
@Data
public class ProductPageReqVO extends PageParam {

    @Schema(description = "产品分类ID", example = "1024")
    private Long type;

    @Schema(description = "产品名称", example = "芋艿")
    private String name;

    @Schema(description = "别名", example = "芋艿")
    private String aliasName;

    @Schema(description = "名称hash")
    private String hash;

    @Schema(description = "日记图片")
    private String noteImages;

    @Schema(description = "状态", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}