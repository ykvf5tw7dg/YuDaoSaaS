package cn.iocoder.yudao.module.crm.service.statistics;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByCustomerRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByDateRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.statistics.vo.dealorder.CrmStatisticsDealOrderSummaryByUserRespVO;
import cn.iocoder.yudao.module.crm.dal.mysql.statistics.CrmStatisticsDealOrderMapper;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.MapUtils.findAndThen;

/**
 * CRM 成交订单统计 Service 实现类
 */
@Service
@Validated
public class CrmStatisticsDealOrderServiceImpl implements CrmStatisticsDealOrderService {

    @Resource
    private CrmStatisticsDealOrderMapper dealOrderMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;

    @Override
    public List<CrmStatisticsDealOrderSummaryByDateRespVO> getDealOrderSummaryByDate(CrmStatisticsDealOrderReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }
        // 2. 按天统计
        List<CrmStatisticsDealOrderSummaryByDateRespVO> list = dealOrderMapper.selectDealOrderSummaryByDate(reqVO);
        // 3. 按间隔合并数据
        List<LocalDateTime[]> timeRanges = LocalDateTimeUtils.getDateRangeList(reqVO.getTimes()[0], reqVO.getTimes()[1], reqVO.getInterval());
        return convertList(timeRanges, times -> {
            int orderCount = list.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .mapToInt(CrmStatisticsDealOrderSummaryByDateRespVO::getOrderCount)
                    .sum();
            BigDecimal orderPrice = list.stream()
                    .filter(vo -> LocalDateTimeUtils.isBetween(times[0], times[1], vo.getTime()))
                    .map(CrmStatisticsDealOrderSummaryByDateRespVO::getOrderPrice)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal avgPrice = orderCount == 0 ? BigDecimal.ZERO :
                    orderPrice.divide(BigDecimal.valueOf(orderCount), 2, RoundingMode.HALF_UP);
            return new CrmStatisticsDealOrderSummaryByDateRespVO()
                    .setTime(LocalDateTimeUtils.formatDateRange(times[0], times[1], reqVO.getInterval()))
                    .setOrderCount(orderCount)
                    .setOrderPrice(orderPrice)
                    .setAvgOrderPrice(avgPrice);
        });
    }

    @Override
    public List<CrmStatisticsDealOrderSummaryByCustomerRespVO> getDealOrderSummaryByCustomer(CrmStatisticsDealOrderReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }
        // 2. 统计
        List<CrmStatisticsDealOrderSummaryByCustomerRespVO> list = dealOrderMapper.selectDealOrderSummaryByCustomer(reqVO);
        list.forEach(item -> item.setAvgOrderPrice(calcAvgPrice(item.getOrderPrice(), item.getOrderCount())));
        return list;
    }

    @Override
    public List<CrmStatisticsDealOrderSummaryByUserRespVO> getDealOrderSummaryByUser(CrmStatisticsDealOrderReqVO reqVO) {
        // 1. 获得用户编号数组
        reqVO.setUserIds(getUserIds(reqVO));
        if (CollUtil.isEmpty(reqVO.getUserIds())) {
            return Collections.emptyList();
        }
        // 2. 统计
        List<CrmStatisticsDealOrderSummaryByUserRespVO> list = dealOrderMapper.selectDealOrderSummaryByUser(reqVO);
        list.forEach(item -> item.setAvgOrderPrice(calcAvgPrice(item.getOrderPrice(), item.getOrderCount())));
        appendUserInfo(list);
        return list;
    }

    private BigDecimal calcAvgPrice(BigDecimal totalPrice, Integer count) {
        if (count == null || count == 0 || totalPrice == null) {
            return BigDecimal.ZERO;
        }
        return totalPrice.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
    }

    private void appendUserInfo(List<CrmStatisticsDealOrderSummaryByUserRespVO> list) {
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(
                convertSet(list, CrmStatisticsDealOrderSummaryByUserRespVO::getOwnerUserId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        list.forEach(vo -> findAndThen(userMap, vo.getOwnerUserId(), user -> {
            vo.setOwnerUserName(user.getNickname());
            findAndThen(deptMap, user.getDeptId(), dept -> vo.setOwnerUserDeptName(dept.getName()));
        }));
    }

    /**
     * 获取用户编号数组。如果用户编号为空，则获得部门下的用户编号数组（包含子部门）
     */
    private List<Long> getUserIds(CrmStatisticsDealOrderReqVO reqVO) {
        if (ObjUtil.isNotNull(reqVO.getUserId())) {
            return ListUtil.of(reqVO.getUserId());
        }
        List<Long> deptIds = convertList(deptApi.getChildDeptList(reqVO.getDeptId()), DeptRespDTO::getId);
        deptIds.add(reqVO.getDeptId());
        return convertList(adminUserApi.getUserListByDeptIds(deptIds), AdminUserRespDTO::getId);
    }

}
