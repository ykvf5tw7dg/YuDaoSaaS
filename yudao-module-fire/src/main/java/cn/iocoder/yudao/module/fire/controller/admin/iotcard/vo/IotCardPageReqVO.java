package cn.iocoder.yudao.module.fire.controller.admin.iotcard.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 物联网卡分页 Request VO")
@Data
public class IotCardPageReqVO extends PageParam {

    @Schema(description = "企业名称", example = "赵六")
    private String enterpriseName;

    @Schema(description = "设备SN")
    private String deviceSn;

    @Schema(description = "运营商")
    private String operator;

    @Schema(description = "ICCID", example = "2360")
    private String iccid;

    @Schema(description = "IMSI")
    private String imsi;

    @Schema(description = "MSISDN")
    private String msisdn;

    @Schema(description = "卡类型", example = "2")
    private String cardType;

    @Schema(description = "卡状态", example = "2")
    private String cardStatus;

    @Schema(description = "逾期状态", example = "2")
    private String overdueStatus;

    @Schema(description = "逾期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] overdueTime;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}