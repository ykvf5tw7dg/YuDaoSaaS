package cn.iocoder.yudao.module.system.service.dict;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.DictDataPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.DictDataSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictDataDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictTypeDO;
import cn.iocoder.yudao.module.system.dal.mysql.dict.DictDataMapper;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * 字典数据 Service 实现类
 *
 * @author ruoyi
 */
@Service
@Slf4j
public class DictDataServiceImpl implements DictDataService {

    /**
     * 排序 dictType > sort
     */
    private static final Comparator<DictDataDO> COMPARATOR_TYPE_AND_SORT = Comparator
            .comparing(DictDataDO::getDictType)
            .thenComparingInt(DictDataDO::getSort);

    @Resource
    private DictTypeService dictTypeService;

    @Resource
    private DictDataMapper dictDataMapper;

    @Override
    public List<DictDataDO> getDictDataList(Integer status, String dictType) {
        List<DictDataDO> list = dictDataMapper.selectListByStatusAndDictType(status, dictType);
        list.forEach(this::normalizeStatus);
        list.sort(COMPARATOR_TYPE_AND_SORT);
        return list;
    }

    @Override
    public PageResult<DictDataDO> getDictDataPage(DictDataPageReqVO pageReqVO) {
        PageResult<DictDataDO> pageResult = dictDataMapper.selectPage(pageReqVO);
        pageResult.getList().forEach(this::normalizeStatus);
        return pageResult;
    }

    @Override
    public DictDataDO getDictData(Long id) {
        return normalizeStatus(dictDataMapper.selectById(id));
    }

    @Override
    public Long createDictData(DictDataSaveReqVO createReqVO) {
        // 校验字典类型有效
        validateDictTypeExists(createReqVO.getDictType());
        // 校验字典数据的值的唯一性
        validateDictDataValueUnique(null, createReqVO.getDictType(), createReqVO.getValue());

        // 插入字典类型
        DictDataDO dictData = BeanUtils.toBean(createReqVO, DictDataDO.class);
        convertStatusForSave(dictData);
        buildExtJsonForSave(dictData);
        dictDataMapper.insert(dictData);
        return dictData.getId();
    }

    @Override
    public void updateDictData(DictDataSaveReqVO updateReqVO) {
        // 校验自己存在
        validateDictDataExists(updateReqVO.getId());
        // 校验字典类型有效
        validateDictTypeExists(updateReqVO.getDictType());
        // 校验字典数据的值的唯一性
        validateDictDataValueUnique(updateReqVO.getId(), updateReqVO.getDictType(), updateReqVO.getValue());

        // 更新字典类型
        DictDataDO updateObj = BeanUtils.toBean(updateReqVO, DictDataDO.class);
        convertStatusForSave(updateObj);
        buildExtJsonForSave(updateObj);
        dictDataMapper.updateById(updateObj);
    }

    @Override
    public void deleteDictData(Long id) {
        // 校验是否存在
        validateDictDataExists(id);

        // 删除字典数据
        dictDataMapper.deleteById(id);
    }

    @Override
    public void deleteDictDataList(List<Long> ids) {
        dictDataMapper.deleteByIds(ids);
    }

    @Override
    public long getDictDataCountByDictType(String dictType) {
        return dictDataMapper.selectCountByDictType(dictType);
    }

