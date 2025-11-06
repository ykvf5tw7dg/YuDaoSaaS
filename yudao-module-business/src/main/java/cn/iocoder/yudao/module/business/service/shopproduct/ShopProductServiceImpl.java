package cn.iocoder.yudao.module.business.service.shopproduct;

import cn.hutool.core.collection.CollUtil;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import cn.iocoder.yudao.module.business.dal.dataobject.producttype.ProductTypeDO;
import cn.iocoder.yudao.module.business.dal.dataobject.shop.ShopDO;
import cn.iocoder.yudao.module.business.dal.dataobject.shopproduct.ShopProductDO;
import cn.iocoder.yudao.module.business.dal.dataobject.shopproduct.ShopProductSkuDO;
import cn.iocoder.yudao.framework.common.biz.system.tenant.TenantCommonApi;
import cn.iocoder.yudao.framework.common.biz.system.tenant.dto.TenantDTO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.business.dal.mysql.product.ProductMapper;
import cn.iocoder.yudao.module.business.dal.mysql.producttype.ProductTypeMapper;
import cn.iocoder.yudao.module.business.dal.mysql.shop.ShopMapper;
import cn.iocoder.yudao.module.business.dal.mysql.shopproduct.ShopProductMapper;
import cn.iocoder.yudao.module.business.dal.mysql.shopproduct.ShopProductSkuMapper;
import cn.iocoder.yudao.module.business.enums.ProductStatusEnum;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 店铺商品 Service 实现类
 *
 * @author 德鲁艾萌
 */
@Service
@Validated
public class ShopProductServiceImpl implements ShopProductService {

    @Resource
    private ShopProductMapper shopProductMapper;

    @Resource
    private ProductMapper productMapper;

    @Resource
    private ProductTypeMapper productTypeMapper;

    @Resource
    private ShopMapper shopMapper;

    @Resource
    private ShopProductSkuMapper shopProductSkuMapper;

    @Resource
    private TenantCommonApi tenantCommonApi;

    @Override
    public Long createShopProduct(ShopProductSaveReqVO createReqVO) {
        // 插入
        ShopProductDO shopProduct = BeanUtils.toBean(createReqVO, ShopProductDO.class);
        shopProductMapper.insert(shopProduct);

        // 返回
        return shopProduct.getId();
    }

    @Override
    public void updateShopProduct(ShopProductSaveReqVO updateReqVO) {
        // 校验存在
        validateShopProductExists(updateReqVO.getId());
        // 更新
        ShopProductDO updateObj = BeanUtils.toBean(updateReqVO, ShopProductDO.class);
        shopProductMapper.updateById(updateObj);
    }

    @Override
    public void deleteShopProduct(Long id) {
        // 校验存在
        validateShopProductExists(id);
        // 删除
        shopProductMapper.deleteByIdPerm(id);
    }

    @Override
        public void deleteShopProductListByIds(List<Long> ids) {
        // 校验存在
        validateShopProductExists(ids);
        // 删除
        shopProductMapper.deleteByIdsPerm(ids);
        }

    private void validateShopProductExists(List<Long> ids) {
        List<ShopProductDO> list = shopProductMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
    }

