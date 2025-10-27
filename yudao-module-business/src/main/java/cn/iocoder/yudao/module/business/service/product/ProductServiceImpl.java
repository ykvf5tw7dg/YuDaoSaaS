package cn.iocoder.yudao.module.business.service.product;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.crypto.digest.DigestUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import cn.iocoder.yudao.module.business.controller.admin.product.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.business.dal.mysql.product.ProductMapper;
import cn.iocoder.yudao.module.business.dal.mysql.producttype.ProductTypeMapper;
import cn.iocoder.yudao.module.business.dal.dataobject.producttype.ProductTypeDO;
import cn.iocoder.yudao.module.business.enums.ProductStatusEnum;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 产品管理 Service 实现类
 *
 * @author 德鲁艾萌
 */
@Service
@Validated
public class ProductServiceImpl implements ProductService {

    @Resource
    private ProductMapper productMapper;

    @Resource
    private ProductTypeMapper productTypeMapper;

    @Override
    public Long createProduct(ProductSaveReqVO createReqVO) {
        // 插入
        // 设置hash
        if (createReqVO.getName() != null) {
            // name 移除前后空格
            createReqVO.setName(createReqVO.getName().trim());
            createReqVO.setHash(DigestUtil.sha256Hex(createReqVO.getName()));
        }
        ProductDO product = BeanUtils.toBean(createReqVO, ProductDO.class);
        productMapper.insert(product);

        // 返回
        return product.getId();
    }

    @Override
    public void updateProduct(ProductSaveReqVO updateReqVO) {
        // 校验存在
        validateProductExists(updateReqVO.getId());
        // 设置hash
        if (updateReqVO.getName() != null) {
            // name 移除前后空格
            updateReqVO.setName(updateReqVO.getName().trim());
            updateReqVO.setHash(DigestUtil.sha256Hex(updateReqVO.getName()));
            // 检查是否存在
            ProductDO product = productMapper.selectByHash(updateReqVO.getHash());
            if (product != null && !product.getId().equals(updateReqVO.getId())) {
                throw exception(PRODUCT_NAME_EXISTS);
            }
        }
        // 更新
        ProductDO updateObj = BeanUtils.toBean(updateReqVO, ProductDO.class);
        productMapper.updateById(updateObj);
    }

    @Override
    public void deleteProduct(Long id) {
        // 校验存在
        validateProductExists(id);
        // 删除
        productMapper.deleteByIdPerm(id);
    }

    @Override
        public void deleteProductListByIds(List<Long> ids) {
        // 校验存在
        validateProductExists(ids);
        // 删除
        productMapper.deleteByIdsPerm(ids);
        }

    private void validateProductExists(List<Long> ids) {
        List<ProductDO> list = productMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(PRODUCT_NOT_EXISTS);
        }
    }

    private void validateProductExists(Long id) {
        if (productMapper.selectById(id) == null) {
            throw exception(PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public ProductDO getProduct(Long id) {
        return productMapper.selectById(id);
    }

    @Override
    public ProductDO getProductByName(String name) {
        return productMapper.selectByHash(DigestUtil.sha256Hex(name));
    }

    @Override
    public PageResult<ProductDO> getProductPage(ProductPageReqVO pageReqVO) {
        return productMapper.selectPage(pageReqVO);
    }

    @Override
    public void batchUpdateStatus(List<Long> ids, Integer status) {
        if (CollUtil.isEmpty(ids) || status == null) {
            return;
        }
        productMapper.batchUpdateStatus(ids, status);
    }

    @Override
    public Long add17Product(ProductSaveReqVO createReqVO) {
        // 设置状态为待审核
        createReqVO.setStatus(ProductStatusEnum.WAIT_AUDIT.getStatus());
        if (createReqVO.getName() != null) {
            createReqVO.setName(createReqVO.getName().trim());
            createReqVO.setHash(DigestUtil.sha256Hex(createReqVO.getName()));
        }

        // 查询编码是否已经存在
        ProductDO oldProduct = productMapper.selectByAliasName(createReqVO.getAliasName());
        if (oldProduct == null) {
            // 不存在直接新增
            ProductDO product = BeanUtils.toBean(createReqVO, ProductDO.class);
            productMapper.insert(product);
            return product.getId();
        }

        // 存在更新
        // 图片合并
        List<String> noteImages = oldProduct.getNoteImages();
        if (noteImages != null && CollUtil.isNotEmpty(createReqVO.getNoteImages())) {
            noteImages.addAll(createReqVO.getNoteImages());
        }

        oldProduct.setNoteImages(noteImages);
        oldProduct.setAttrs(createReqVO.getAttrs());
        // 状态改为待审核
        oldProduct.setStatus(ProductStatusEnum.WAIT_AUDIT.getStatus());
        productMapper.updateById(oldProduct);
        return oldProduct.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void xhsSyncProduct(ProductXhsSyncReqVO createReqVO) {
       // 名称hash
       String hash = DigestUtil.sha256Hex(createReqVO.getName());
       // 根据hash查询商品
       ProductDO product = productMapper.selectByHash(hash);
       if (product != null) {
            if (CollUtil.isNotEmpty(product.getNoteImages())) {
                return;
            }
            // 存在，但笔记图片为空，则更新图片
            product.setNoteImages(createReqVO.getNoteImages());
            productMapper.updateById(product);
            return;
       }

        // 根据分类名称查询分类
        ProductTypeDO productType = productTypeMapper.selectByName(createReqVO.getType());
        if (productType == null) {
             // 不存在则新增
             productType = new ProductTypeDO();
             productType.setName(createReqVO.getType());
             productTypeMapper.insert(productType);
        }
       // 新增商品
       BigDecimal price = null;
       if (createReqVO.getCostPrice() != null) {
            price = createReqVO.getCostPrice().divide(BigDecimal.valueOf(100));
       }
       // 不存在则新增
       product = new ProductDO()
           .setName(createReqVO.getName())
           .setHash(hash)
           .setNoteImages(createReqVO.getNoteImages())
           .setCostPrice(price)
           .setSettlementPrice(price)
           .setStatus(ProductStatusEnum.ONLINE.getStatus())
           .setType(productType.getId());
       productMapper.insert(product);

    }

}