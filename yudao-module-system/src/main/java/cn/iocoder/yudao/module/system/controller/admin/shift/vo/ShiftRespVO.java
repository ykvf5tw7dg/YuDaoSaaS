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
	@Schema(description = "id", example = "1024")
	private Long shiftId;

	@Schema(description = "编码班次", requiredMode = Schema.RequiredMode.REQUIRED, example = "XYC")
	private String schcode;

	@Schema(description = "班次名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "白班")
	private String shiftName;

	@Schema(description = "班次类型",requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
	private Integer shiftType;

	@Schema(description = "状态",requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
	private Integer status;


}
