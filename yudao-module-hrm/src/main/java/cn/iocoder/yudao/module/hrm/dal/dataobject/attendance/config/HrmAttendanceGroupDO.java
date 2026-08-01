package cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.config;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.type.LongListTypeHandler;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.info.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.enums.attendance.config.HrmAttendanceAbsenteeismDeductMethodEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.config.HrmAttendanceLateEarlyDeductMethodEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.config.HrmAttendanceHolidayTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.attendance.config.HrmAttendanceMisscardDeductMethodEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * HRM 考勤组 DO
 *
 * @author 芋道源码
 */
@TableName(value = "hrm_attendance_group", autoResultMap = true)
@KeySequence("hrm_attendance_group_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmAttendanceGroupDO extends BaseDO {

    /**
     * 考勤组编号
     */
    @TableId
    private Long id;
    /**
     * 考勤组名称
     */
    private String name;
    /**
     * 适用部门编号
     *
     * 关联 {@link DeptDO#getId()}
     */
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> deptIds;
    /**
     * 适用员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> employeeIds;
    /**
     * 是否启用 WiFi 打卡
     */
    private Boolean openWifiCard;
    /**
     * 是否启用定位打卡
     */
    private Boolean openPointCard;
    /**
     * 班次配置
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Shift> shifts;
    /**
     * 是否法定节假日休息
     */
    private Boolean rest;
    /**
     * 特殊日期设置数组
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<SpecialDate> specialDates;
    /**
     * 打卡地点配置
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Point> points;
    /**
     * WiFi 打卡配置
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Wifi> wifis;
    /**
     * 扣款规则
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private DeductRule deductRule;
    /**
     * 是否默认考勤组
     */
    private Boolean defaultStatus;

    /**
     * 特殊日期设置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SpecialDate {

        /**
         * 日期类型
         *
         * 枚举 {@link HrmAttendanceHolidayTypeEnum}
         */
        @NotNull(message = "特殊日期类型不能为空")
        @InEnum(value = HrmAttendanceHolidayTypeEnum.class, message = "特殊日期类型必须是 {value}")
        private Integer type;
        /**
         * 特殊日期
         */
        @NotNull(message = "特殊日期不能为空")
        private LocalDateTime date;
    }

    /**
     * 考勤班次配置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Shift {

        /**
         * 工作日数组
         */
        @NotEmpty(message = "班次工作日不能为空")
        private List<@NotNull(message = "班次工作日不能为空")
                @Min(value = 1, message = "班次工作日必须在 1 到 7 之间")
                @Max(value = 7, message = "班次工作日必须在 1 到 7 之间") Integer> weeks;
        /**
         * 上班时间
         */
        @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "上班时间不能为空")
        private LocalTime startTime;
        /**
         * 下班时间
         */
        @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "下班时间不能为空")
        private LocalTime endTime;
        /**
         * 上班打卡开始时间
         */
        @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "上班打卡开始时间不能为空")
        private LocalTime clockInStartTime;
        /**
         * 上班打卡结束时间
         */
        @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "上班打卡结束时间不能为空")
        private LocalTime clockInEndTime;
        /**
         * 下班打卡开始时间
         */
        @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "下班打卡开始时间不能为空")
        private LocalTime clockOutStartTime;
        /**
         * 下班打卡结束时间
         */
        @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "下班打卡结束时间不能为空")
        private LocalTime clockOutEndTime;
        /**
         * 休息开始时间
         */
        @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "休息开始时间不能为空")
        private LocalTime restStartTime;
        /**
         * 休息结束时间
         */
        @JsonFormat(pattern = "HH:mm")
        @NotNull(message = "休息结束时间不能为空")
        private LocalTime restEndTime;
        /**
         * 休息时间是否不计入工作时长
         */
        @NotNull(message = "休息时间计算方式不能为空")
        private Boolean excludeRestTime;
    }

    /**
     * 打卡地点配置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Point {

        /**
         * 地点名称
         */
        @NotBlank(message = "地点名称不能为空")
        @Size(max = 50, message = "地点名称不能超过 50 个字符")
        private String name;
        /**
         * 定位地址
         */
        @NotBlank(message = "定位地址不能为空")
        @Size(max = 255, message = "定位地址不能超过 255 个字符")
        private String address;
        /**
         * 纬度
         */
        @NotNull(message = "纬度不能为空")
        @DecimalMin(value = "-90", message = "纬度必须在 -90 到 90 之间")
        @DecimalMax(value = "90", message = "纬度必须在 -90 到 90 之间")
        private BigDecimal latitude;
        /**
         * 经度
         */
        @NotNull(message = "经度不能为空")
        @DecimalMin(value = "-180", message = "经度必须在 -180 到 180 之间")
        @DecimalMax(value = "180", message = "经度必须在 -180 到 180 之间")
        private BigDecimal longitude;
        /**
         * 有效打卡半径，单位：米
         */
        @NotNull(message = "有效打卡半径不能为空")
        @Positive(message = "有效打卡半径必须大于 0")
        private Integer radius;
    }

    /**
     * WiFi 打卡配置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Wifi {

        /**
         * WiFi 名称
         */
        @NotBlank(message = "WiFi 名称不能为空")
        @Size(max = 50, message = "WiFi 名称不能超过 50 个字符")
        private String ssid;
        /**
         * MAC 地址
         */
        @NotBlank(message = "MAC 地址不能为空")
        @Pattern(regexp = "^((([0-9a-fA-F]{2}:){5})|(([0-9a-fA-F]{2}-){5}))[0-9a-fA-F]{2}$",
                message = "MAC 地址格式不正确")
        private String mac;
    }

    /**
     * 考勤扣款规则
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DeductRule {

        /**
         * 迟到扣款方式
         *
         * 枚举 {@link HrmAttendanceLateEarlyDeductMethodEnum}
         */
        @NotNull(message = "迟到扣款方式不能为空")
        @InEnum(value = HrmAttendanceLateEarlyDeductMethodEnum.class, message = "迟到扣款方式必须是 {value}")
        private Integer lateMethod;
        /**
         * 迟到扣款金额
         */
        @NotNull(message = "迟到扣款金额不能为空")
        @DecimalMin(value = "0", message = "迟到扣款金额不能小于 0")
        @Digits(integer = 8, fraction = 2, message = "迟到扣款金额最多 8 位整数和 2 位小数")
        private BigDecimal lateDeductMoney;
        /**
         * 早退扣款方式
         *
         * 枚举 {@link HrmAttendanceLateEarlyDeductMethodEnum}
         */
        @NotNull(message = "早退扣款方式不能为空")
        @InEnum(value = HrmAttendanceLateEarlyDeductMethodEnum.class, message = "早退扣款方式必须是 {value}")
        private Integer earlyMethod;
        /**
         * 早退扣款金额
         */
        @NotNull(message = "早退扣款金额不能为空")
        @DecimalMin(value = "0", message = "早退扣款金额不能小于 0")
        @Digits(integer = 8, fraction = 2, message = "早退扣款金额最多 8 位整数和 2 位小数")
        private BigDecimal earlyDeductMoney;
        /**
         * 旷工扣款方式
         *
         * 枚举 {@link HrmAttendanceAbsenteeismDeductMethodEnum}
         */
        @NotNull(message = "旷工扣款方式不能为空")
        @InEnum(value = HrmAttendanceAbsenteeismDeductMethodEnum.class, message = "旷工扣款方式必须是 {value}")
        private Integer absenteeismMethod;
        /**
         * 旷工扣款金额
         */
        @NotNull(message = "旷工扣款金额不能为空")
        @DecimalMin(value = "0", message = "旷工扣款金额不能小于 0")
        @Digits(integer = 8, fraction = 2, message = "旷工扣款金额最多 8 位整数和 2 位小数")
        private BigDecimal absenteeismDeductMoney;
        /**
         * 缺卡扣款方式
         *
         * 枚举 {@link HrmAttendanceMisscardDeductMethodEnum}
         */
        @NotNull(message = "缺卡扣款方式不能为空")
        @InEnum(value = HrmAttendanceMisscardDeductMethodEnum.class, message = "缺卡扣款方式必须是 {value}")
        private Integer misscardMethod;
        /**
         * 缺卡扣款金额
         */
        @NotNull(message = "缺卡扣款金额不能为空")
        @DecimalMin(value = "0", message = "缺卡扣款金额不能小于 0")
        @Digits(integer = 8, fraction = 2, message = "缺卡扣款金额最多 8 位整数和 2 位小数")
        private BigDecimal misscardDeductMoney;
    }

}
