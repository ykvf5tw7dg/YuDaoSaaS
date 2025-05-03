package com.jyc.module.pelegant.controller.admin.dto.response;

import lombok.Data;
import lombok.ToString;

@Data
@ToString(callSuper = true)
public class JobSearchResponse {
    private Long id;
    private String jobTitle;
    private String location;
    private String employmentType;
    private String summary;
    private String companyName;
    private String companyId;
    private String companyLogo;
    private String companyDescription;
}
