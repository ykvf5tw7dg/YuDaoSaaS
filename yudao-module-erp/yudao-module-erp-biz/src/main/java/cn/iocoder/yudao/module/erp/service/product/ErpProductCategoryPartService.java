package cn.iocoder.yudao.module.erp.service.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPartPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPartSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPartDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 产品分类部位 Service 接口
 *
 * @author 管理员
 */
public interface ErpProductCategoryPartService {

    /**
     * 创建ERP 产品分类部位
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategoryPart(@Valid ErpProductCategoryPartSaveReqVO createReqVO);

    /**
     * 更新ERP 产品分类部位
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategoryPart(@Valid ErpProductCategoryPartSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品分类部位
     *
     * @param id 编号
     */
    void deleteProductCategoryPart(Long id);

    /**
     * 获得ERP 产品分类部位
     *
     * @param id 编号
     * @return ERP 产品分类部位
     */
    ErpProductCategoryPartDO getProductCategoryPart(Long id);

    /**
     * 获得ERP 产品分类部位分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品分类部位分页
     */
    PageResult<ErpProductCategoryPartDO> getProductCategoryPartPage(ErpProductCategoryPartPageReqVO pageReqVO);

}