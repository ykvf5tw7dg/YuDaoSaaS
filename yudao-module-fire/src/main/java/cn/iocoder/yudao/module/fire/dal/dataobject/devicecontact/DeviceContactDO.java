package cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 设备联系人 DO
 *
 * @author eli
 */
@TableName("fire_device_contact")
@KeySequence("fire_device_contact_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceContactDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;

    /**
     * 设备编号
     */
    private Long deviceId;

    /**
     * 企业联系人编号（引用 fire_company_contact.id）
     */
    private Long companyContactId;

    /**
     * 联系人姓名（快照，来源企业联系人）
     */
    private String name;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 短信通知开关（0=禁用 1=启用）
     */
    private Boolean smsNotify;

    /**
     * 电话通知开关（0=禁用 1=启用）
     */
    private Boolean phoneNotify;

    /**
     * 覆盖 BaseDO 的 deleted 字段，本表使用物理删除，无此列
     */
    @TableField(exist = false)
    private Boolean deleted;

}
