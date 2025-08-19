package com.ruoyi.mes.common.domain;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class BarCodeDto {

    @NotNull
    private String id;

    @NotNull
    private Integer pageWidth;

    @NotNull
    private Integer pageHeight;

    @NotNull
    private Integer showWidth;

    @NotNull
    private Integer showHeight;

}
