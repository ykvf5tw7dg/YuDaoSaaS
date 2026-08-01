package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.record.HrmAttendanceClockSourceEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.record.HrmAttendanceClockStageEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.record.HrmAttendanceClockStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.record.HrmAttendanceClockTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 打卡记录保存 Request VO")
@Data
public class HrmAttendanceClockSaveReqVO {

    @Schema(description = "打卡记录编号", example = "1024")
    private Long id;

    @Schema(description = "打卡员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1001")
    @NotNull(message = "打卡员工不能为空")
    private Long employeeId;

    @Schema(description = "打卡时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "打卡时间不能为空")
    private LocalDateTime clockTime;

    @Schema(description = "打卡类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "打卡类型不能为空")
    @InEnum(value = HrmAttendanceClockTypeEnum.class, message = "打卡类型必须是 {value}")
    private Integer type;

    @Schema(description = "应打卡时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "应打卡时间不能为空")
    private LocalDateTime attendanceTime;

    @Schema(description = "打卡来源", example = "2")
    @InEnum(value = HrmAttendanceClockSourceEnum.class, message = "打卡来源必须是 {value}")
    private Integer sourceType;

    @Schema(description = "打卡状态", example = "1")
    @InEnum(value = HrmAttendanceClockStatusEnum.class, message = "打卡状态必须是 {value}")
    private Integer status;

    @Schema(description = "打卡阶段", example = "1")
    @InEnum(value = HrmAttendanceClockStageEnum.class, message = "打卡阶段必须是 {value}")
    private Integer stage;

    @Schema(description = "打卡地址", example = "总部大楼")
    private String address;

    @Schema(description = "经度", example = "121.473701")
    private BigDecimal longitude;

    @Schema(description = "纬度", example = "31.230416")
    private BigDecimal latitude;

    @Schema(description = "WiFi 名称", example = "office_wifi")
    private String ssid;

    @Schema(description = "WiFi MAC 地址", example = "00:11:22:33:44:55")
    private String mac;

    @Schema(description = "备注", example = "手工补卡")
    private String remark;

}
