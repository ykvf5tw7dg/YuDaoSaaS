package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group;

import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.config.HrmAttendanceGroupDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - HRM 考勤组 Response VO")
@Data
public class HrmAttendanceGroupRespVO {

    @Schema(description = "考勤组编号", example = "1024")
    private Long id;

    @Schema(description = "名称", example = "总部考勤组")
    private String name;

    @Schema(description = "是否启用 WiFi 打卡")
    private Boolean openWifiCard;

    @Schema(description = "是否启用定位打卡")
    private Boolean openPointCard;

    @Schema(description = "是否法定节假日休息")
    private Boolean rest;

    @Schema(description = "是否默认配置")
    private Boolean defaultStatus;

    @Schema(description = "特殊日期设置数组")
    private List<HrmAttendanceGroupDO.SpecialDate> specialDates;

    @Schema(description = "部门范围")
    private List<Long> deptIds;

    @Schema(description = "适用部门名称")
    private List<String> deptNames;

    @Schema(description = "员工范围")
    private List<Long> employeeIds;

    @Schema(description = "适用员工名称")
    private List<String> employeeNames;

    @Schema(description = "班次配置")
    private List<HrmAttendanceGroupDO.Shift> shifts;

    @Schema(description = "打卡地点")
    private List<HrmAttendanceGroupDO.Point> points;

    @Schema(description = "打卡 WiFi")
    private List<HrmAttendanceGroupDO.Wifi> wifis;

    @Schema(description = "扣款规则")
    private HrmAttendanceGroupDO.DeductRule deductRule;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