    private void validateShopProductExists(Long id) {
        if (shopProductMapper.selectById(id) == null) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public ShopProductDO getShopProduct(Long id) {
        return shopProductMapper.selectById(id);
    }

    @Override
    public PageResult<ShopProductDO> getShopProductPage(ShopProductPageReqVO pageReqVO) {
        return shopProductMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void importShopProduct(List<ShopProductImportVO> originalList, Long shopId) {

        // 查询店铺信息
        ShopDO shop = shopMapper.selectById(shopId);
        if (shop == null) {
            throw exception(SHOP_NOT_EXISTS);
        }
        // 导入修改，新增skuId，因此以itemId去重后，作为原来的list走原来的逻辑
        List<ShopProductImportVO> list = originalList.stream()
            .collect(Collectors.toMap(
                ShopProductImportVO::getItemId,
                Function.identity(),
                (existing, replacement) -> existing  // 保留第一个元素
            ))
            .values()
            .stream()
            .collect(Collectors.toList());


      
        

        // 查询系统商品，以名称为key，id为value转为map
        List<ProductDO> productList = productMapper.selectList(
            new LambdaQueryWrapper<ProductDO>()
                .select(ProductDO::getId, ProductDO::getName)
        );
        Map<String, Long> productMap = productList.stream()
            .collect(Collectors.toMap(product -> product.getName().trim(), ProductDO::getId));

        // 查找已有的店铺商品
        List<ShopProductDO> existingShopProducts = shopProductMapper.selectList(
            new LambdaQueryWrapper<ShopProductDO>()
                .eq(ShopProductDO::getShopId, shopId)
        );
        // 过滤出已有的店铺商品，使用map
        Map<String, ShopProductDO> existingShopProductMap = existingShopProducts.stream()
            .collect(Collectors.toMap(ShopProductDO::getOnlineProductId, Function.identity()));

        // 导入的内容，转为map，用于查找删除的商品
        Map<String, ShopProductImportVO> importMap = list.stream()
            .collect(Collectors.toMap(ShopProductImportVO::getItemId, Function.identity()));
        
        // 删除的商品
        List<Long> deleteIds = new ArrayList<>();
        for (ShopProductDO shopProduct : existingShopProducts) {
            if (!importMap.containsKey(shopProduct.getOnlineProductId())) {
                deleteIds.add(shopProduct.getId());
            }
        }

        Map<String, Long> productOnlineIdMap = new HashMap<>();

        // 存在的更新，不存在的插入
        List<ShopProductDO> insertList = new ArrayList<>();
        List<ShopProductDO> updateList = new ArrayList<>();
       

        for (ShopProductImportVO importVO : list) {
            if (importVO.getProductName() == null) {
                continue;
            }
            // name 移除前后空格
            importVO.setProductName(importVO.getProductName().trim());  
            Long productId = productMap.get(importVO.getProductName());

            if (productId == null) {
                continue;
            }

            productOnlineIdMap.put(importVO.getItemId(), productId);

            ShopProductDO shopProduct = new ShopProductDO()
                .setShopId(shopId)
                .setProductId(productId)
                .setOnlineProductId(importVO.getItemId());

            ShopProductDO existingShopProduct = existingShopProductMap.get(shopProduct.getOnlineProductId());
            if (existingShopProduct != null) {
                shopProduct.setId(existingShopProduct.getId());
                updateList.add(shopProduct);
            } else {    
                insertList.add(shopProduct);
            }
        }
        

          // 处理sku关联表，查询原有的所有关联
        List<ShopProductSkuDO> existingSkuList = shopProductSkuMapper.selectList(
            new LambdaQueryWrapper<ShopProductSkuDO>()
                .eq(ShopProductSkuDO::getShopId, shopId)
        );
        Map<String, ShopProductSkuDO> existingSkuMap = existingSkuList.stream()
            .collect(Collectors.toMap(ShopProductSkuDO::getSkuId, Function.identity()));

        List<ShopProductSkuDO> insertSkuList = new ArrayList<>();
        List<ShopProductSkuDO> updateSkuList = new ArrayList<>();
        List<Long> deleteSkuIds = new ArrayList<>();
        
        for (ShopProductImportVO importVO : originalList) {
            if (importVO.getSkuId() == null || productOnlineIdMap.get(importVO.getItemId()) == null) {
                continue;
            }
            ShopProductSkuDO existingSku = existingSkuMap.get(importVO.getSkuId());
            if (existingSku != null) {
                existingSku.setOnlineProductId(importVO.getItemId());
                updateSkuList.add(existingSku);
                existingSkuMap.remove(importVO.getSkuId());
            } else {
                ShopProductSkuDO shopProductSku = new ShopProductSkuDO()
                    .setShopId(shopId)
                    .setSkuId(importVO.getSkuId())
                    .setShopSku(shop.getShopId() + importVO.getSkuId())
                    .setOnlineProductId(importVO.getItemId())
                    .setProductId(productOnlineIdMap.get(importVO.getItemId()));
                insertSkuList.add(shopProductSku);
            }
        }

        deleteSkuIds.addAll(existingSkuMap.values().stream().map(ShopProductSkuDO::getId).collect(Collectors.toList()));

    

        // 插入
        if (CollUtil.isNotEmpty(insertList)) {
            shopProductMapper.insertBatch(insertList);
        }
        // 更新
        if (CollUtil.isNotEmpty(updateList)) {
            shopProductMapper.updateBatch(updateList);
        }
        // 删除
        if (CollUtil.isNotEmpty(deleteIds)) {
            shopProductMapper.deleteByIds(deleteIds);
        }

        // 插入sku
        if (CollUtil.isNotEmpty(insertSkuList)) {
            shopProductSkuMapper.insertBatch(insertSkuList);
        }
        // 更新sku
        if (CollUtil.isNotEmpty(updateSkuList)) {
            shopProductSkuMapper.updateBatch(updateSkuList);
        }
        // 删除sku
        if (CollUtil.isNotEmpty(deleteSkuIds)) {
            shopProductSkuMapper.deleteByIds(deleteSkuIds);
        }
    }

    @Override
    public List<String> getNoteImages(String itemId) {
        // 查询店铺商品信息
        ShopProductDO shopProduct = shopProductMapper.selectOne(
            new LambdaQueryWrapper<ShopProductDO>()
                .eq(ShopProductDO::getOnlineProductId, itemId)
        );
        if (shopProduct == null) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
        // 查询商品信息
        ProductDO product = productMapper.selectById(shopProduct.getProductId());
        if (product == null) {
            throw exception(PRODUCT_NOT_EXISTS);
        }
        
        return product.getNoteImages();
    }

    /**
     * 验证笔记数量
     */
    private void verifyNoteCount() {
        // 查询租户信息
        TenantDTO tenant = tenantCommonApi.getTenant(TenantContextHolder.getRequiredTenantId());
        if (tenant == null) {
            throw exception(TENANT_NOT_EXISTS);
        }
        // 验证笔记数量
        if (tenant.getNoteCount() <= 0) {
            throw exception(NOTE_COUNT_NOT_ENOUGH);
        }
    }

    @Override
    public ShopProductPublishVO getPublishInfo(String itemId) {
        verifyNoteCount();

        ShopProductDO shopProduct = shopProductMapper.selectOne(
            new LambdaQueryWrapper<ShopProductDO>()
                .eq(ShopProductDO::getOnlineProductId, itemId)
        );
        if (shopProduct == null) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
        // 查询商品信息
        ProductDO product = productMapper.selectById(shopProduct.getProductId());
        if (product == null) {
            throw exception(PRODUCT_NOT_EXISTS);
        }
        
        // 查询商品分类信息
        ProductTypeDO productType = productTypeMapper.selectById(product.getType());

        ShopProductPublishVO publishVO = new ShopProductPublishVO()
            .setProductName(product.getName());

        if (productType != null) {
            if (productType.getTitle() != null) {
                publishVO.setTitle(Arrays.asList(productType.getTitle().split("\n")));
            }
            if (productType.getSubtitle() != null) {
                publishVO.setSubtitle(Arrays.asList(productType.getSubtitle().split("\n")));
            }
            if (productType.getSellingPoint() != null) {
                // 如果包含, 则使用,分割，否则使用空格
                if (productType.getSellingPoint().contains(",")) {
                    publishVO.setSellingPoint(Arrays.asList(productType.getSellingPoint().split(",")));
                } else {
                    publishVO.setSellingPoint(Arrays.asList(productType.getSellingPoint().split(" ")));
                }
            }
        }

        if (product.getNoteImages() != null) {
            publishVO.setNoteImages(product.getNoteImages());
        }

        return publishVO;
    }

    @Override
    public List<String> getShopProductIds(Long shopId) {
        return shopProductMapper.selectList(
            new LambdaQueryWrapper<ShopProductDO>()
                .select(ShopProductDO::getOnlineProductId)
                .eq(ShopProductDO::getShopId, shopId)
        ).stream().map(ShopProductDO::getOnlineProductId).collect(Collectors.toList());
    }

    @Override
    public List<ShopProductSelectVO> getSelectList(String shopId) {
        // 查询店铺信息
        ShopDO shop = shopMapper.selectOne(
            new LambdaQueryWrapper<ShopDO>()
                .eq(ShopDO::getShopId, shopId)
        );
        if (shop == null) {
            throw exception(SHOP_NOT_EXISTS);
        }
        
        // 查询店铺商品信息
        List<ShopProductDO> shopProductList = shopProductMapper.selectList(
            new LambdaQueryWrapper<ShopProductDO>()
                .eq(ShopProductDO::getShopId, shop.getId())
        );

        // 查询商品信息
        List<ProductDO> productList = productMapper.selectList(
            new LambdaQueryWrapper<ProductDO>()
                .in(ProductDO::getId, shopProductList.stream().map(ShopProductDO::getProductId).collect(Collectors.toList()))
                .eq(ProductDO::getStatus, ProductStatusEnum.ONLINE.getStatus())
        );
        Map<Long, ProductDO> productMap = productList.stream()
            .collect(Collectors.toMap(ProductDO::getId, Function.identity()));

        // 查询商品分类信息
        List<ProductTypeDO> productTypeList = productTypeMapper.selectList();

        // 分类和商品信息转为map
        Map<Long, ProductTypeDO> productTypeMap = productTypeList.stream()
            .collect(Collectors.toMap(ProductTypeDO::getId, Function.identity()));

        // 转换为VO
        List<ShopProductSelectVO> selectList = shopProductList.stream()
            .filter(shopProduct -> productMap.containsKey(shopProduct.getProductId()))
            .map(shopProduct -> {
                ProductDO product = productMap.get(shopProduct.getProductId());
                if (product == null) {
                    return null;
                }
                ProductTypeDO productType = productTypeMap.get(product.getType());
                if (productType == null) {
                    return null;
                }

                ShopProductSelectVO selectVO = new ShopProductSelectVO();
                selectVO.setId(shopProduct.getId());
                selectVO.setName(product.getName());
                selectVO.setOnlineProductId(shopProduct.getOnlineProductId());
                selectVO.setLogoImage(CollUtil.isNotEmpty(product.getNoteImages()) ? 
                    product.getNoteImages().get(0) + "?imageMogr2/thumbnail/!10p" : null);
                selectVO.setProductTypeId(productType.getId());
                selectVO.setProductTypeName(productType.getName()); 
                return selectVO;
            })
            .filter(Objects::nonNull)
            // 按照typeId排序
            .sorted(Comparator.comparing(ShopProductSelectVO::getProductTypeId))
            .collect(Collectors.toList());

        return selectList;
    }

}