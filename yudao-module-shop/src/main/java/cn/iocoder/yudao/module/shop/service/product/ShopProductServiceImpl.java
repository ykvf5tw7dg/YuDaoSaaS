package cn.iocoder.yudao.module.shop.service.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.product.vo.ShopProductPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.product.vo.ShopProductSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopProductDO;
import cn.iocoder.yudao.module.shop.dal.mysql.product.ShopProductMapper;
import cn.iocoder.yudao.module.shop.service.category.ShopCategoryService;
import cn.iocoder.yudao.module.shop.service.setting.ShopSettingService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_PRODUCT_NOT_EXISTS;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * 商品信息 Service 实现类。
 */
@Service
public class ShopProductServiceImpl implements ShopProductService {

    @Resource
    private ShopProductMapper productMapper;
    @Resource
    private ShopCategoryService categoryService;
    @Resource
    private ShopProductPictureStorage productPictureStorage;
    @Resource
    private ShopSettingService settingService;

    @Override
    @LogRecord(type = SHOP_PRODUCT_TYPE, subType = SHOP_PRODUCT_CREATE_SUB_TYPE, bizNo = "{{#product.id}}",
            success = "创建商品 {{#product.name}}")
    public Long createProduct(ShopProductSaveReqVO createReqVO) {
        categoryService.validateCategoryExists(createReqVO.getCategoryId());
        ShopProductDO product = BeanUtils.toBean(createReqVO, ShopProductDO.class);
        if (product.getWarningStockCount() == null) {
            product.setWarningStockCount(settingService.getDefaultWarningStockCount());
        }
        productMapper.insert(product);
        LogRecordContext.putVariable("product", product);
        return product.getId();
    }

    @Override
    @LogRecord(type = SHOP_PRODUCT_TYPE, subType = SHOP_PRODUCT_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}",
            success = "修改商品 {{#updateReqVO.name}}")
    public void updateProduct(ShopProductSaveReqVO updateReqVO) {
        validateProductExists(updateReqVO.getId());
        categoryService.validateCategoryExists(updateReqVO.getCategoryId());
        ShopProductDO updateObj = BeanUtils.toBean(updateReqVO, ShopProductDO.class);
        productMapper.updateById(updateObj);
    }

    @Override
    @LogRecord(type = SHOP_PRODUCT_TYPE, subType = SHOP_PRODUCT_UPDATE_PICTURE_SUB_TYPE, bizNo = "{{#id}}",
            success = "上传商品图片 {{#id}}")
    public String updateProductPicture(Long id, MultipartFile file) {
        ShopProductDO product = getProduct(id);
        if (product == null) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
        String imageUrl = productPictureStorage.save(file, product.getImageUrl());
        ShopProductDO updateObj = new ShopProductDO();
        updateObj.setId(id);
        updateObj.setImageUrl(imageUrl);
        productMapper.updateById(updateObj);
        return imageUrl;
    }

    @Override
    @LogRecord(type = SHOP_PRODUCT_TYPE, subType = SHOP_PRODUCT_DELETE_PICTURE_SUB_TYPE, bizNo = "{{#id}}",
            success = "删除商品图片 {{#id}}")
    public void deleteProductPicture(Long id) {
        ShopProductDO product = getProduct(id);
        if (product == null) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
        productMapper.clearImageUrl(id);
        productPictureStorage.delete(product.getImageUrl());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_PRODUCT_TYPE, subType = SHOP_PRODUCT_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = "删除商品 {{#id}}")
    public void deleteProduct(Long id) {
        ShopProductDO product = validateProductExistsAndReturn(id);
        productMapper.deleteById(id);
        productPictureStorage.delete(product.getImageUrl());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_PRODUCT_TYPE, subType = SHOP_PRODUCT_DELETE_LIST_SUB_TYPE, bizNo = "0",
            success = "批量删除商品 {{#ids}}")
    public void deleteProductList(List<Long> ids) {
        List<ShopProductDO> products = ids.stream()
                .map(this::validateProductExistsAndReturn)
                .toList();
        productMapper.deleteByIds(ids);
        products.stream()
                .map(ShopProductDO::getImageUrl)
                .filter(Objects::nonNull)
                .distinct()
                .forEach(productPictureStorage::delete);
    }

    @Override
    public PageResult<ShopProductDO> getProductPage(ShopProductPageReqVO pageReqVO) {
        return productMapper.selectPage(pageReqVO);
    }

    @Override
    public ShopProductDO getProduct(Long id) {
        return productMapper.selectById(id);
    }

    @Override
    public void validateProductExists(Long id) {
        validateProductExistsAndReturn(id);
    }

    private ShopProductDO validateProductExistsAndReturn(Long id) {
        ShopProductDO product = id == null ? null : productMapper.selectById(id);
        if (product == null) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
        return product;
    }

}
