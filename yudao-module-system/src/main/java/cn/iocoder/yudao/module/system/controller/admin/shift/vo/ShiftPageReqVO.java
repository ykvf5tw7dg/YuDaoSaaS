package cn.iocoder.yudao.module.system.controller.admin.shift.vo;

import java.sql.Time;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgPageReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 班次信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShiftPageReqVO extends PageParam {
	@Schema(description = "编码班次，模糊匹配", example = "XYC")
	private String schcode;

	@Schema(description = "班次名称，模糊匹配", example = "白班")
	private String shiftName;

	@Schema(description = "班次类型", example = "0")
	private Integer shiftType;

	@Schema(description = "状态", example = "1")
	private Integer status;

	@Schema(description = "半天开始时间", example = "09:00")
	private Time halfDaySplitStart;

	@Schema(description = "半天结束时间", example = "14:00")
	private Time halfDaySplitEnd;
	@Schema(description = "考勤取整分钟数", example = "30")
	private Integer roundMinutes;
}
