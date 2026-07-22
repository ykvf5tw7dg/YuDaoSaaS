package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group;

import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.point.HrmAttendancePointSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.wifi.HrmAttendanceWifiSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - HRM 考勤组保存 Request VO")
@Data
public class HrmAttendanceGroupSaveReqVO {

    @Schema(description = "考勤组编号", example = "1024")
    private Long id;

    @Schema(description = "名称", example = "总部考勤组")
    @NotBlank(message = "考勤组名称不能为空")
    private String name;

    @Schema(description = "工作时长，单位小时", example = "8")
    @NotNull(message = "工作时长不能为空")
    @DecimalMin(value = "0.01", message = "工作时长必须大于等于 0.01 小时")
    @DecimalMax(value = "24", message = "工作时长不能超过 24 小时")
    private BigDecimal dailyTime;

    @Schema(description = "考勤规则编号")
    @NotNull(message = "考勤规则不能为空")
    private Long ruleId;

    @Schema(description = "是否启用 WiFi 打卡")
    private Boolean openWifiCard;

    @Schema(description = "是否启用定位打卡")
    private Boolean openPointCard;

    @Schema(description = "是否自动打卡")
    private Boolean autoCard;

    @Schema(description = "是否法定节假日休息")
    private Boolean rest;

    @Schema(description = "是否默认配置")
    private Boolean defaultSetting;

    @Schema(description = "生效时间")
    private LocalDateTime effectTime;

    @Schema(description = "特殊日期设置数组")
    @Valid
    private List<HrmAttendanceGroupSpecialDateVO> specialDateSetting;

    @Schema(description = "部门范围")
    private List<Long> deptIds;

    @Schema(description = "员工范围")
    private List<Long> employeeIds;

    @Schema(description = "每周班次设置，保存班次编号列表")
    private List<Long> shiftSetting;

    // TODO @AI：是不是参考别的模块，
    @Schema(description = "打卡地点")
    private List<HrmAttendancePointSaveReqVO> pointList;

    @Schema(description = "打卡 WiFi")
    private List<HrmAttendanceWifiSaveReqVO> wifiList;

}
