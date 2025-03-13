package cn.iocoder.yudao.module.erp.service.product;


import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;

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
     * 获得ERP 产品分类属性列表
     *
     * @param ids 编号数组
     * @return ERP 产品分类属性 VO 列表
     */
    List<ErpProductCategoryPropertiesRespVO> getProductCategoryPropertiesVOList(Collection<Long> ids);

    /**
     * 获得ERP 产品分类属性
     *
     * @param id 编号
     * @return ERP 产品分类属性
     */
    ErpProductCategoryPropertiesDO getProductCategoryProperties(Long id);

    /**
     * 获得ERP 产品分类属性 VO Map
     *
     * @param ids 编号数组
     * @return ERP 产品分类属性 VO Map
     */
    default Map<Long, ErpProductCategoryPropertiesRespVO> getProductCategoryPropertiesVOMap(Collection<Long> ids) {
        return convertMap(getProductCategoryPropertiesVOList(ids), ErpProductCategoryPropertiesRespVO::getId);
    }



    /**
     * 获得ERP 产品分类属性分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品分类属性分页
     */
    PageResult<ErpProductCategoryPropertiesDO> getProductCategoryPropertiesPage(ErpProductCategoryPropertiesPageReqVO pageReqVO);

}