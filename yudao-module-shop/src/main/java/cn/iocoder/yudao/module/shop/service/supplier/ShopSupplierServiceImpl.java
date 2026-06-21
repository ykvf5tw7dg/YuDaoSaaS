package cn.iocoder.yudao.module.shop.service.supplier;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.supplier.vo.ShopSupplierPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.supplier.vo.ShopSupplierSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.supplier.ShopSupplierDO;
import cn.iocoder.yudao.module.shop.dal.mysql.supplier.ShopSupplierMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_SUPPLIER_NOT_EXISTS;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * 供应商 Service 实现类。
 */
@Service
public class ShopSupplierServiceImpl implements ShopSupplierService {

    @Resource
    private ShopSupplierMapper supplierMapper;

    @Override
    @LogRecord(type = SHOP_SUPPLIER_TYPE, subType = SHOP_SUPPLIER_CREATE_SUB_TYPE, bizNo = "{{#supplier.id}}",
            success = "创建供应商 {{#supplier.name}}")
    public Long createSupplier(ShopSupplierSaveReqVO createReqVO) {
        ShopSupplierDO supplier = BeanUtils.toBean(createReqVO, ShopSupplierDO.class);
        supplier.setTotalPurchaseAmount(BigDecimal.ZERO);
        supplier.setDebtAmount(BigDecimal.ZERO);
        supplierMapper.insert(supplier);
        LogRecordContext.putVariable("supplier", supplier);
        return supplier.getId();
    }

    @Override
    @LogRecord(type = SHOP_SUPPLIER_TYPE, subType = SHOP_SUPPLIER_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}",
            success = "修改供应商 {{#updateReqVO.name}}")
    public void updateSupplier(ShopSupplierSaveReqVO updateReqVO) {
        validateSupplierExists(updateReqVO.getId());
        ShopSupplierDO updateObj = BeanUtils.toBean(updateReqVO, ShopSupplierDO.class);
        supplierMapper.updateById(updateObj);
    }

    @Override
    @LogRecord(type = SHOP_SUPPLIER_TYPE, subType = SHOP_SUPPLIER_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = "删除供应商 {{#id}}")
    public void deleteSupplier(Long id) {
        validateSupplierExists(id);
        supplierMapper.deleteById(id);
    }

    @Override
    @LogRecord(type = SHOP_SUPPLIER_TYPE, subType = SHOP_SUPPLIER_DELETE_LIST_SUB_TYPE, bizNo = "0",
            success = "批量删除供应商 {{#ids}}")
    public void deleteSupplierList(List<Long> ids) {
        ids.forEach(this::validateSupplierExists);
        supplierMapper.deleteByIds(ids);
    }

    @Override
    public PageResult<ShopSupplierDO> getSupplierPage(ShopSupplierPageReqVO pageReqVO) {
        return supplierMapper.selectPage(pageReqVO);
    }

    @Override
    public ShopSupplierDO getSupplier(Long id) {
        return supplierMapper.selectById(id);
    }

    @Override
    public void validateSupplierExists(Long id) {
        if (id == null || supplierMapper.selectById(id) == null) {
            throw exception(SHOP_SUPPLIER_NOT_EXISTS);
        }
    }

}
