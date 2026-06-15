package cn.iocoder.yudao.module.system.controller.admin.shift.vo;

import cn.iocoder.yudao.module.system.controller.admin.shift.ArrayToStringDeserializer;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.sql.Time;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - 班次创建/修改 Request VO")
@Data
public class ShiftSaveReqVO {
	@Schema(description = "班次id", example = "1111")
	private Long shiftId;

	@Schema(description = "班次编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "deda")
	@NotBlank(message = "班次编码不能为空")
	private String schcode;

	@Schema(description = "班次名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "白班")
	@NotBlank(message = "班次名称不能为空")
	private String shiftName;

	@Schema(description = "出勤时长核算单位", example = "H")
	@NotBlank(message = "出勤时长核算单位不能为空")
	private char workCalcUnit;

	@Schema(description = "班次类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
	@NotBlank(message = "班次类型不能为空")
	@DiffLogField(name = "班次类型")
	private String shiftType;

	@Schema(description = "上班最早时间", example = "2026-05-28 08:00:00")
	//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", shape = JsonFormat.Shape.STRING, timezone = "GMT+
	@JsonDeserialize(using = StringOrListDeserializer.class)

	private LocalDateTime  startTime;

	@Schema(description = "上班最晚时间", example = "2026-05-28 08:00:00")
	@JsonDeserialize(using = StringOrListDeserializer.class)
 	private LocalDateTime  flexibleStart;

	@Schema(description = "下班最早时间", example = "2026-05-28 08:00:00")
	//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", shape = JsonFormat.Shape.STRING, timezone = "GMT+8")
	@JsonDeserialize(using = StringOrListDeserializer.class)
	private LocalDateTime  endTime;

	@Schema(description = "下班最早时间", example = "2026-05-28 08:00:00")
	//@DiffLogField(name = "下班最早时间")
//	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", shape = JsonFormat.Shape.STRING, timezone = "GMT+
	@JsonDeserialize(using = StringOrListDeserializer.class)
	private LocalDateTime  flexibleEnd;

	@Schema(description = "标准工作时长（分钟）", example = "100")
	@DiffLogField(name = "标准工作时长（分钟）")
	private int standardWorkMins;

	@Schema(description = "强制加班时长（分钟）", example = "120")
	@DiffLogField(name = "强制加班时长（分钟）")
	private int forcedOtMins;

	@Schema(description = "是否跨天班次", example = "0")
	@DiffLogField(name = "是否跨天班次")
	private int isCrossDay;

	@Schema(description = "允许提前打卡分钟数", example = "20")
	@DiffLogField(name = "允许提前打卡分钟数")
	private int allowEarlyMinutes;

	@Schema(description = "允许提前打卡分钟数", example = "20")
	@DiffLogField(name = "允许提前打卡分钟数")
	private int allowLateMinutes;


	@Schema(description = "用餐规则", example = "120")
	@DiffLogField(name = "用餐规则")
	@TableField(typeHandler = JacksonTypeHandler.class)
	private  List<MealRulesJson>  mealRulesJson;

	@Schema(description = "加班起算时间点", example = "120")
	@DiffLogField(name = "加班起算时间点")
	private Time otStartTime;

	@Schema(description = "福利赠送时长（分钟）", example = "120")
	@DiffLogField(name = "福利赠送时长（分钟）")
	private int welGiftMins;

	@Schema(description = "深夜班标志", example = "0")
	@DiffLogField(name = "深夜班标志")
	private int isDeepNight;

	@Schema(description = "夜班补贴金额", example = "120")
	@DiffLogField(name = "夜班补贴金额")
	private double nightSubsidy;

	@Schema(description = "餐补次数",  example = "2")
	private double mealSubsidyCount;

	@Schema(description = "忽略中途打卡", example = "1")
	@DiffLogField(name = "忽略中途打卡")
	private int ignoreMidPunch;

	@Schema(description = "半天考勤分界开始时间", example = "2026-05-28 08:00:00")
	@DiffLogField(name = "半天考勤分界开始时间")
	private Time halfDaySplitStart;

	@Schema(description = "半天考勤分界结束时间", example = "2026-05-28 18:00:00")
	@DiffLogField(name = "半天考勤分界结束时间")
	private Time halfDaySplitEnd;

	@Schema(description = "考勤取整分钟数", example = "15")
	@NotBlank(message = "考勤取整分钟数不能为空")
	@DiffLogField(name = "考勤取整分钟数")
	private int roundMinutes;

	@Schema(description = "考勤归属地编码", example = "HZ")
	@DiffLogField(name = "考勤归属地编码")
	private String attOrgCode;

	@Schema(description = "排序号", example = "0")
	@DiffLogField(name = "排序号")
	private int sortOrder;

	@Schema(description = "备注", example = "第一个班次信息")
	@DiffLogField(name = "备注")
	private String remark;

	@Schema(description = "创建时间", example = "2026-05-28 18:00:00")
	//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", shape = JsonFormat.Shape.STRING, timezone = "GMT+8")
	private Time createTime;

	@Schema(description = "更改时间", example = "2026-05-28 18:00:00")
//	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", shape = JsonFormat.Shape.STRING, timezone = "GMT+8")
	private Time updateTime;

	@Schema(description = "创建人", example = "admin")
	private String creator;

	@Schema(description = "创建人", example = "admin")
	private String updater;

}
