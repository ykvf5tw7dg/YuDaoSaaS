package com.ruoyi.mes.sales.service.impl;

import com.ruoyi.mes.sales.domain.ProductDetail;
import com.ruoyi.mes.sales.mapper.ProductDetailMapper;
import com.ruoyi.mes.sales.service.IProductDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductDetailServiceImpl implements IProductDetailService {

    @Autowired
    private ProductDetailMapper productDetailMapper;

    @Override
    public List<ProductDetail> selectList(ProductDetail productDetail) {
        return productDetailMapper.selectList(productDetail);
    }
}
