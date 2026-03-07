package com.jyc.module.recruit.dto;

import lombok.Data;

/**
 * 职位发布结果 DTO
 */
@Data
public class JobPublishResultDTO {
    
    private Boolean success;
    
    private String message;
    
    private Integer wordpressPostId;
    
    private String wordpressPostUrl;
}
