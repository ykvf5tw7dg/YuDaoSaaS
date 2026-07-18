package cn.iocoder.yudao.module.oa.service.travel;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.*;
import cn.iocoder.yudao.module.oa.controller.admin.travel.vo.*;
import cn.iocoder.yudao.module.oa.convert.TravelConvert;
import cn.iocoder.yudao.module.oa.dal.dataobject.travel.TravelDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

import cn.iocoder.yudao.module.oa.dal.mysql.travel.TravelMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.oa.enums.ErrorCodeConstants.*;

/**
 * 出差管理 Service 实现类
 *
 * @author gnomeshgh
 */
@Service
@Validated
public class TravelServiceImpl implements TravelService {

    @Resource
    private TravelMapper travelMapper;

    @Override
    public Long createTravel(TravelSaveReqVO createReqVO) {
        // 插入
        TravelDO travel = TravelConvert.INSTANCE.convert(createReqVO);
        travel.setStatus("draft");
        // 计算天数和补助
        calculateDaysAndAllowance(travel);
        // 计算合计费用
        calculateExpenseTotal(travel);
        travelMapper.insert(travel);
        // 返回
        return travel.getId();
    }

    @Override
    public void updateTravel(TravelSaveReqVO updateReqVO) {
        // 校验存在
        validateTravelExists(updateReqVO.getId());
        // 更新
        TravelDO updateObj = TravelConvert.INSTANCE.convert(updateReqVO);
        // 计算天数和补助
        calculateDaysAndAllowance(updateObj);
        // 计算合计费用
        calculateExpenseTotal(updateObj);
        travelMapper.updateById(updateObj);
    }

    @Override
    public void deleteTravel(Long id) {
        // 校验存在
        validateTravelExists(id);
        // 删除
        travelMapper.deleteById(id);
    }

    @Override
    public void deleteTravelListByIds(List<Long> ids) {
        // 校验存在
        validateTravelExists(ids);
        // 删除
        travelMapper.deleteByIds(ids);
    }

    private void validateTravelExists(List<Long> ids) {
        List<TravelDO> list = travelMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(TRAVEL_NOT_EXISTS);
        }
    }

    private void validateTravelExists(Long id) {
        if (travelMapper.selectById(id) == null) {
            throw exception(TRAVEL_NOT_EXISTS);
        }
    }

    @Override
    public TravelDO getTravel(Long id) {
        return travelMapper.selectById(id);
    }

    @Override
    public PageResult<TravelDO> getTravelPage(TravelPageReqVO pageReqVO) {
        return travelMapper.selectPage(pageReqVO);
    }

    @Override
    public void startTravel(Long id) {
        // 校验存在
        validateTravelExists(id);
        // 更新状态为出差中
        TravelDO travel = travelMapper.selectById(id);
        travel.setStatus("active");
        travelMapper.updateById(travel);
    }

    @Override
    public void completeTravel(Long id) {
        // 校验存在
        validateTravelExists(id);
        // 更新状态为已完成
        TravelDO travel = travelMapper.selectById(id);
        travel.setStatus("completed");
        travelMapper.updateById(travel);
    }

    @Override
    public void cancelTravel(Long id) {
        // 校验存在
        validateTravelExists(id);
        // 更新状态为已取消
        TravelDO travel = travelMapper.selectById(id);
        travel.setStatus("cancelled");
        travelMapper.updateById(travel);
    }

    /**
     * 计算出差天数（结束日期 - 开始日期 + 1）和补助（天数 * 80）
     */
    private void calculateDaysAndAllowance(TravelDO travel) {
        if (travel.getStartDate() != null && travel.getEndDate() != null) {
            int days = (int) ChronoUnit.DAYS.between(travel.getStartDate(), travel.getEndDate()) + 1;
            travel.setDays(days);
            travel.setAllowance(BigDecimal.valueOf(days * 80L));
        }
    }

    /**
     * 自动计算合计费用
     */
    private void calculateExpenseTotal(TravelDO travel) {
        BigDecimal total = BigDecimal.ZERO;
        boolean hasAny = false;
        if (travel.getExpenseTransport() != null) {
            total = total.add(travel.getExpenseTransport());
            hasAny = true;
        }
        if (travel.getExpenseHotel() != null) {
            total = total.add(travel.getExpenseHotel());
            hasAny = true;
        }
        if (travel.getExpenseMeal() != null) {
            total = total.add(travel.getExpenseMeal());
            hasAny = true;
        }
        if (travel.getExpenseOther() != null) {
            total = total.add(travel.getExpenseOther());
            hasAny = true;
        }
        if (hasAny) {
            travel.setExpenseTotal(total);
        }
    }

}
