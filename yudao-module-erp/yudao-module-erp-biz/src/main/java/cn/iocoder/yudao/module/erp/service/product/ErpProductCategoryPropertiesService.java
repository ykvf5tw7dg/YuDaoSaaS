package cn.iocoder.yudao.module.erp.service.product;


import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import jakarta.validation.Valid;

/**
 * ERP 产品分类属性 Service 接口
 *
 * @author Panda
 */
public interface ErpProductCategoryPropertiesService {

    /**
     * 创建ERP 产品分类属性
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategoryProperties(@Valid ErpProductCategoryPropertiesSaveReqVO createReqVO);

    /**
     * 更新ERP 产品分类属性
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategoryProperties(@Valid ErpProductCategoryPropertiesSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品分类属性
     *
     * @param id 编号
     */
    void deleteProductCategoryProperties(Long id);

    /**
     * 获得ERP 产品分类属性
     *
     * @param id 编号
     * @return ERP 产品分类属性
     */
    ErpProductCategoryPropertiesDO getProductCategoryProperties(Long id);

    /**
     * 获得ERP 产品分类属性分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品分类属性分页
     */
    PageResult<ErpProductCategoryPropertiesDO> getProductCategoryPropertiesPage(ErpProductCategoryPropertiesPageReqVO pageReqVO);

}