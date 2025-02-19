package cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "抖音消息推送接收实体")
@Data
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
public class OrderCatchRepVO {
    @Schema(description = "消息", example = "success")
    private String tag;
    @Schema(description = "消息", example = "success")
    private String msg_id;
    @Schema(description = "消息", example = "success")
    private String data;

}