package cn.iocoder.yudao.module.shop.service.product;

import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopProductDO;
import cn.iocoder.yudao.module.shop.dal.mysql.product.ShopProductMapper;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopProductServiceImplTest {

    @Test
    void deleteProduct_deletesStoredPictureAfterProductDeleted() {
        ShopProductMapper productMapper = mock(ShopProductMapper.class);
        ShopProductPictureStorage productPictureStorage = mock(ShopProductPictureStorage.class);
        ShopProductDO product = new ShopProductDO();
        product.setId(1L);
        product.setImageUrl("/product-picture/product-1.png");
        when(productMapper.selectById(1L)).thenReturn(product);

        ShopProductServiceImpl productService = new ShopProductServiceImpl();
        ReflectionTestUtils.setField(productService, "productMapper", productMapper);
        ReflectionTestUtils.setField(productService, "productPictureStorage", productPictureStorage);

        productService.deleteProduct(1L);

        verify(productMapper).deleteById(1L);
        verify(productPictureStorage).delete("/product-picture/product-1.png");
    }

    @Test
    void deleteProductList_deletesEachStoredPictureAfterProductsDeleted() {
        ShopProductMapper productMapper = mock(ShopProductMapper.class);
        ShopProductPictureStorage productPictureStorage = mock(ShopProductPictureStorage.class);
        ShopProductDO firstProduct = new ShopProductDO();
        firstProduct.setId(1L);
        firstProduct.setImageUrl("/product-picture/product-1.png");
        ShopProductDO secondProduct = new ShopProductDO();
        secondProduct.setId(2L);
        secondProduct.setImageUrl("/product-picture/product-2.png");
        when(productMapper.selectById(1L)).thenReturn(firstProduct);
        when(productMapper.selectById(2L)).thenReturn(secondProduct);

        ShopProductServiceImpl productService = new ShopProductServiceImpl();
        ReflectionTestUtils.setField(productService, "productMapper", productMapper);
        ReflectionTestUtils.setField(productService, "productPictureStorage", productPictureStorage);

        productService.deleteProductList(List.of(1L, 2L));

        verify(productMapper).deleteByIds(List.of(1L, 2L));
        verify(productPictureStorage).delete("/product-picture/product-1.png");
        verify(productPictureStorage).delete("/product-picture/product-2.png");
    }

}
