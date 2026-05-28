package cn.iocoder.yudao.module.system.dal.dataobject.dept;

import java.util.Date;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;

@TableName("att_shift_def")
@Data
@EqualsAndHashCode(callSuper = true)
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
	private int shiftType;
	/**
	 * 上班最晚时间
	 */
	private Date flexiblStart;
	/**
	 * 下班最早时间
	 */
	private Date endTime;
	/**
	 * 上班最晚时间
	 */
	private Date flexibleEnd;
	/**
	 * 标准工作时长（分钟）
	 */
	private int standardWorkMins;
	/**
	 * 强制加班时长（分钟）
	 */
	private int forcedOtMins;
	/**
	 * 出勤时长核算单位H=小时; D=天
	 */
	private String workCalcUnit;
	/**
	 * 是否跨天班次
	 */
	private int isCrossDay;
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

	private Date otStartTime;
	/**
	 * 福利赠送时长（分钟）
	 */
	private int welGiftMins;
	/**
	 * 深夜班标志：1=是; 0=否
	 */
	private int isDeepNight;
	/**
	 * 夜班补贴金额（元/次）
	 */
	private double nightSubsidy;
	/**
	 * 忽略中途打卡：1=是; 0=否
	 */
	private int ignoreMidPunch;
	/**
	 * 餐补次数
	 */
	private double mealSubsidyCount;
	/**
	 * 半天考勤分界开始时间
	 */
	private Date half_day_split_start;
	/**
	 * 半天考勤分界结束时间
	 */
	private Date halfDaySplitEnd;
	/**
	 * 考勤取整分钟数（如5/10/15/30分钟）
	 */
	private int roundMinutes;
	/**
	 * 班次启用状态：1=启用, 0=禁用
	 */
	private String attOrgCode;

	private int sortOrder;

	private String remark;
	/**
	 * 班次启用状态：1=启用, 0=禁用
	 */
	private int status;

	private Date createTime;

	private Date updateTime;
}
