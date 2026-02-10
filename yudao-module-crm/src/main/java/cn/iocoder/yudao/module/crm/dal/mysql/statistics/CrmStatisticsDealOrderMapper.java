package cn.iocoder.yudao.module.crm.dal.mysql.statistics;

import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByCustomerRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByDateRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByUserRespVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * CRM 成交订单统计 Mapper
 */
@Mapper
public interface CrmStatisticsDealOrderMapper {

    /**
     * 成交订单按日期统计
     */
    List<CrmStatisticsDealOrderSummaryByDateRespVO> selectDealOrderSummaryByDate(CrmStatisticsDealOrderReqVO reqVO);

    /**
     * 成交订单按客户统计
     */
    List<CrmStatisticsDealOrderSummaryByCustomerRespVO> selectDealOrderSummaryByCustomer(CrmStatisticsDealOrderReqVO reqVO);

    /**
     * 成交订单按销售人员统计
     */
    List<CrmStatisticsDealOrderSummaryByUserRespVO> selectDealOrderSummaryByUser(CrmStatisticsDealOrderReqVO reqVO);

}
