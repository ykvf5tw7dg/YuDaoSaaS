package com.ruoyi.mes.report.sendObj.domain;

import lombok.Data;

/**
 * Created by FanXY on 2024/9/18
 */
@Data
public class SendObj {

    private Long id;
    private String name;
    /*验证规则*/
    private String verifyUrl;
    private String createBy;
    private String createTime;
    private String updateBy;
    private String updateTime;
    private String status;
    private String remark;

}
