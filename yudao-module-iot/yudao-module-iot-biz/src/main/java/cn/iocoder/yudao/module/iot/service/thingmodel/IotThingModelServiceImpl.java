package cn.iocoder.yudao.module.iot.service.thingmodel;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.iot.controller.admin.thingmodel.vo.IotThingModelListReqVO;
import cn.iocoder.yudao.module.iot.controller.admin.thingmodel.vo.IotThingModelPageReqVO;
import cn.iocoder.yudao.module.iot.controller.admin.thingmodel.vo.IotThingModelSaveReqVO;
import cn.iocoder.yudao.module.iot.convert.thingmodel.IotThingModelConvert;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.dal.mysql.thingmodel.IotThingModelMapper;
import cn.iocoder.yudao.module.iot.dal.redis.RedisKeyConstants;
import cn.iocoder.yudao.module.iot.enums.product.IotProductStatusEnum;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.*;

import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.ThingModelProperty;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelDataSpecs;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelStructDataSpecs;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelNumericDataSpec;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelBoolOrEnumDataSpecs;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.iot.enums.ErrorCodeConstants.*;

/**
 * IoT 产品物模型 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class IotThingModelServiceImpl implements IotThingModelService {

    @Resource
    private IotThingModelMapper thingModelMapper;

    @Resource
    @Lazy // 延迟加载，解决循环依赖
    private IotProductService productService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createThingModel(IotThingModelSaveReqVO createReqVO) {
        // 1.1 校验功能标识符在同一产品下是否唯一
        validateIdentifierUnique(null, createReqVO.getProductId(), createReqVO.getIdentifier());
        // 1.2 功能名称在同一产品下是否唯一
        validateNameUnique(createReqVO.getProductId(), createReqVO.getName());
        // 1.3 校验产品状态，发布状态下，不允许新增功能
        validateProductStatus(createReqVO.getProductId());

        // 2. 插入数据库
        IotThingModelDO thingModel = IotThingModelConvert.INSTANCE.convert(createReqVO);
        thingModelMapper.insert(thingModel);

        // 3. 删除缓存
        deleteThingModelListCache(createReqVO.getProductId());
        return thingModel.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateThingModel(IotThingModelSaveReqVO updateReqVO) {
        // 1.1 校验功能是否存在
        validateProductThingModelMapperExists(updateReqVO.getId());
        // 1.2 校验功能标识符是否唯一
        validateIdentifierUnique(updateReqVO.getId(), updateReqVO.getProductId(), updateReqVO.getIdentifier());
        // 1.3 校验产品状态，发布状态下，不允许操作功能
        validateProductStatus(updateReqVO.getProductId());

        // 2. 更新数据库
        IotThingModelDO thingModel = IotThingModelConvert.INSTANCE.convert(updateReqVO);
        thingModelMapper.updateById(thingModel);

        // 3. 删除缓存
        deleteThingModelListCache(updateReqVO.getProductId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteThingModel(Long id) {
        // 1.1 校验功能是否存在
        IotThingModelDO thingModel = thingModelMapper.selectById(id);
        if (thingModel == null) {
            throw exception(THING_MODEL_NOT_EXISTS);
        }
        // 1.2 校验产品状态，发布状态下，不允许操作功能
        validateProductStatus(thingModel.getProductId());

        // 2. 删除功能
        thingModelMapper.deleteById(id);

        // 3. 删除缓存
        deleteThingModelListCache(thingModel.getProductId());
    }

    @Override
    public IotThingModelDO getThingModel(Long id) {
        return thingModelMapper.selectById(id);
    }

    @Override
    public List<IotThingModelDO> getThingModelListByProductId(Long productId) {
        return thingModelMapper.selectListByProductId(productId);
    }

    @Override
    public List<IotThingModelDO> getThingModelListByProductIdAndIdentifiers(Long productId, Collection<String> identifiers) {
        return thingModelMapper.selectListByProductIdAndIdentifiers(productId, identifiers);
    }

    @Override
    public List<IotThingModelDO> getThingModelListByProductIdAndType(Long productId, Integer type) {
        return thingModelMapper.selectListByProductIdAndType(productId, type);
    }

    @Override
    @Cacheable(value = RedisKeyConstants.THING_MODEL_LIST, key = "#productId")
    @TenantIgnore // 忽略租户信息
    public List<IotThingModelDO> getThingModelListByProductIdFromCache(Long productId) {
        return thingModelMapper.selectListByProductId(productId);
    }

    @Override
    public PageResult<IotThingModelDO> getProductThingModelPage(IotThingModelPageReqVO pageReqVO) {
        return thingModelMapper.selectPage(pageReqVO);
    }

    @Override
    public List<IotThingModelDO> getThingModelList(IotThingModelListReqVO reqVO) {
        return thingModelMapper.selectList(reqVO);
    }

    @Override
    public void validateThingModelListExists(Long productId, Set<String> identifiers) {
        if (CollUtil.isEmpty(identifiers)) {
            return;
        }
        List<IotThingModelDO> thingModels = thingModelMapper.selectListByProductIdAndIdentifiers(
            productId, identifiers);
        Set<String> foundIdentifiers = convertSet(thingModels, IotThingModelDO::getIdentifier);
        for (String identifier : identifiers) {
            if (!foundIdentifiers.contains(identifier)) {
                throw exception(THING_MODEL_NOT_EXISTS);
            }
        }
    }

    private void validateProductThingModelMapperExists(Long id) {
        if (thingModelMapper.selectById(id) == null) {
            throw exception(THING_MODEL_NOT_EXISTS);
        }
    }

    private void validateIdentifierUnique(Long id, Long productId, String identifier) {
        // 1. 情况一：创建时校验
        if (id == null) {
            // 1.1 系统保留字段，不能用于标识符定义
            if (StrUtil.equalsAny(identifier, "set", "get", "post", "property", "event", "time", "value")) {
                throw exception(THING_MODEL_IDENTIFIER_INVALID);
            }
            // 1.2 校验唯一
            IotThingModelDO thingModel = thingModelMapper.selectByProductIdAndIdentifier(productId, identifier);
            if (thingModel != null) {
                throw exception(THING_MODEL_IDENTIFIER_EXISTS);
            }
            return;
        }

        // 2. 情况二：更新时校验
        IotThingModelDO thingModel = thingModelMapper.selectByProductIdAndIdentifier(productId, identifier);
        if (thingModel != null && ObjectUtil.notEqual(thingModel.getId(), id)) {
            throw exception(THING_MODEL_IDENTIFIER_EXISTS);
        }
    }

    private void validateProductStatus(Long createReqVO) {
        IotProductDO product = productService.validateProductExists(createReqVO);
        if (Objects.equals(product.getStatus(), IotProductStatusEnum.PUBLISHED.getStatus())) {
            throw exception(PRODUCT_STATUS_NOT_ALLOW_THING_MODEL);
        }
    }

    private void validateNameUnique(Long productId, String name) {
        IotThingModelDO thingModel = thingModelMapper.selectByProductIdAndName(productId, name);
        if (thingModel != null) {
            throw exception(THING_MODEL_NAME_EXISTS);
        }
    }

    private void deleteThingModelListCache(Long productId) {
        // 保证 Spring AOP 触发
        getSelf().deleteThingModelListCache0(productId);
    }

    @CacheEvict(value = RedisKeyConstants.THING_MODEL_LIST, key = "#productId")
    @TenantIgnore // 忽略租户信息
    public void deleteThingModelListCache0(Long productId) {
    }

    private IotThingModelServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }

    // ========== 标准定位物模型相关方法 ==========

    public static final String GEOLOCATION_IDENTIFIER = "GeoLocation";

    @Override
    public void createStandardLocationThingModel(Long productId, String productKey) {
        // 检查是否已存在
        if (hasStandardLocationThingModel(productId)) {
            log.info("[createStandardLocationThingModel][产品{}已存在标准定位物模型，跳过创建]", productId);
            return;
        }

        // 创建GeoLocation结构体物模型
        IotThingModelSaveReqVO locationThingModel = new IotThingModelSaveReqVO()
            .setProductId(productId)
            .setProductKey(productKey)
            .setIdentifier(GEOLOCATION_IDENTIFIER)
            .setName("地理位置")
            .setType(1) // 属性类型
            .setProperty(buildGeoLocationProperty());

        createThingModel(locationThingModel);
        log.info("[createStandardLocationThingModel][产品{}标准定位物模型创建成功]", productId);
    }

    @Override
    public boolean hasStandardLocationThingModel(Long productId) {
        return thingModelMapper.selectByProductIdAndIdentifier(productId, GEOLOCATION_IDENTIFIER) != null;
    }

    /**
     * 构建GeoLocation属性定义
     */
    private ThingModelProperty buildGeoLocationProperty() {
        ThingModelProperty property = new ThingModelProperty();

        property.setDataType("struct");
        property.setAccessMode("rw");
        property.setRequired(false);

        // 构建结构体的子字段列表
        List<ThingModelDataSpecs> dataSpecsList = Arrays.asList(
            buildLongitudeSpec(),
            buildLatitudeSpec(),
            buildAltitudeSpec(),
            buildCoordinateSystemSpec()
        );

        property.setDataSpecsList(dataSpecsList);
        return property;
    }

    /**
     * 构建经度字段规格
     */
    private ThingModelStructDataSpecs buildLongitudeSpec() {
        ThingModelStructDataSpecs spec = new ThingModelStructDataSpecs();
        spec.setDataType("struct");
        spec.setIdentifier("Longitude");
        spec.setName("经度");
        spec.setAccessMode("rw");
        spec.setRequired(false);
        spec.setChildDataType("double");

        ThingModelNumericDataSpec numericSpec = new ThingModelNumericDataSpec();
        numericSpec.setDataType("double");
        numericSpec.setMin("-180.0");
        numericSpec.setMax("180.0");
        numericSpec.setStep("0.01");
        numericSpec.setUnit("°");
        numericSpec.setUnitName("度");

        spec.setDataSpecs(numericSpec);
        return spec;
    }

    /**
     * 构建纬度字段规格
     */
    private ThingModelStructDataSpecs buildLatitudeSpec() {
        ThingModelStructDataSpecs spec = new ThingModelStructDataSpecs();
        spec.setDataType("struct");
        spec.setIdentifier("Latitude");
        spec.setName("纬度");
        spec.setAccessMode("rw");
        spec.setRequired(false);
        spec.setChildDataType("double");

        ThingModelNumericDataSpec numericSpec = new ThingModelNumericDataSpec();
        numericSpec.setDataType("double");
        numericSpec.setMin("-90.0");
        numericSpec.setMax("90.0");
        numericSpec.setStep("0.01");
        numericSpec.setUnit("°");
        numericSpec.setUnitName("度");

        spec.setDataSpecs(numericSpec);
        return spec;
    }

    /**
     * 构建海拔字段规格
     */
    private ThingModelStructDataSpecs buildAltitudeSpec() {
        ThingModelStructDataSpecs spec = new ThingModelStructDataSpecs();
        spec.setDataType("struct");
        spec.setIdentifier("Altitude");
        spec.setName("海拔");
        spec.setAccessMode("rw");
        spec.setRequired(false);
        spec.setChildDataType("double");

        ThingModelNumericDataSpec numericSpec = new ThingModelNumericDataSpec();
        numericSpec.setDataType("double");
        numericSpec.setMin("0.0");
        numericSpec.setMax("9999.0");
        numericSpec.setStep("0.01");
        numericSpec.setUnit("m");
        numericSpec.setUnitName("米");

        spec.setDataSpecs(numericSpec);
        return spec;
    }

    /**
     * 构建坐标系统字段规格
     */
    private ThingModelStructDataSpecs buildCoordinateSystemSpec() {
        ThingModelStructDataSpecs spec = new ThingModelStructDataSpecs();
        spec.setDataType("struct");
        spec.setIdentifier("CoordinateSystem");
        spec.setName("坐标系统");
        spec.setAccessMode("rw");
        spec.setRequired(false);
        spec.setChildDataType("enum");

        List<ThingModelDataSpecs> enumSpecs = Arrays.asList(
            buildEnumItem("WGS_84", 1),
            buildEnumItem("GCJ_02", 2)
        );

        spec.setDataSpecsList(enumSpecs);
        return spec;
    }

    /**
     * 构建枚举项
     */
    private ThingModelBoolOrEnumDataSpecs buildEnumItem(String name, Integer value) {
        ThingModelBoolOrEnumDataSpecs enumSpec = new ThingModelBoolOrEnumDataSpecs();
        enumSpec.setDataType("enum");
        enumSpec.setName(name);
        enumSpec.setValue(value);
        return enumSpec;
    }

}
