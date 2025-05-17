package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pelegant_company")
public class EmployerDO extends BaseDO {

    private Long id;
    private String name;
    private String shortName;
    private String logo;
    private String website;
    private String scale;
    private String industry;
    private String country;
    private String province;
    private String city;
    private String district;
    private String address;
    private String phone;
    private String description;
}
