package cn.iocoder.yudao.module.erp.service.productpropertiesmap;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductPropertiesMapDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import java.util.List;

/**
 * ERP 产品属性映射 Service 接口
 *
 * @author 管理员
 */
public interface ErpProductPropertiesMapService {

    /**
     * 创建ERP 产品属性映射
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductPropertiesMap(@Valid ErpProductPropertiesMapSaveReqVO createReqVO);

    /**
     * 更新ERP 产品属性映射
     *
     * @param updateReqVO 更新信息
     */
    void updateProductPropertiesMap(@Valid ErpProductPropertiesMapSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品属性映射
     *
     * @param id 编号
     */
    void deleteProductPropertiesMap(Long id);

    List<ErpProductPropertiesMapRespVO> buildProductPropertiesMapVOList(List<ErpProductPropertiesMapDO> list);

    /**
     * 获得ERP 产品属性映射
     *
     * @param id 编号
     * @return ERP 产品属性映射
     */
    ErpProductPropertiesMapDO getProductPropertiesMap(Long id);

    /**
     * 获得ERP 产品属性映射分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品属性映射分页
     */
    PageResult<ErpProductPropertiesMapDO> getProductPropertiesMapPage(ErpProductPropertiesMapPageReqVO pageReqVO);

}