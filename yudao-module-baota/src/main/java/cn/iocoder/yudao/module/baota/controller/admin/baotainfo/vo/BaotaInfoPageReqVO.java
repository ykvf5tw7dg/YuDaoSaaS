package cn.iocoder.yudao.module.baota.controller.admin.baotainfo.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 客户宝塔信息分页 Request VO")
@Data
public class BaotaInfoPageReqVO extends PageParam {

    @Schema(description = "客户名称", example = "张三")
    private String customerName;

    @Schema(description = "宝塔面板URL", example = "https://www.iocoder.cn")
    private String baotaUrl;

    @Schema(description = "公网IP（支持IPv4/IPv6）")
    private String publicIp;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "状态（0正常 1停用）", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
