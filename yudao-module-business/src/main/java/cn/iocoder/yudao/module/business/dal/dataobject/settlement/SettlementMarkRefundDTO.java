package cn.iocoder.yudao.module.business.dal.dataobject.settlement;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class SettlementMarkRefundDTO {

    private Long id;

    private String orderItemId;

    private BigDecimal refundPrice;

}
