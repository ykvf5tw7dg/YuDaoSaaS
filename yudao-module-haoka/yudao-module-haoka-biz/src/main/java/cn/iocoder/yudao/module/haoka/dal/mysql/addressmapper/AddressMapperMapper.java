package cn.iocoder.yudao.module.haoka.dal.mysql.addressmapper;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.addressmapper.AddressMapperDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.haoka.controller.admin.addressmapper.vo.*;

/**
 * 打卡记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface AddressMapperMapper extends BaseMapperX<AddressMapperDO> {

    default PageResult<AddressMapperDO> selectPage(AddressMapperPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AddressMapperDO>()
                .eqIfPresent(AddressMapperDO::getApiId, reqVO.getApiId())
                .eqIfPresent(AddressMapperDO::getCommonAddressCode, reqVO.getCommonAddressCode())
                .eqIfPresent(AddressMapperDO::getApiAddressCode, reqVO.getApiAddressCode())
                .betweenIfPresent(AddressMapperDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AddressMapperDO::getId));
    }

}