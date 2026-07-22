package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Schema(description = "管理后台 - HRM 考勤打卡记录导入 Response VO")
@Data
@Builder
public class HrmAttendanceClockImportRespVO {

    @Schema(description = "创建成功的打卡记录编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Long> createIds;

    @Schema(description = "导入失败的记录集合，key 为员工/行号，value 为失败原因", requiredMode = Schema.RequiredMode.REQUIRED)
    private Map<String, String> failureRecords;

}
