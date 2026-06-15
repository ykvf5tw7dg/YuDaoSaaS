package cn.iocoder.yudao.module.system.service.org.bo;

import lombok.Data;

import java.util.List;

@Data
public class HrDeptResponse {

    private Integer code;

    private String message;

    private List<HrDeptItem> data;
}
