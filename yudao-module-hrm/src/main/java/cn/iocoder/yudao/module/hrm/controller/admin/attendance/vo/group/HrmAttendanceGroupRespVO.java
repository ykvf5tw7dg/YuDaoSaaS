package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group;

import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.point.HrmAttendancePointRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.wifi.HrmAttendanceWifiRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - HRM 考勤组 Response VO")
@Data
public class HrmAttendanceGroupRespVO {

    @Schema(description = "考勤组编号", example = "1024")
    private Long id;

    @Schema(description = "名称", example = "总部考勤组")
    private String name;

    @Schema(description = "工作时长，单位小时", example = "8")
    private BigDecimal dailyTime;

    @Schema(description = "考勤规则编号")
    private Long ruleId;

    @Schema(description = "考勤规则名称", example = "标准考勤规则")
    private String ruleName;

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

    // TODO DONE @AI：保留独立 VO，保存和响应共用相同的特殊日期数据结构，避免重复定义。
    @Schema(description = "特殊日期设置数组")
    private List<HrmAttendanceGroupSpecialDateVO> specialDateSetting;

    @Schema(description = "部门范围")
    private List<Long> deptIds;

    @Schema(description = "员工范围")
    private List<Long> employeeIds;

    @Schema(description = "每周班次设置，保存班次编号列表")
    private List<Long> shiftSetting;

    @Schema(description = "打卡地点")
    private List<HrmAttendancePointRespVO> pointList;

    @Schema(description = "打卡 WiFi")
    private List<HrmAttendanceWifiRespVO> wifiList;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
