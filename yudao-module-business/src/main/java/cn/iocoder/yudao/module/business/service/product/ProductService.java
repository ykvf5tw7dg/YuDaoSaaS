package cn.iocoder.yudao.module.business.service.product;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.product.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.product.ProductDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 产品管理 Service 接口
 *
 * @author 德鲁艾萌
 */
public interface ProductService {

    /**
     * 创建产品管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduct(@Valid ProductSaveReqVO createReqVO);

    /**
     * 更新产品管理
     *
     * @param updateReqVO 更新信息
     */
    void updateProduct(@Valid ProductSaveReqVO updateReqVO);

    /**
     * 删除产品管理
     *
     * @param id 编号
     */
    void deleteProduct(Long id);

    /**
    * 批量删除产品管理
    *
    * @param ids 编号
    */
    void deleteProductListByIds(List<Long> ids);

    /**
     * 获得产品管理
     *
     * @param id 编号
     * @return 产品管理
     */
    ProductDO getProduct(Long id);


    /**
     * 根据名称获得产品管理
     *
     * @param name 名称
     * @return 产品管理
     */
    ProductDO getProductByName(String name);

    /**
     * 获得产品管理分页
     *
     * @param pageReqVO 分页查询
     * @return 产品管理分页
     */
    PageResult<ProductDO> getProductPage(ProductPageReqVO pageReqVO);

    /**
     * 批量更新状态
     *
     * @param ids 编号
     * @param status 状态
     */
    void batchUpdateStatus(List<Long> ids, Integer status);


    /**
     * 17网上架商品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long add17Product(ProductSaveReqVO createReqVO);

    /**
     * 小红书同步商品
     *
     * @param createReqVO 创建信息
     */
    void xhsSyncProduct(ProductXhsSyncReqVO createReqVO);

    /**
     * 扩展图片
     *
     * @param expandReqVO 扩展信息
     * @return 扩展响应
     */
    ProductExpandRespVO expandImage(ProductExpandReqVO expandReqVO);
}