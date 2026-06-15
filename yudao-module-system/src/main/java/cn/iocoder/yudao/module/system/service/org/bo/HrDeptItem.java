package cn.iocoder.yudao.module.system.service.org.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class HrDeptItem {

    private String codesetid;

    private String codeitemid;

    private String codeitemdesc;

    @JsonProperty("parentid")
    private String parentId;

    private String childid;

    private Integer grade;

    private Long endDate;
}
