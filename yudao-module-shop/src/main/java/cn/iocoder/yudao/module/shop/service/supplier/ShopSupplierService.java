package cn.iocoder.yudao.module.shop.service.supplier;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.supplier.vo.ShopSupplierPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.supplier.vo.ShopSupplierSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.supplier.ShopSupplierDO;

import java.util.List;

/**
 * 供应商 Service 接口。
 */
public interface ShopSupplierService {

    /**
     * 创建供应商。
     *
     * @param createReqVO 供应商创建参数
     * @return 供应商编号
     */
    Long createSupplier(ShopSupplierSaveReqVO createReqVO);

    /**
     * 更新供应商。
     *
     * @param updateReqVO 供应商更新参数
     */
    void updateSupplier(ShopSupplierSaveReqVO updateReqVO);

    /**
     * 删除供应商。
     *
     * @param id 供应商编号
     */
    void deleteSupplier(Long id);

    /**
     * 批量删除供应商。
     *
     * @param ids 供应商编号列表
     */
    void deleteSupplierList(List<Long> ids);

    /**
     * 获取供应商分页。
     *
     * @param pageReqVO 供应商分页查询参数
     * @return 供应商分页
     */
    PageResult<ShopSupplierDO> getSupplierPage(ShopSupplierPageReqVO pageReqVO);

    /**
     * 获取供应商。
     *
     * @param id 供应商编号
     * @return 供应商
     */
    ShopSupplierDO getSupplier(Long id);

    /**
     * 校验供应商存在。
     *
     * @param id 供应商编号
     */
    void validateSupplierExists(Long id);

}
