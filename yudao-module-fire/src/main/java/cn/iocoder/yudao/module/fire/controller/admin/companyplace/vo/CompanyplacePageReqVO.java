package cn.iocoder.yudao.module.fire.controller.admin.companyplace.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 场所分页 Request VO")
@Data
public class CompanyplacePageReqVO extends PageParam {

    @Schema(description = "所属企业ID")
    private Long companyId;

    @Schema(description = "场所名称")
    private String name;

    @Schema(description = "场所详细地址")
    private String address;

    @Schema(description = "纬度")
    private String latitude;

    @Schema(description = "经度")
    private String longitude;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "0停用 1正常")
    private Boolean status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}