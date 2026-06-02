package cn.iocoder.yudao.module.system.controller.admin.shift.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.system.enums.DictTypeConstants;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.sql.Time;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 班次信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ShiftRespVO {
	
    @Schema(description = "编码班次", requiredMode = Schema.RequiredMode.REQUIRED, example = "XYC")
    @ExcelProperty("编码班次")
	private String schcode;

	@Schema(description = "班次名称",  requiredMode = Schema.RequiredMode.REQUIRED, example =  = "白班")
    @ExcelProperty("班次名称")
	private String shiftName;

	@Schema(description = "班次类型",requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @ExcelProperty("班次类型")
	private Integer shiftType;

	@Schema(description = "状态",requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态")
	private Integer status;

	@Schema(description = "半天开始时间", requiredMode = Schema.RequiredMode.REQUIRED,example = "09:00")
    @ExcelProperty("半天开始时间")
	private Time halfDaySplitStart;

	@Schema(description = "半天结束时间",requiredMode = Schema.RequiredMode.REQUIRED, example = "14:00")
    @ExcelProperty("编码班次")
	private Time halfDaySplitEnd;
	
	@Schema(description = "考勤取整分钟数",requiredMode = Schema.RequiredMode.REQUIRED, example = "30")
    @ExcelProperty("requiredMode = Schema.RequiredMode.REQUIRED,")
	private Integer roundMinutes;
	

	 @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED, example = "时间戳格式")
	  private LocalDateTime createTime;
	 
	 @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED, example = "时间戳格式")
	  private LocalDateTime updateTime;
}
