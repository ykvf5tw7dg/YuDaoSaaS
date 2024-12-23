package cn.iocoder.yudao.module.haoka.service.onsaleproduct;

import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.HaoKaProductSaveReqVO;
import cn.iocoder.yudao.module.haoka.enums.LogRecordConstants;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.onsaleproduct.OnSaleProductDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.haoka.dal.mysql.onsaleproduct.OnSaleProductMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 在售产品 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class OnSaleProductServiceImpl implements OnSaleProductService {

    @Resource
    private OnSaleProductMapper onSaleProductMapper;

    @Override
    @LogRecord(type = LogRecordConstants.HAOKA_SALE_PRODUCT,
            subType = LogRecordConstants.HAOKA_UPDATE,
            bizNo = "{{#create.id}}",
            success = LogRecordConstants.HAOKA_SALE_PRODUCT_CREATE_SUCCESS)
    public Long createOnSaleProduct(OnSaleProductSaveReqVO createReqVO) {
        // 插入
        OnSaleProductDO onSaleProduct = BeanUtils.toBean(createReqVO, OnSaleProductDO.class);
        onSaleProductMapper.insert(onSaleProduct);
        onSaleProduct.setId(SnowflakeId.generate());

        // 日志
        LogRecordContext.putVariable("create",onSaleProduct);

        // 返回
        return onSaleProduct.getId();
    }

    @Override
    @LogRecord(type = LogRecordConstants.HAOKA_SALE_PRODUCT,
            subType = LogRecordConstants.HAOKA_UPDATE,
            bizNo = "{{#updateReqVO.id}}",
            success = LogRecordConstants.HAOKA_SALE_PRODUCT_UPDATE_SUCCESS)
    public void updateOnSaleProduct(OnSaleProductSaveReqVO updateReqVO) {
        // 校验存在
        validateOnSaleProductExists(updateReqVO.getId());
        // 更新
        OnSaleProductDO updateObj = BeanUtils.toBean(updateReqVO, OnSaleProductDO.class);
        OnSaleProductDO old = onSaleProductMapper.selectById(updateObj.getId());
        onSaleProductMapper.updateById(updateObj);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(old, OnSaleProductSaveReqVO.class));
        LogRecordContext.putVariable("old", old);
    }

    @Override
    public void deleteOnSaleProduct(Long id) {
        // 校验存在
        validateOnSaleProductExists(id);
        // 删除
        onSaleProductMapper.deleteById(id);
    }

    private void validateOnSaleProductExists(Long id) {
        if (onSaleProductMapper.selectById(id) == null) {
            throw exception(ON_SALE_PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public OnSaleProductDO getOnSaleProduct(Long id) {
        return onSaleProductMapper.selectById(id);
    }

    @Override
    public PageResult<OnSaleProductDO> getOnSaleProductPage(OnSaleProductPageReqVO pageReqVO) {
        return onSaleProductMapper.selectPage(pageReqVO);
    }

}
