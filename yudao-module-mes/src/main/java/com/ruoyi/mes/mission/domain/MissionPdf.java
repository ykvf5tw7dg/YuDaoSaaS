package com.ruoyi.mes.mission.domain;

import lombok.Data;

@Data
public class MissionPdf {

    private Long id;

    private Long infoId;

    private String prCode;

    private String path;

    private String createTime;

    private String startTime;

    private String endTime;

    private String ownershipUnit;

    private String customerName;


 }
