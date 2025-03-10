package cn.iocoder.yudao.module.erp.service.productcategorypropertiesvalue;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value.ErpProductCategoryPropertiesValuePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value.ErpProductCategoryPropertiesValueSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesValueDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 产品分类属性值 Service 接口
 *
 * @author 管理员
 */
public interface ErpProductCategoryPropertiesValueService {

    /**
     * 创建ERP 产品分类属性值
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategoryPropertiesValue(@Valid ErpProductCategoryPropertiesValueSaveReqVO createReqVO);

    /**
     * 更新ERP 产品分类属性值
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategoryPropertiesValue(@Valid ErpProductCategoryPropertiesValueSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品分类属性值
     *
     * @param id 编号
     */
    void deleteProductCategoryPropertiesValue(Long id);

    /**
     * 获得ERP 产品分类属性值
     *
     * @param id 编号
     * @return ERP 产品分类属性值
     */
    ErpProductCategoryPropertiesValueDO getProductCategoryPropertiesValue(Long id);

    /**
     * 获得ERP 产品分类属性值分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品分类属性值分页
     */
    PageResult<ErpProductCategoryPropertiesValueDO> getProductCategoryPropertiesValuePage(ErpProductCategoryPropertiesValuePageReqVO pageReqVO);

}