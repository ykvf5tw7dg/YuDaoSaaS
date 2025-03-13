package cn.iocoder.yudao.module.erp.service.product;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPartDO;
import cn.iocoder.yudao.module.erp.enums.ErpProductCategoryPropertie.ErpProductCategoryPropertie;
import cn.iocoder.yudao.module.erp.enums.stock.ErpStockRecordBizTypeEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictDataDO;
import cn.iocoder.yudao.module.system.service.dict.DictDataService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductCategoryPropertiesMapper;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 产品分类属性 Service 实现类
 *
 * @author Panda
 */
@Service
@Validated
public class ErpProductCategoryPropertiesServiceImpl implements ErpProductCategoryPropertiesService {

    @Resource
    private ErpProductCategoryPropertiesMapper erpProductCategoryPropertiesMapper;
    @Resource
    private DictDataService dictDataService;

    @Override
    public Long createProductCategoryProperties(ErpProductCategoryPropertiesSaveReqVO createReqVO) {



        //查询字典填充中文
        ErpProductCategoryPropertiesSaveReqVO erpProductCategoryPropertiesSaveReqVO = selecetDictByProductPropertiesEn(createReqVO);

        // 校验类别属性数据库是否存在
        validateProductCategoryIdExists(createReqVO);

        // 插入
        ErpProductCategoryPropertiesDO productCategoryProperties = BeanUtils.toBean(erpProductCategoryPropertiesSaveReqVO, ErpProductCategoryPropertiesDO.class);
        erpProductCategoryPropertiesMapper.insert(productCategoryProperties);
        // 返回
        return productCategoryProperties.getId();
    }

    @Override
    public void updateProductCategoryProperties(ErpProductCategoryPropertiesSaveReqVO updateReqVO) {
        // 1.1校验主键存在
        validateProductCategoryPropertiesExists(updateReqVO.getId());

        //2.1查询字典填充中文
        ErpProductCategoryPropertiesSaveReqVO erpProductCategoryPropertiesSaveReqVO = selecetDictByProductPropertiesEn(updateReqVO);

        //3.1校验修改后的属性存在
        validateProductCategoryIdUpdateExists(updateReqVO);
        // 更新
        ErpProductCategoryPropertiesDO updateObj = BeanUtils.toBean(erpProductCategoryPropertiesSaveReqVO, ErpProductCategoryPropertiesDO.class);
        erpProductCategoryPropertiesMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategoryProperties(Long id) {
        // 校验存在
        validateProductCategoryPropertiesExists(id);
        // 删除
        erpProductCategoryPropertiesMapper.deleteById(id);
    }

    @Override
    public List<ErpProductCategoryPropertiesRespVO> getProductCategoryPropertiesVOList(Collection<Long> ids) {
        List<ErpProductCategoryPropertiesDO> list = erpProductCategoryPropertiesMapper.selectBatchIds(ids);
        return BeanUtils.toBean(list, ErpProductCategoryPropertiesRespVO.class);
    }

    private void validateProductCategoryPropertiesExists(Long id) {
        if (erpProductCategoryPropertiesMapper.selectById(id) == null) {
            throw exception(PRODUCT_CATEGORY_PROPERTIES_NOT_EXISTS);
        }
    }

    private void validateProductCategoryIdExists(ErpProductCategoryPropertiesSaveReqVO vo) {

        LambdaQueryWrapper<ErpProductCategoryPropertiesDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductCategoryId,vo.getProductCategoryId());
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductPropertiesCn,vo.getProductPropertiesCn());
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductPropertiesEn,vo.getProductPropertiesEn());
        List<ErpProductCategoryPropertiesDO> erpProductCategoryPartDOS = erpProductCategoryPropertiesMapper.selectList(lambdaQueryWrapper);
        if (!erpProductCategoryPartDOS.isEmpty()){
            throw exception(PRODUCT_CATEGORY_PROPERTIES_EXISTS);
        }
    }
    private ErpProductCategoryPropertiesSaveReqVO selecetDictByProductPropertiesEn(ErpProductCategoryPropertiesSaveReqVO createReqVO){
        Long productPropertiesCategory = createReqVO.getProductPropertiesCategory();
        String dictType = "";
        //判断类型
        // 0：普通
        //1：配件
        //2:手输
        if (Objects.equals(productPropertiesCategory, ErpProductCategoryPropertie.ERP_PRODUCT_INPUT_PROPERTIES.getType())){
            dictType=ErpProductCategoryPropertie.ERP_PRODUCT_INPUT_PROPERTIES.getName();
        }
        else if (Objects.equals(productPropertiesCategory, ErpProductCategoryPropertie.ERP_PRODUCT_COMMON_PROPERTIES.getType())){
            dictType=ErpProductCategoryPropertie.ERP_PRODUCT_COMMON_PROPERTIES.getName();
        }
        else if (Objects.equals(productPropertiesCategory, ErpProductCategoryPropertie.ERP_PRODUCT_PROPERTIES.getType())){
            dictType=ErpProductCategoryPropertie.ERP_PRODUCT_PROPERTIES.getName();
        }else {
            throw exception(PRODUCT_CATEGORY_PROPERTIES_UNKNOWNTYPE);
        }

        for (DictDataDO dictDataDO : dictDataService.getDictDataList(//赋值中文
                CommonStatusEnum.ENABLE.getStatus(), dictType)) {
            if(dictDataDO.getValue().equals(createReqVO.getProductPropertiesEn())){
                createReqVO.setProductPropertiesCn(dictDataDO.getLabel());
            }
        }
        return createReqVO;
    }
    private void validateProductCategoryIdUpdateExists(ErpProductCategoryPropertiesSaveReqVO vo) {
        ErpProductCategoryPropertiesDO erpProductCategoryPropertiesDO = erpProductCategoryPropertiesMapper.selectById(vo.getId());
        //不修改属性为普通修改
        if(Objects.equals(erpProductCategoryPropertiesDO.getProductPropertiesEn(),vo.getProductPropertiesEn())){
            return;
        }

        LambdaQueryWrapper<ErpProductCategoryPropertiesDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductCategoryId, vo.getProductCategoryId());
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductPropertiesCn, vo.getProductPropertiesCn());
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductPropertiesEn, vo.getProductPropertiesEn());
        List<ErpProductCategoryPropertiesDO> erpProductCategoryPartDOS = erpProductCategoryPropertiesMapper.selectList(lambdaQueryWrapper);
        if (!erpProductCategoryPartDOS.isEmpty()) {
            throw exception(PRODUCT_CATEGORY_PROPERTIES_EXISTS);
        }
    }
    @Override
    public ErpProductCategoryPropertiesDO getProductCategoryProperties(Long id) {
        return erpProductCategoryPropertiesMapper.selectById(id);
    }

    @Override
    public PageResult<ErpProductCategoryPropertiesDO> getProductCategoryPropertiesPage(ErpProductCategoryPropertiesPageReqVO pageReqVO) {
        return erpProductCategoryPropertiesMapper.selectPage(pageReqVO);
    }

}