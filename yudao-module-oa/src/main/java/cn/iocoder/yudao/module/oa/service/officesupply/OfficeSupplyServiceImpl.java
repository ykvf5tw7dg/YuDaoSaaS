package cn.iocoder.yudao.module.oa.service.officesupply;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.*;
import cn.iocoder.yudao.module.oa.convert.OfficeSupplyConvert;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeStockRecordDO;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeSupplyDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import cn.iocoder.yudao.module.oa.dal.mysql.officesupply.OfficeSupplyMapper;
import cn.iocoder.yudao.module.oa.dal.mysql.officesupply.OfficeStockRecordMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.oa.enums.ErrorCodeConstants.*;

/**
 * 办公用品 Service 实现类
 *
 * @author gnomeshgh
 */
@Service
@Validated
public class OfficeSupplyServiceImpl implements OfficeSupplyService {

    @Resource
    private OfficeSupplyMapper officeSupplyMapper;

    @Resource
    private OfficeStockRecordMapper officeStockRecordMapper;

    @Override
    public Long createSupply(OfficeSupplySaveReqVO createReqVO) {
        // 插入
        OfficeSupplyDO supply = OfficeSupplyConvert.INSTANCE.convert(createReqVO);
        officeSupplyMapper.insert(supply);
        // 返回
        return supply.getId();
    }

    @Override
    public void updateSupply(OfficeSupplySaveReqVO updateReqVO) {
        // 校验存在
        validateSupplyExists(updateReqVO.getId());
        // 更新
        OfficeSupplyDO updateObj = OfficeSupplyConvert.INSTANCE.convert(updateReqVO);
        officeSupplyMapper.updateById(updateObj);
    }

    @Override
    public void deleteSupply(Long id) {
        // 校验存在
        validateSupplyExists(id);
        // 删除
        officeSupplyMapper.deleteById(id);
    }

    @Override
    public void deleteSupplyListByIds(List<Long> ids) {
        // 校验存在
        validateSupplyExists(ids);
        // 删除
        officeSupplyMapper.deleteByIds(ids);
    }

    private void validateSupplyExists(List<Long> ids) {
        List<OfficeSupplyDO> list = officeSupplyMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(OFFICE_SUPPLY_NOT_EXISTS);
        }
    }

    private void validateSupplyExists(Long id) {
        if (officeSupplyMapper.selectById(id) == null) {
            throw exception(OFFICE_SUPPLY_NOT_EXISTS);
        }
    }

    @Override
    public OfficeSupplyDO getSupply(Long id) {
        return officeSupplyMapper.selectById(id);
    }

    @Override
    public PageResult<OfficeSupplyDO> getSupplyPage(OfficeSupplyPageReqVO pageReqVO) {
        return officeSupplyMapper.selectPage(pageReqVO);
    }

    @Override
    public OfficeSupplyStockStatsRespVO getStockStats() {
        List<OfficeSupplyDO> allSupplies = officeSupplyMapper.selectList();
        OfficeSupplyStockStatsRespVO stats = new OfficeSupplyStockStatsRespVO();
        stats.setTotalCount((long) allSupplies.size());
        // 计算库存总价值
        BigDecimal totalValue = allSupplies.stream()
                .map(s -> {
                    BigDecimal price = s.getPrice() != null ? s.getPrice() : BigDecimal.ZERO;
                    Integer stock = s.getCurrentStock() != null ? s.getCurrentStock() : 0;
                    return price.multiply(BigDecimal.valueOf(stock));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setTotalValue(totalValue);
        // 低于最低库存预警的物品数
        long lowStockCount = allSupplies.stream()
                .filter(s -> s.getCurrentStock() != null && s.getMinStock() != null
                        && s.getCurrentStock() < s.getMinStock())
                .count();
        stats.setLowStockCount(lowStockCount);
        return stats;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void inbound(Long supplyId, Integer quantity, String remark) {
        // 校验存在
        OfficeSupplyDO supply = officeSupplyMapper.selectById(supplyId);
        if (supply == null) {
            throw exception(OFFICE_SUPPLY_NOT_EXISTS);
        }
        // 更新库存
        int beforeStock = supply.getCurrentStock() != null ? supply.getCurrentStock() : 0;
        int afterStock = beforeStock + quantity;
        supply.setCurrentStock(afterStock);
        officeSupplyMapper.updateById(supply);
        // 插入入库记录
        OfficeStockRecordDO record = OfficeStockRecordDO.builder()
                .supplyId(supplyId)
                .recordType("in")
                .quantity(quantity)
                .beforeStock(beforeStock)
                .afterStock(afterStock)
                .remark(remark)
                .build();
        officeStockRecordMapper.insert(record);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void outbound(OfficeStockRecordSaveReqVO reqVO) {
        // 校验存在
        OfficeSupplyDO supply = officeSupplyMapper.selectById(reqVO.getSupplyId());
        if (supply == null) {
            throw exception(OFFICE_SUPPLY_NOT_EXISTS);
        }
        // 校验库存
        int currentStock = supply.getCurrentStock() != null ? supply.getCurrentStock() : 0;
        if (currentStock < reqVO.getQuantity()) {
            throw exception(OFFICE_SUPPLY_STOCK_NOT_ENOUGH);
        }
        // 更新库存（出库减少库存）
        int beforeStock = currentStock;
        int afterStock = beforeStock - reqVO.getQuantity();
        supply.setCurrentStock(afterStock);
        officeSupplyMapper.updateById(supply);
        // 插入出库记录
        OfficeStockRecordDO record = OfficeSupplyConvert.INSTANCE.convert(reqVO);
        record.setRecordType("out");
        record.setQuantity(-reqVO.getQuantity()); // 负数表示减少
        record.setBeforeStock(beforeStock);
        record.setAfterStock(afterStock);
        officeStockRecordMapper.insert(record);
    }

    @Override
    public PageResult<OfficeStockRecordDO> getStockRecordPage(OfficeStockRecordPageReqVO pageReqVO) {
        return officeStockRecordMapper.selectPage(pageReqVO);
    }

}
