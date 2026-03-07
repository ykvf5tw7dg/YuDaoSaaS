package com.jyc.module.recruit.controller.admin.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 给求职者发送消息请求 DTO
 */
@Data
@Schema(description = "给求职者发送消息请求")
public class UserSendMessageRequest {

    @Schema(description = "用户ID", required = true, example = "1")
    @NotNull(message = "用户ID不能为空")
    private Integer userId;

    @Schema(description = "消息标题", required = true, example = "面试通知")
    @NotEmpty(message = "消息标题不能为空")
    private String title;

    @Schema(description = "消息内容", required = true, example = "请于明天上午10点参加面试")
    @NotEmpty(message = "消息内容不能为空")
    private String content;

    @Schema(description = "消息类型：SYSTEM, APPLICATION, INTERVIEW, REMINDER, ADMIN", example = "INTERVIEW")
    private String messageType = "ADMIN";

    @Schema(description = "关联的业务ID（如投递ID）", example = "123")
    private Integer relatedId;
}
