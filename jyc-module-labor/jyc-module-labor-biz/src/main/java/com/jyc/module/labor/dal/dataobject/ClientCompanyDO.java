package com.jyc.module.labor.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 劳务派遣单位基本信息DO
 */
@TableName("labor_client_company")
@KeySequence("labor_client_company")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientCompanyDO extends BaseDO {
    /**
     * 编号，主键自增
     */
    @TableId
    private Long id;

    /**
     * 单位名称
     */
    private String name;

    /**
     * 负责人
     */
    private String leader;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 单位地址
     */
    private String address;

    /**
     * 备注信息
     */
    private String remark;

    /**
     * 员工数量
     */
    private Integer employeeCount;
}
