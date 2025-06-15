package cn.iocoder.yudao.module.business.service.producttype;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.producttype.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.producttype.ProductTypeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 产品分类 Service 接口
 *
 * @author 德鲁艾萌
 */
public interface ProductTypeService {

    /**
     * 创建产品分类
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductType(@Valid ProductTypeSaveReqVO createReqVO);

    /**
     * 更新产品分类
     *
     * @param updateReqVO 更新信息
     */
    void updateProductType(@Valid ProductTypeSaveReqVO updateReqVO);

    /**
     * 删除产品分类
     *
     * @param id 编号
     */
    void deleteProductType(Long id);

    /**
    * 批量删除产品分类
    *
    * @param ids 编号
    */
    void deleteProductTypeListByIds(List<Long> ids);

    /**
     * 获得产品分类
     *
     * @param id 编号
     * @return 产品分类
     */
    ProductTypeDO getProductType(Long id);

    /**
     * 获得产品分类分页
     *
     * @param pageReqVO 分页查询
     * @return 产品分类分页
     */
    PageResult<ProductTypeDO> getProductTypePage(ProductTypePageReqVO pageReqVO);

}