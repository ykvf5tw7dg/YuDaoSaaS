package cn.iocoder.yudao.module.system.dal.dataobject.shift;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.system.enums.common.SexEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.sql.Time;
import java.time.LocalDateTime;
import java.util.Set;

import java.util.Date;

/**
 * 管理后台的用户 DO
 *
 * @author 芋道源码
 */
@TableName(value = "att_shift_def", autoResultMap = true)
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShiftDO extends TenantBaseDO {
	/**
	 * id
	 */
	private Long shiftId;
	/**
	 * 班次编号
	 */

	private String schcdoe;
	/**
	 * 班次名称
	 */
	private String shiftName;
	/**
	 * 班次类型(1=固定 2=时段浮动 3=完全浮动)
	 */
	private Integer shiftType;
	/**
	 * 上班最早时间
	 */
	private Time startTime;
	/**
	 * 上班最晚时间
	 */
	private Time flexiblStart;
	/**
	 * 下班最早时间
	 */
	private Time endTime;
	/**
	 * 上班最晚时间
	 */
	private Time flexibleEnd;
	/**
	 * 标准工作时长（分钟）
	 */
	private Integer standardWorkMins;
	/**
	 * 强制加班时长（分钟）
	 */
	private Integer forcedOtMins;
	/**
	 * 出勤时长核算单位H=小时; D=天
	 */
	private String workCalcUnit;
	/**
	 * 是否跨天班次
	 */
	private Integer isCrossDay;
	/**
	 * 允许提前打卡分钟数
	 */
	private int allowEarlyMinutes;
	/**
	 * 用餐规则JSON
	 */
	private String mealRulesJson;
	/**
	 * 加班起算时间点
	 */

	private Time otStartTime;
	/**
	 * 福利赠送时长（分钟）
	 */
	private Integer welGiftMins;
	/**
	 * 深夜班标志：1=是; 0=否
	 */
	private Integer isDeepNight;
	/**
	 * 夜班补贴金额（元/次）
	 */
	private double nightSubsidy;
	/**
	 * 忽略中途打卡：1=是; 0=否
	 */
	private Integer ignoreMidPunch;
	/**
	 * 餐补次数
	 */
	private double mealSubsidyCount;
	/**
	 * 半天考勤分界开始时间
	 */
	private Time half_day_split_start;
	/**
	 * 半天考勤分界结束时间
	 */
	private Time halfDaySplitEnd;
	/**
	 * 考勤取整分钟数（如5/10/15/30分钟）
	 */
	private Integer roundMinutes;

	private String attOrgCode;

	private Integer sortOrder;

	private String remark;
	/**
	 * 班次启用状态：1=启用, 0=禁用
	 */
	private int status;

	private Date createTime;

	private Date updateTime;
}
