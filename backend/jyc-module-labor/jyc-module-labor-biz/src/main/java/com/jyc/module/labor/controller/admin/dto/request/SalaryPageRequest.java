package com.jyc.module.labor.controller.admin.dto.request;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
public class SalaryPageRequest extends PageParam {

    private Long employeeId;
    private String company;
    private String position;
    private String name;
    private String idNumber;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate entryDateStart;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate entryDateEnd;

    private String bankCardNumber;
    private String bankName;
}
