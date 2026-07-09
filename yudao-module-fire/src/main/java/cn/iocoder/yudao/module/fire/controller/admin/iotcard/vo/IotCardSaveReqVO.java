package cn.iocoder.yudao.module.fire.controller.admin.iotcard.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 物联网卡新增/修改 Request VO")
@Data
public class IotCardSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "21967")
    private Long id;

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
    private LocalDateTime overdueTime;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}