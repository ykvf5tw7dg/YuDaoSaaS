package cn.iocoder.yudao.module.erp.service.product;
import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.ErpProductCategoryFaultPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.ErpProductCategoryFaultSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryFaultDO;
import jakarta.validation.*;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * ERP 产品分类故障 Service 接口
 *
 * @author Panda
 */
public interface ErpProductCategoryFaultService {

    /**
     * 创建ERP 产品分类故障
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategoryFault(@Valid ErpProductCategoryFaultSaveReqVO createReqVO);

    /**
     * 更新ERP 产品分类故障
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategoryFault(@Valid ErpProductCategoryFaultSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品分类故障
     *
     * @param id 编号
     */
    void deleteProductCategoryFault(Long id);

    /**
     * 获得ERP 产品分类故障
     *
     * @param id 编号
     * @return ERP 产品分类故障
     */
    ErpProductCategoryFaultDO getProductCategoryFault(Long id);

    /**
     * 获得ERP 产品分类故障分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品分类故障分页
     */
    PageResult<ErpProductCategoryFaultDO> getProductCategoryFaultPage(ErpProductCategoryFaultPageReqVO pageReqVO);

}