package cn.iocoder.yudao.module.crm.service.statistics;

import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByCustomerRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByDateRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByUserRespVO;

import java.util.List;

/**
 * CRM 成交订单统计 Service 接口
 */
public interface CrmStatisticsDealOrderService {

    /**
     * 成交订单按时间统计
     *
     * @param reqVO 请求参数
     * @return 统计数据
     */
    List<CrmStatisticsDealOrderSummaryByDateRespVO> getDealOrderSummaryByDate(CrmStatisticsDealOrderReqVO reqVO);

    /**
     * 成交订单按客户统计
     *
     * @param reqVO 请求参数
     * @return 统计数据
     */
    List<CrmStatisticsDealOrderSummaryByCustomerRespVO> getDealOrderSummaryByCustomer(CrmStatisticsDealOrderReqVO reqVO);

    /**
     * 成交订单按销售人员统计
     *
     * @param reqVO 请求参数
     * @return 统计数据
     */
    List<CrmStatisticsDealOrderSummaryByUserRespVO> getDealOrderSummaryByUser(CrmStatisticsDealOrderReqVO reqVO);

}
