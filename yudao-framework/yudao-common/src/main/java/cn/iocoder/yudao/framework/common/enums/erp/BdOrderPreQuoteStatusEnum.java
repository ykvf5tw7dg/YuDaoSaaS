package cn.iocoder.yudao.framework.common.enums.erp;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum BdOrderPreQuoteStatusEnum {

    /**
     * 待分配
     */
    WAIT_FP(1L,"待分配"),
    /**
     * 待接单
     */
    WAIT_PICK_ORDER(3L,"待接单"),
    /**
     * 报价中
     */
    PRICING(5L,"报价中"),
    /**
     * 已完结
     */
    CLOSED(10L,"已完结"),
    /**
     * 已取消
     */
    CANCEL(40L,"已取消");

    private final Long value;
    private final String name;

}
