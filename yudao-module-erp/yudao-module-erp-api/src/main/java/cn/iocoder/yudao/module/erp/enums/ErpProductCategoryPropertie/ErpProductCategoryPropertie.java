package cn.iocoder.yudao.module.erp.enums.ErpProductCategoryPropertie;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * ERP 库存明细 - 业务类型枚举
 *
 * @author 芋道源码
 */
@RequiredArgsConstructor
@Getter
public enum ErpProductCategoryPropertie implements ArrayValuable<Long> {

    ERP_PRODUCT_COMMON_PROPERTIES(0L, "erp_product_common_properties"),
    ERP_PRODUCT_PROPERTIES(1L, "erp_product_properties"),
    ERP_PRODUCT_INPUT_PROPERTIES(2L, "erp_product_input_properties"),
    ;

    public static final Long[] ARRAYS = Arrays.stream(values()).map(ErpProductCategoryPropertie::getType).toArray(Long[]::new);

    /**
     * 类型
     */
    private final Long type;
    /**
     * 名字
     */
    private final String name;

    @Override
    public Long[] array() {
        return ARRAYS;
    }

}
