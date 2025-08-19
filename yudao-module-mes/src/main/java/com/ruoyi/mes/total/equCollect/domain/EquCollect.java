package com.ruoyi.mes.total.equCollect.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.mes.line.issue.domain.LineIssue;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 环缝焊机产量统计（单台机器）
 */
@Data
public class EquCollect extends BaseEntity {

    private Long id;

    private String equCode;

    private Date createTime;

    private Long productCount;

    private String isDistinct;

    private String month;

    private String startDate;

    private String endDate;

    private String monthStr;

    // 分页参数
    private int pageNum;

    private int pageSize;

    private List<String> equCodeList;


}
