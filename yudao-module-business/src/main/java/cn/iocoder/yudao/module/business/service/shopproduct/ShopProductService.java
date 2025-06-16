package cn.iocoder.yudao.module.business.service.shopproduct;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.shopproduct.ShopProductDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 店铺商品 Service 接口
 *
 * @author 德鲁艾萌
 */
public interface ShopProductService {

    /**
     * 创建店铺商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createShopProduct(@Valid ShopProductSaveReqVO createReqVO);

    /**
     * 更新店铺商品
     *
     * @param updateReqVO 更新信息
     */
    void updateShopProduct(@Valid ShopProductSaveReqVO updateReqVO);

    /**
     * 删除店铺商品
     *
     * @param id 编号
     */
    void deleteShopProduct(Long id);

    /**
    * 批量删除店铺商品
    *
    * @param ids 编号
    */
    void deleteShopProductListByIds(List<Long> ids);

    /**
     * 获得店铺商品
     *
     * @param id 编号
     * @return 店铺商品
     */
    ShopProductDO getShopProduct(Long id);

    /**
     * 获得店铺商品分页
     *
     * @param pageReqVO 分页查询
     * @return 店铺商品分页
     */
    PageResult<ShopProductDO> getShopProductPage(ShopProductPageReqVO pageReqVO);

    /**
     * 导入店铺商品
     *
     * @param list 店铺商品列表
     * @param shopId 店铺ID
     */
    void importShopProduct(List<ShopProductImportVO> list, Long shopId);

    /**
     * 获取商品笔记图片
     *
     * @param itemId 商品ID
     * @return 商品笔记图片
     */
    List<String> getNoteImages(String itemId);

    /**
     * 获取商品发布信息
     *
     * @param itemId 商品ID
     * @return 商品发布信息
     */
    ShopProductPublishVO getPublishInfo(String itemId);


    /**
     * 获取店铺商品ID列表
     *
     * @param shopId 店铺ID
     * @return 店铺商品ID列表
     */
    List<String> getShopProductIds(Long shopId);


    /**
     * 获取店铺商品选择列表
     *
     * @param shopId 店铺ID (小红书在线店铺ID)
     * @return 店铺商品选择列表
     */
    List<ShopProductSelectVO> getSelectList(String shopId);

}