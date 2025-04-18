package cn.iocoder.yudao.module.map.service.poitypes;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.map.controller.admin.poitypes.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.poitypes.PoiTypesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.map.dal.mysql.poitypes.PoiTypesMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.map.enums.ErrorCodeConstants.*;

/**
 * POI类型 Service 实现类
 *
 * @author 安
 */
@Service
@Validated
public class PoiTypesServiceImpl implements PoiTypesService {

    @Resource
    private PoiTypesMapper poiTypesMapper;

    @Override
    public Long createPoiTypes(PoiTypesSaveReqVO createReqVO) {
        // 插入
        PoiTypesDO poiTypes = BeanUtils.toBean(createReqVO, PoiTypesDO.class);
        poiTypesMapper.insert(poiTypes);
        // 返回
        return poiTypes.getId();
    }

    @Override
    public void updatePoiTypes(PoiTypesSaveReqVO updateReqVO) {
        // 校验存在
        validatePoiTypesExists(updateReqVO.getId());
        // 更新
        PoiTypesDO updateObj = BeanUtils.toBean(updateReqVO, PoiTypesDO.class);
        poiTypesMapper.updateById(updateObj);
    }

    @Override
    public void deletePoiTypes(Long id) {
        // 校验存在
        validatePoiTypesExists(id);
        // 删除
        poiTypesMapper.deleteById(id);
    }

    private void validatePoiTypesExists(Long id) {
        if (poiTypesMapper.selectById(id) == null) {
            throw exception(POI_TYPES_NOT_EXISTS);
        }
    }

    @Override
    public PoiTypesDO getPoiTypes(Long id) {
        return poiTypesMapper.selectById(id);
    }

    @Override
    public PageResult<PoiTypesDO> getPoiTypesPage(PoiTypesPageReqVO pageReqVO) {
        return poiTypesMapper.selectPage(pageReqVO);
    }

}