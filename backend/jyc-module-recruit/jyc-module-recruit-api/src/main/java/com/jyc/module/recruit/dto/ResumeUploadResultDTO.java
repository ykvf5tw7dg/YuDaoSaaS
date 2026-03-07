package com.jyc.module.recruit.dto;

import lombok.Data;

/**
 * 简历上传结果 DTO
 */
@Data
public class ResumeUploadResultDTO {
    
    private Boolean success;
    
    private Object data;
    
    private String message;
}