    @VisibleForTesting
    public void validateDictDataValueUnique(Long id, String dictType, String value) {
        DictDataDO dictData = normalizeStatus(dictDataMapper.selectByDictTypeAndValue(dictType, value));
        if (dictData == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典数据
        if (id == null) {
            throw exception(DICT_DATA_VALUE_DUPLICATE);
        }
        if (!dictData.getId().equals(id)) {
            throw exception(DICT_DATA_VALUE_DUPLICATE);
        }
    }

    @VisibleForTesting
    public void validateDictDataExists(Long id) {
        if (id == null) {
            return;
        }
        DictDataDO dictData = dictDataMapper.selectById(id);
        if (dictData == null) {
            throw exception(DICT_DATA_NOT_EXISTS);
        }
    }

    @VisibleForTesting
    public void validateDictTypeExists(String type) {
        DictTypeDO dictType = dictTypeService.getDictType(type);
        if (dictType == null) {
            throw exception(DICT_TYPE_NOT_EXISTS);
        }
        if (!CommonStatusEnum.ENABLE.getStatus().equals(dictType.getStatus())) {
            throw exception(DICT_TYPE_NOT_ENABLE);
        }
    }

    @Override
    public void validateDictDataList(String dictType, Collection<String> values) {
        if (CollUtil.isEmpty(values)) {
            return;
        }
        Map<String, DictDataDO> dictDataMap = CollectionUtils.convertMap(
                dictDataMapper.selectByDictTypeAndValues(dictType, values), DictDataDO::getValue);
        dictDataMap.values().forEach(this::normalizeStatus);
        // 校验
        values.forEach(value -> {
            DictDataDO dictData = dictDataMap.get(value);
            if (dictData == null) {
                throw exception(DICT_DATA_NOT_EXISTS);
            }
            if (!CommonStatusEnum.ENABLE.getStatus().equals(dictData.getStatus())) {
                throw exception(DICT_DATA_NOT_ENABLE, dictData.getLabel());
            }
        });
    }

    @Override
    public DictDataDO getDictData(String dictType, String value) {
        return normalizeStatus(dictDataMapper.selectByDictTypeAndValue(dictType, value));
    }

    @Override
    public DictDataDO parseDictData(String dictType, String label) {
        return normalizeStatus(dictDataMapper.selectByDictTypeAndLabel(dictType, label));
    }

    @Override
    public List<DictDataDO> getDictDataListByDictType(String dictType) {
        List<DictDataDO> list = dictDataMapper.selectListByStatusAndDictType(null, dictType);
        list.forEach(this::normalizeStatus);
        list.sort(Comparator.comparing(DictDataDO::getSort));
        return list;
    }

    private DictDataDO normalizeStatus(DictDataDO dictData) {
        if (dictData == null || dictData.getStatus() == null) {
            return dictData;
        }
        dictData.setStatus(dictData.getStatus() == 1
                ? CommonStatusEnum.ENABLE.getStatus()
                : CommonStatusEnum.DISABLE.getStatus());
        parseExtJson(dictData);
        return dictData;
    }

    private void convertStatusForSave(DictDataDO dictData) {
        if (dictData == null || dictData.getStatus() == null) {
            return;
        }
        dictData.setStatus(CommonStatusEnum.ENABLE.getStatus().equals(dictData.getStatus()) ? 1 : 0);
    }

    private void parseExtJson(DictDataDO dictData) {
        if (dictData == null || !JSONUtil.isTypeJSON(dictData.getExtJson())) {
            return;
        }
        JSONObject jsonObject = JSONUtil.parseObj(dictData.getExtJson());
        dictData.setColorType(jsonObject.getStr("colorType"));
        dictData.setCssClass(jsonObject.getStr("cssClass"));
    }

    private void buildExtJsonForSave(DictDataDO dictData) {
        if (dictData == null) {
            return;
        }
        JSONObject jsonObject = JSONUtil.isTypeJSON(dictData.getExtJson())
                ? JSONUtil.parseObj(dictData.getExtJson())
                : new JSONObject();
        if (StrUtil.isNotBlank(dictData.getColorType())) {
            jsonObject.set("colorType", dictData.getColorType());
        } else {
            jsonObject.remove("colorType");
        }
        if (StrUtil.isNotBlank(dictData.getCssClass())) {
            jsonObject.set("cssClass", dictData.getCssClass());
        } else {
            jsonObject.remove("cssClass");
        }
        dictData.setExtJson(jsonObject.isEmpty() ? null : jsonObject.toString());
    }

}
