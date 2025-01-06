package cn.iocoder.yudao.module.haoka.dal.mysql.blacklist;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.blacklist.BlackListDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo.*;

/**
 * 黑名单 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface BlackListMapper extends BaseMapperX<BlackListDO> {

    default PageResult<BlackListDO> selectPage(BlackListPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BlackListDO>()
                .eqIfPresent(BlackListDO::getOperation, reqVO.getOperation())
                .eqIfPresent(BlackListDO::getAddressPhone, reqVO.getAddressPhone())
                .eqIfPresent(BlackListDO::getPersonIdCard, reqVO.getPersonIdCard())
                .eqIfPresent(BlackListDO::getDeptId, reqVO.getDeptId())
                .betweenIfPresent(BlackListDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BlackListDO::getId));
    }

}