package cn.iocoder.yudao.module.fire.controller.admin.firelog.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 消防报警日志分页 Request VO（最小版本，后续 Task 3 会扩展）
 *
 * @author eli
 */
@Schema(description = "管理后台 - 消防报警日志分页 Request VO")
@Data
public class FireAlarmLogPageReqVO extends PageParam {

    @Schema(description = "设备编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "设备编号不能为空")
    private Long deviceId;

    @Schema(description = "事件类型", example = "0000")
    private String eventType;

    @Schema(description = "时间范围（毫秒时间戳）")
    private Long[] createTime;

}
