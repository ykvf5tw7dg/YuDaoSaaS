package cn.iocoder.yudao.module.haoka.service.addressmapper;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.haoka.controller.admin.addressmapper.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.addressmapper.AddressMapperDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.haoka.dal.mysql.addressmapper.AddressMapperMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 打卡记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class AddressMapperServiceImpl extends ServiceImpl<AddressMapperMapper,AddressMapperDO> implements AddressMapperService {

    @Resource
    private AddressMapperMapper addressMapperMapper;

    @Override
    public Long createAddressMapper(AddressMapperSaveReqVO createReqVO) {
        List<AddressMapperDO> addressMapperDOS = addressMapperMapper.selectList(new LambdaQueryWrapperX<AddressMapperDO>()
                .eq(AddressMapperDO::getApiId, createReqVO.getApiId())
                .eq(AddressMapperDO::getCommonAddressCode, createReqVO.getCommonAddressCode())
                .eq(AddressMapperDO::getApiAddressCode, createReqVO.getApiAddressCode())
        );
        if (CollectionUtil.isNotEmpty(addressMapperDOS)){
            throw exception(ADDRESS_MAPPER_NOT_CF);
        }


        // 插入
        AddressMapperDO addressMapper = BeanUtils.toBean(createReqVO, AddressMapperDO.class);
        addressMapper.setId(SnowflakeId.generate());
        addressMapperMapper.insert(addressMapper);
        // 返回
        return addressMapper.getId();
    }

    @Override
    public void updateAddressMapper(AddressMapperSaveReqVO updateReqVO) {
        // 校验存在
        validateAddressMapperExists(updateReqVO.getId());
        // 更新
        AddressMapperDO updateObj = BeanUtils.toBean(updateReqVO, AddressMapperDO.class);
        addressMapperMapper.updateById(updateObj);
    }

    @Override
    public void deleteAddressMapper(Long id) {
        // 校验存在
        validateAddressMapperExists(id);
        // 删除
        addressMapperMapper.deleteById(id);
    }

    private void validateAddressMapperExists(Long id) {
        if (addressMapperMapper.selectById(id) == null) {
            throw exception(ADDRESS_MAPPER_NOT_EXISTS);
        }
    }

    @Override
    public AddressMapperDO getAddressMapper(Long id) {
        return addressMapperMapper.selectById(id);
    }

    @Override
    public PageResult<AddressMapperDO> getAddressMapperPage(AddressMapperPageReqVO pageReqVO) {
        return addressMapperMapper.selectPage(pageReqVO);
    }

}
