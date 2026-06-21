package cn.iocoder.yudao.module.shop.service.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.product.vo.ShopProductPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.product.vo.ShopProductSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.product.ShopProductDO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 商品信息 Service 接口。
 */
public interface ShopProductService {

    /**
     * 创建商品。
     *
     * @param createReqVO 商品创建参数
     * @return 商品编号
     */
    Long createProduct(ShopProductSaveReqVO createReqVO);

    /**
     * 更新商品。
     *
     * @param updateReqVO 商品更新参数
     */
    void updateProduct(ShopProductSaveReqVO updateReqVO);

    /**
     * 上传并更新商品图片。
     *
     * @param id   商品编号
     * @param file 商品图片
     * @return 图片访问地址
     */
    String updateProductPicture(Long id, MultipartFile file);

    /**
     * 删除商品图片。
     *
     * @param id 商品编号
     */
    void deleteProductPicture(Long id);

    /**
     * 删除商品。
     *
     * @param id 商品编号
     */
    void deleteProduct(Long id);

    /**
     * 批量删除商品。
     *
     * @param ids 商品编号列表
     */
    void deleteProductList(List<Long> ids);

    /**
     * 获取商品分页。
     *
     * @param pageReqVO 商品分页查询参数
     * @return 商品分页
     */
    PageResult<ShopProductDO> getProductPage(ShopProductPageReqVO pageReqVO);

    /**
     * 获取商品。
     *
     * @param id 商品编号
     * @return 商品
     */
    ShopProductDO getProduct(Long id);

    /**
     * 校验商品存在。
     *
     * @param id 商品编号
     */
    void validateProductExists(Long id);

}
