package com.jyc.module.recruit.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class JobSeekerVO {
    private Long id;
    private String name;
    private String company;
    private BigDecimal minSalary;
    private BigDecimal maxSalary;
    private String location;
    private String description;
    private String requiredSkills;
}
