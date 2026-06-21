package cn.iocoder.yudao.module.shop.dal.dataobject.member;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 会员 DO。
 */
@TableName("shop_member")
@KeySequence("shop_member_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopMemberDO extends TenantBaseDO {

    /**
     * 会员编号。
     */
    private Long id;
    /**
     * 会员姓名。
     */
    private String name;
    /**
     * 手机号。
     */
    private String mobile;
    /**
     * 当前积分。
     */
    private Integer point;
    /**
     * 状态。
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 备注。
     */
    private String remark;

}
