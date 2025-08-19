package com.ruoyi.mes.common.domain;

import lombok.Data;

/**
 * Created by FanXY on 2024/9/12
 */
@Data
public class IndexApi {

    private Long id;
    private String title;
    private String msg;
    private String createTime;
    /*1:金悦 ， 2:数采 ， 3:接口管理操作*/
    private String code;
    private String status;

}
