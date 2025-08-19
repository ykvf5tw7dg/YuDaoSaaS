package com.ruoyi.phase4.hz.domain;

import lombok.Data;

import java.util.Date;

@Data
public class MesHZEntry {

    private Long id;

    private Long pid;

    private Integer sort;

    private String scStatus;

    private String owhsStatus;

    private Integer craftId;

    private String craftName;

    private String owhsDate;

    private Date createTime;

    private Date startTime;

    private Date endTime;

    private Date orderDate;

    private String tableName;

    private String status;
}
