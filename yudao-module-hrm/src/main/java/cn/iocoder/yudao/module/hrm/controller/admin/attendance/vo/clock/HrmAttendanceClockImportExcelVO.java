package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.hrm.enums.DictTypeConstants;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 考勤打卡记录 Excel 导入 VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ExcelIgnoreUnannotated
public class HrmAttendanceClockImportExcelVO {

    @ExcelProperty("员工编号")
    @Schema(description = "员工编号")
    private Long employeeId;

    @ExcelProperty("工号")
    @Schema(description = "工号")
    private String jobNumber;

    @ExcelProperty(value = "打卡类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.HRM_ATTENDANCE_CLOCK_TYPE)
    @Schema(description = "打卡类型")
    private Integer type;

    @ExcelProperty("应打卡时间")
    @Schema(description = "应打卡时间")
    private LocalDateTime attendanceTime;

    @ExcelProperty("打卡时间")
    @Schema(description = "打卡时间")
    private LocalDateTime clockTime;

    @ExcelProperty(value = "打卡来源", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.HRM_ATTENDANCE_CLOCK_SOURCE)
    @Schema(description = "打卡来源")
    private Integer sourceType;

    @ExcelProperty(value = "打卡状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.HRM_ATTENDANCE_CLOCK_STATUS)
    @Schema(description = "打卡状态")
    private Integer status;

    @ExcelProperty("打卡阶段")
    @Schema(description = "打卡阶段")
    private Integer stage;

    @ExcelProperty("外勤")
    @Schema(description = "外勤")
    private Boolean outWork;

    @ExcelProperty("打卡地址")
    @Schema(description = "打卡地址")
    private String address;

    @ExcelProperty("经度")
    @Schema(description = "经度")
    private BigDecimal longitude;

    @ExcelProperty("纬度")
    @Schema(description = "纬度")
    private BigDecimal latitude;

    @ExcelProperty("WiFi 名称")
    @Schema(description = "WiFi 名称")
    private String ssid;

    @ExcelProperty("WiFi MAC")
    @Schema(description = "WiFi MAC")
    private String mac;

    @ExcelProperty("备注")
    @Schema(description = "备注")
    private String remark;

}
