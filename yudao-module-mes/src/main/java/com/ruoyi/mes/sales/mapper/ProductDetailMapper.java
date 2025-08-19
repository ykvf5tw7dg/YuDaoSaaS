package com.ruoyi.mes.sales.mapper;


import com.ruoyi.mes.sales.domain.ProductDetail;

import java.util.List;

public interface ProductDetailMapper {

    List<ProductDetail> selectList(ProductDetail productDetail);


    int insert(ProductDetail productDetail);

}
