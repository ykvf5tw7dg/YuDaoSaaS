package cn.iocoder.yudao.module.erp.service.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPartPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPartSaveReqVO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPartDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductCategoryPartMapper;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 产品分类部位 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpProductCategoryPartServiceImpl implements ErpProductCategoryPartService {

    @Resource
    private ErpProductCategoryPartMapper productCategoryPartMapper;

    @Override
    public Long createProductCategoryPart(ErpProductCategoryPartSaveReqVO createReqVO) {
        //校验：当前 类型与当前部位系统记录是否存在
        validatePartExists(createReqVO);

        // 插入
        ErpProductCategoryPartDO productCategoryPart = BeanUtils.toBean(createReqVO, ErpProductCategoryPartDO.class);
        productCategoryPartMapper.insert(productCategoryPart);
        // 返回
        return productCategoryPart.getId();
    }

    @Override
    public void updateProductCategoryPart(ErpProductCategoryPartSaveReqVO updateReqVO) {
        // 校验存在
        validateProductCategoryPartExists(updateReqVO.getId());

        //校验修改后的部位系统记录是否存在
        validatePartExists(updateReqVO);
        // 更新
        ErpProductCategoryPartDO updateObj = BeanUtils.toBean(updateReqVO, ErpProductCategoryPartDO.class);
        productCategoryPartMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategoryPart(Long id) {
        // 校验存在
        validateProductCategoryPartExists(id);
        // 删除
        productCategoryPartMapper.deleteById(id);
    }

    private void validateProductCategoryPartExists(Long id) {
        if (productCategoryPartMapper.selectById(id) == null) {
            throw exception(PRODUCT_CATEGORY_PART_NOT_EXISTS);
        }
    }

    @Override
    public ErpProductCategoryPartDO getProductCategoryPart(Long id) {
        return productCategoryPartMapper.selectById(id);
    }

    @Override
    public PageResult<ErpProductCategoryPartDO> getProductCategoryPartPage(ErpProductCategoryPartPageReqVO pageReqVO) {
        return productCategoryPartMapper.selectPage(pageReqVO);
    }

    private void validatePartExists(ErpProductCategoryPartSaveReqVO createReqVO) {
        LambdaQueryWrapper<ErpProductCategoryPartDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ErpProductCategoryPartDO::getProductCategoryId,createReqVO.getProductCategoryId());
        lambdaQueryWrapper.eq(ErpProductCategoryPartDO::getProductFaultPart,createReqVO.getProductFaultPart());
        List<ErpProductCategoryPartDO> erpProductCategoryPartDOS = productCategoryPartMapper.selectList(lambdaQueryWrapper);
        if (!erpProductCategoryPartDOS.isEmpty()){
            throw exception(PRODUCT_CATEGORY_PART_EXISTS);
        }
    }

}