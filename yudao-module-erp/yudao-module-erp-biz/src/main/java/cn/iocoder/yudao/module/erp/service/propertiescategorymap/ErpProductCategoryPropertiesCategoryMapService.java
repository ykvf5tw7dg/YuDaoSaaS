package cn.iocoder.yudao.module.erp.service.propertiescategorymap;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesCategoryMapDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 产品分类属性绑定 Service 接口
 *
 * @author 管理员
 */
public interface ErpProductCategoryPropertiesCategoryMapService {

    /**
     * 创建ERP 产品分类属性绑定
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategoryPropertiesCategoryMap(@Valid ErpProductCategoryPropertiesCategoryMapSaveReqVO createReqVO);

    /**
     * 更新ERP 产品分类属性绑定
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategoryPropertiesCategoryMap(@Valid ErpProductCategoryPropertiesCategoryMapSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品分类属性绑定
     *
     * @param id 编号
     */
    void deleteProductCategoryPropertiesCategoryMap(Long id);

    /**
     * 获得ERP 产品分类属性绑定
     *
     * @param id 编号
     * @return ERP 产品分类属性绑定
     */
    ErpProductCategoryPropertiesCategoryMapDO getProductCategoryPropertiesCategoryMap(Long id);

    /**
     * 获得ERP 产品分类属性绑定分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品分类属性绑定分页
     */
    PageResult<ErpProductCategoryPropertiesCategoryMapDO> getProductCategoryPropertiesCategoryMapPage(ErpProductCategoryPropertiesCategoryMapPageReqVO pageReqVO);

}