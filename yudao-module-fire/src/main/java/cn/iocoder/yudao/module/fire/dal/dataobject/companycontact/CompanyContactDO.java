package cn.iocoder.yudao.module.fire.dal.dataobject.companycontact;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 企业联系人 DO
 *
 * @author eli
 */
@TableName("fire_company_contact")
@KeySequence("fire_company_contact_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyContactDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;

    /**
     * 企业编号
     */
    private Long enterpriseId;

    /**
     * 联系人姓名
     */
    private String name;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 企业级短信通知总开关（0=禁用 1=启用）
     */
    private Boolean smsNotify;

    /**
     * 企业级电话通知总开关（0=禁用 1=启用）
     */
    private Boolean phoneNotify;

}
