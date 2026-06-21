package cn.iocoder.yudao.module.shop.framework.web;

import cn.iocoder.yudao.module.shop.service.product.ShopProductPictureStorage;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 商品图片静态资源映射。
 */
@Configuration(proxyBeanMethods = false)
public class ShopProductPictureWebConfiguration implements WebMvcConfigurer {

    @Resource
    private ShopProductPictureStorage productPictureStorage;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/product-picture/**")
                .addResourceLocations(productPictureStorage.getResourceLocation());
    }

}
