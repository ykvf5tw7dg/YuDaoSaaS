package cn.iocoder.yudao.module.crm.service.dealorder;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderArchiveReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderSaveReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.dealorder.CrmDealOrderDO;

/**
 * CRM 成交订单 Service 接口
 */
public interface CrmDealOrderService {

    /**
     * 创建成交订单
     *
     * @param createReqVO 创建信息
     * @param userId      操作人
     * @return 编号
     */
    Long createDealOrder(CrmDealOrderSaveReqVO createReqVO, Long userId);

    /**
     * 更新成交订单
     *
     * @param updateReqVO 更新信息
     */
    void updateDealOrder(CrmDealOrderSaveReqVO updateReqVO);

    /**
     * 删除成交订单
     *
     * @param id 编号
     */
    void deleteDealOrder(Long id);

    /**
     * 归档/取消归档成交订单
     *
     * @param reqVO 请求
     */
    void archiveDealOrder(CrmDealOrderArchiveReqVO reqVO);

    /**
     * 获得成交订单
     *
     * @param id 编号
     * @return 成交订单
     */
    CrmDealOrderDO getDealOrder(Long id);

    /**
     * 获得成交订单分页
     *
     * @param pageReqVO 分页查询
     * @param userId    用户编号
     * @return 分页结果
     */
    PageResult<CrmDealOrderDO> getDealOrderPage(CrmDealOrderPageReqVO pageReqVO, Long userId);

}
