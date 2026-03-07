package com.jyc.module.recruit.dto;

import lombok.Data;

/**
 * Python助手服务通用响应
 */
@Data
public class AssistantResponse<T> {

    /**
     * 响应码，0表示成功
     */
    private Integer code;

    /**
     * 消息
     */
    private String msg;

    /**
     * 数据
     */
    private T data;
}
