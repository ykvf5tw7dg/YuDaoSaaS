package com.jyc.module.recruit.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 求职者分页查询请求 DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "求职者分页查询请求")
public class UserPageRequest extends PageParam {

    @Schema(description = "用户名", example = "张三")
    private String username;
    
    @Schema(description = "昵称", example = "张三")
    private String nickname;

    @Schema(description = "手机号", example = "13800138000")
    private String phone;
    
    @Schema(description = "手机号（同mobile）", example = "13800138000")
    private String mobile;

    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "状态：1正常，0禁用", example = "1")
    private Integer status;
}
