package cn.iocoder.yudao.module.shop.dal.dataobject.category;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 商品分类 DO。
 */
@TableName("shop_category")
@KeySequence("shop_category_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopCategoryDO extends TenantBaseDO {

    /**
     * 分类编号。
     */
    private Long id;
    /**
     * 分类名称。
     */
    private String name;
    /**
     * 父分类编号，根分类为 0。
     */
    private Long parentId;
    /**
     * 排序。
     */
    private Integer sort;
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
