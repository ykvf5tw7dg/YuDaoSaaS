package com.jyc.module.recruit.dto;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import lombok.Data;

/**
 * 通用操作结果 DTO
 * 用于封装业务操作的执行结果
 */
@Data
public class OperationResultDTO {
    
    /**
     * 操作是否成功
     */
    private Boolean success;
    
    /**
     * 错误码（成功时为 null）
     */
    private Integer errorCode;
    
    /**
     * 提示信息
     */
    private String message;
    
    /**
     * 创建成功结果
     */
    public static OperationResultDTO success() {
        OperationResultDTO result = new OperationResultDTO();
        result.setSuccess(true);
        result.setMessage("操作成功");
        return result;
    }
    
    /**
     * 创建成功结果（带自定义消息）
     */
    public static OperationResultDTO success(String message) {
        OperationResultDTO result = new OperationResultDTO();
        result.setSuccess(true);
        result.setMessage(message);
        return result;
    }
    
    /**
     * 创建失败结果
     */
    public static OperationResultDTO failure(String message) {
        OperationResultDTO result = new OperationResultDTO();
        result.setSuccess(false);
        result.setMessage(message);
        return result;
    }
    
    /**
     * 创建失败结果（带错误码）
     */
    public static OperationResultDTO failure(Integer errorCode, String message) {
        OperationResultDTO result = new OperationResultDTO();
        result.setSuccess(false);
        result.setErrorCode(errorCode);
        result.setMessage(message);
        return result;
    }
    
    /**
     * 创建失败结果（带错误码对象）
     */
    public static OperationResultDTO failure(ErrorCode errorCode, String message) {
        OperationResultDTO result = new OperationResultDTO();
        result.setSuccess(false);
        result.setErrorCode(errorCode.getCode());
        result.setMessage(message);
        return result;
    }
}