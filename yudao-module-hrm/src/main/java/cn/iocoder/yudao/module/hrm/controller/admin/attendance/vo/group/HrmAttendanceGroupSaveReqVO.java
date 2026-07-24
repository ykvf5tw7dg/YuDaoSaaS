package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.group;

import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceGroupDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 考勤组保存 Request VO")
@Data
public class HrmAttendanceGroupSaveReqVO {

    @Schema(description = "考勤组编号", example = "1024")
    private Long id;

    @Schema(description = "名称", example = "总部考勤组")
    @NotBlank(message = "考勤组名称不能为空")
    private String name;

    @Schema(description = "是否启用 WiFi 打卡")
    @NotNull(message = "是否启用 WiFi 打卡不能为空")
    private Boolean openWifiCard;

    @Schema(description = "是否启用定位打卡")
    @NotNull(message = "是否启用定位打卡不能为空")
    private Boolean openPointCard;

    @Schema(description = "是否法定节假日休息")
    @NotNull(message = "是否法定节假日休息不能为空")
    private Boolean rest;

    @Schema(description = "特殊日期设置数组")
    @Valid
    @NotNull(message = "特殊日期设置不能为空")
    private List<HrmAttendanceGroupDO.SpecialDate> specialDates;

    @Schema(description = "部门范围")
    @NotNull(message = "部门范围不能为空")
    private List<@NotNull(message = "部门编号不能为空") Long> deptIds;

    @Schema(description = "员工范围")
    @NotNull(message = "员工范围不能为空")
    private List<@NotNull(message = "员工编号不能为空") Long> employeeIds;

    @Schema(description = "班次配置")
    @Valid
    @NotEmpty(message = "班次配置不能为空")
    private List<HrmAttendanceGroupDO.Shift> shifts;

    @Schema(description = "打卡地点")
    @Valid
    @NotNull(message = "打卡地点不能为空")
    private List<HrmAttendanceGroupDO.Point> points;

    @Schema(description = "打卡 WiFi")
    @Valid
    @NotNull(message = "打卡 WiFi 不能为空")
    private List<HrmAttendanceGroupDO.Wifi> wifis;

}
