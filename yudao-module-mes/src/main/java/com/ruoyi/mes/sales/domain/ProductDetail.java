package com.ruoyi.mes.sales.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDetail extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String productCode;

    private String productName;

    private String productModel;

    private String productColor;

    private String moOrderCode;

    private String saleOrderCode;

    private String quantity;


    private String salesCode;

    private String moOrderbId;

    private String idinventory;

    private String unitName;

    private String moOrderId;

}
