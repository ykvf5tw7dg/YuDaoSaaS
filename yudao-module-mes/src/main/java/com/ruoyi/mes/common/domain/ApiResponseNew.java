package com.ruoyi.mes.common.domain;

import lombok.Data;

import java.util.List;

/**
 * Created by FanXY on 2024/10/31
 */
@Data
public class ApiResponseNew {

    private String errcode;
    private String message;
    private List<ValveNew> data;

}
